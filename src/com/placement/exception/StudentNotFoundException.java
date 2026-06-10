package com.placement.exception;

public class StudentNotFoundException extends PlacementException {
public StudentNotFoundException(String studentId) {
	super("Student not found with ID: "+studentId);
}
}
