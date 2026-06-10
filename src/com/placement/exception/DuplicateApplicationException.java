package com.placement.exception;

public class DuplicateApplicationException extends PlacementException {
public DuplicateApplicationException(String studentId, String companyId) {
	super("Student "+studentId+"has already applied to company " +companyId);
}
}
