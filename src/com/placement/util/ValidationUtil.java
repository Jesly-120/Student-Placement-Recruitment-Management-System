package com.placement.util;

public class ValidationUtil {
	private ValidationUtil() {
		
	}
	public static boolean isValidEmail(String email) {
		if(email == null || email.isBlank()) {
			return false;
		}
		return email.contains("@") && email.contains(".");
	}
	
	public static boolean isValidCgpa(double cgpa) {
		return cgpa>=0.0 && cgpa<=10.0;
	}
	
	public static boolean isNonEmpty(String value){
		return value !=null && !value.isBlank();
		}
	
	
	public static boolean isValidPhone(String phone) {
		if(phone == null || phone.length()!=10) {
			return false;
		}
		char firstDigit = phone.charAt(0);
		return (firstDigit=='6' || firstDigit=='7'|| firstDigit=='8' || firstDigit=='9');
	}

}
