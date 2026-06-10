package com.placement.util;
import java.util.UUID;

public class IdGenerator {
	private IdGenerator() {
		
	}
	public static String generateStudentId() {
		return "STU" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
		}
	public static String generateCompanyId() {
		return "COM" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
		}
	public static String generateDriveId() {
		return "DRV" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
		}
	public static String generateApplicationId() {
		return "APP" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
		}




}
