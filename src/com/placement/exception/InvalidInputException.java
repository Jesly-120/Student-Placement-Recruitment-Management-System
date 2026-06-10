package com.placement.exception;

public class InvalidInputException extends PlacementException {
public InvalidInputException(String fieldName) {
	super("Invalid value entered for: " +fieldName);
}
}
