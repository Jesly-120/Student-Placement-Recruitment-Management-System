package com.placement.model;
import java.time.LocalDate;

public class InterviewRound {
private int roundNumber;
private String roundType;
private String result;
private LocalDate date;

public InterviewRound(int roundNumber, String roundType, String result, LocalDate date) {
	 this.roundNumber=roundNumber;
	 this.roundType=roundType;
	 this.result=result;
	 this.date=date;
}


public int getRoundNumber() {
	return roundNumber;
}
public String getRoundType() {
	return roundType;
}
public String getResult() {
	return result;
}
public LocalDate getDate() {
	return date;
}



public void setRoundNumber(int v) {
	roundNumber=v;
}
public void setRoundType(String v) {
	roundType=v;
}
public void setresult(String v) {
	result=v;
}
public void setDate(LocalDate v) {
	date=v;
}



}
