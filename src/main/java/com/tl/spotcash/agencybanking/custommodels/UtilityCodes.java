package com.tl.spotcash.agencybanking.custommodels;

public enum UtilityCodes {
	ZUKU("110"),
	KENYAPOWER_PREPAID("111"),
	KENYAPOWER_POSTPAID("112"),
	NAIROBI_WATER("113"),
	DSTV("114"),
	GOTV("115"),
	ZUKU_PHONE("116"),
	ZUKU_SATELLIE("117"),
	ZUKU_TRIPLE_PAY("118"),
	STARTIMES("119"),
	ORANGE_AIRTIME("120"),
	AIRTEL_AIRTIME("121"),
	SAFARICOM_AIRTIME("122");
	
	private final String utilityCode;
	 private UtilityCodes(String utilityCode) {
		 this.utilityCode = utilityCode;
	 }
	public String getUtilityCode() {
		return this.utilityCode;
	}
	
	 

}
