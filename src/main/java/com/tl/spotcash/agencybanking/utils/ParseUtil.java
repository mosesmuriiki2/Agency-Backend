package com.tl.spotcash.agencybanking.utils;

import org.json.JSONObject;

/**
 *
 * @author clifford.owino
 */
public class ParseUtil {
    public static boolean contains(JSONObject jsonObject, String key) {
        return jsonObject != null && !key.matches("false") && jsonObject.has(key) && !jsonObject.isNull(key) && !key.matches("null");
    }
}
