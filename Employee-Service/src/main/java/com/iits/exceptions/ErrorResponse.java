package com.iits.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse {
	private String errorCode;
	private String errorMessage;
	private LocalDateTime dt;

	public ErrorResponse() {

	}

	public ErrorResponse(String errorCode, String errorMessage,LocalDateTime dt) {
		super();
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
		this.dt=dt;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public LocalDateTime getDt() {
		return dt;
	}

	public void setDt(LocalDateTime dt) {
		this.dt = dt;
	}

 

	 
}
