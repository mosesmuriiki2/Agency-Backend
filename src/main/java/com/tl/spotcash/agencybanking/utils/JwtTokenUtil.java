package com.tl.spotcash.agencybanking.utils;

import com.tl.spotcash.agencybanking.entity.SpStoreUsers;
import com.tl.spotcash.agencybanking.enums.StoreUser;
import com.tl.spotcash.agencybanking.service.WorkingHoursService;
import io.jsonwebtoken.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletResponse;
import java.security.SecureRandom;
import java.util.Date;
import java.util.HashMap;

@Component
public class JwtTokenUtil {
    @Value("${app.jwt.accessTokenExpiration}")
    private String ACCESS_TOKEN_EXPIRATION;

    @Value("${app.jwt.refreshTokenExpiration}")
    private String REFRESH_TOKEN_EXPIRATION;

    @Value("${app.jwt.secret}")
    private String SECRET_KEY;

    @Autowired
    WorkingHoursService workingHoursService;
    @Autowired
    Environment environment;

    private static final Logger LOGGER = LoggerFactory.getLogger(JwtTokenUtil.class);

    public String generateAccessToken(SpStoreUsers storeUser, String agentId1, String dataKey1) throws Exception {
        String workingHours1 = workingHoursService.fetchAgentWorkingHours(storeUser.getAgentStoreId());
        String storeUserId = Crypt.encrypt(String.valueOf(storeUser.getStoreUserId()), SECRET_KEY);
        String agentStoreId = Crypt.encrypt(String.valueOf(storeUser.getAgentStoreId()), SECRET_KEY);
        String agentId = Crypt.encrypt(agentId1, SECRET_KEY);
        String clientId = Crypt.encrypt(String.valueOf(storeUser.getClientId()), SECRET_KEY);
        String contactMsisdn = Crypt.encrypt(storeUser.getContactMsisdn(), SECRET_KEY);
        String workingHours = Crypt.encrypt(workingHours1, SECRET_KEY);
        String dataKey = Crypt.encrypt(dataKey1, SECRET_KEY);

        HashMap<String, Object> claims = new HashMap<>();
        claims.put(StoreUser.STORE_USER_ID.getValue(), storeUserId);
        claims.put(StoreUser.AGENT_STORE_ID.getValue(), agentStoreId);
        claims.put(StoreUser.AGENT_ID.getValue(), agentId);
        claims.put(StoreUser.CLIENT_ID.getValue(), clientId);
        claims.put(StoreUser.CONTACT_MSISDN.getValue(), contactMsisdn);
        claims.put(StoreUser.WORKING_HOURS.getValue(), workingHours);
        claims.put(StoreUser.DATA_KEY.getValue(), dataKey);

        return Jwts.builder()
                .setClaims(claims)
                //.setSubject(String.format("%s,%s", storeUser.getStoreUserId(), storeUser.getContactName()))
                //.setIssuer("agencySwitch")
                .setIssuedAt(new Date())
                .setExpiration(new java.sql.Date(System.currentTimeMillis() + Long.parseLong(ACCESS_TOKEN_EXPIRATION)))
                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
                .compact();
    }

    public String generateRefreshToken(SpStoreUsers storeUser, String agentId) throws Exception {
        HashMap<String, Object> claims = new HashMap<>();
        String storeUserId = Crypt.encrypt(String.valueOf(storeUser.getStoreUserId()), SECRET_KEY);
        agentId = Crypt.encrypt(agentId, SECRET_KEY);

        claims.put(StoreUser.STORE_USER_ID.getValue(), storeUserId);
        claims.put(StoreUser.AGENT_ID.getValue(), agentId);

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(new java.sql.Date(System.currentTimeMillis() + Long.parseLong(REFRESH_TOKEN_EXPIRATION)))
                .signWith(SignatureAlgorithm.HS512, SECRET_KEY)
                .compact();
    }

    public boolean validateAccessToken(String token) {
        try {
            Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException ex) {
            LOGGER.error("JWT expired", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            LOGGER.error("Token is null, empty or only whitespace", ex.getMessage());
        } catch (MalformedJwtException ex) {
            LOGGER.error("JWT is invalid", ex);
        } catch (UnsupportedJwtException ex) {
            LOGGER.error("JWT is not supported", ex);
        } catch (SignatureException ex) {
            LOGGER.error("Signature validation failed");
        }

        return false;
    }

    public String getSubject(String token) {
        //return parseClaims(token).getSubject();
        return parseClaims(token).get(StoreUser.STORE_USER_ID.getValue(), String.class);
    }

    public Claims parseClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    public String getClaim(String token, String claimKey){
        //Note: Values of the claims are encrypted using a static secret key
        return Crypt.decrypt(
                parseClaims(token).get(claimKey, String.class).replace("\n", ""),
                SECRET_KEY);
    }

    public boolean HasTokenExpired(String token){
        try {
            Claims claims = Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
            long expireTime = claims.getExpiration().getTime();
            long currentTime = new Date().getTime();
            long timeToExpiry = expireTime - currentTime;

            //2 min leeway
            return timeToExpiry <= 120000;

        } catch (ExpiredJwtException ex) {
            LOGGER.error("JWT expired", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            LOGGER.error("Token is null, empty or only whitespace", ex.getMessage());
        } catch (MalformedJwtException ex) {
            LOGGER.error("JWT is invalid", ex);
        } catch (UnsupportedJwtException ex) {
            LOGGER.error("JWT is not supported", ex);
        } catch (SignatureException ex) {
            LOGGER.error("Signature validation failed");
        }

        return true;
    }

    public HttpHeaders getUpdatedTokenHeaders(HttpServletResponse response) {
        HttpHeaders headers = new HttpHeaders();
        String accessToken = response.getHeader("WatchDog");
        String refreshToken = response.getHeader("Refresh-Token");

        if(accessToken != null) headers.add("WatchDog", accessToken);
        if(refreshToken != null) headers.add("Refresh-Token", refreshToken);

        return headers;
    }

    public String generateRandomKey(int length) {
        final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_+[]{}|;:,.<>?";
        SecureRandom random = new SecureRandom();
        StringBuilder key = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(CHARACTERS.length());
            char randomChar = CHARACTERS.charAt(randomIndex);
            key.append(randomChar);
        }

        return key.toString();
    }

}
