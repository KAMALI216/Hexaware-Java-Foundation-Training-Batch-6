package com.payment.model;

public class PaymentFailure {

    private int lineNumber;
    private String rawRecord;
    private String errorType;
    private String errorMessage;

    public PaymentFailure(int lineNumber, String rawRecord,
                          String errorType, String errorMessage) {

        this.lineNumber = lineNumber;
        this.rawRecord = rawRecord;
        this.errorType = errorType;
        this.errorMessage = errorMessage;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getRawRecord() {
        return rawRecord;
    }

    public void setRawRecord(String rawRecord) {
        this.rawRecord = rawRecord;
    }

    public String getErrorType() {
        return errorType;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String toString() {
        return String.format("Line %d | %s | %s | %s",
                lineNumber, rawRecord, errorType, errorMessage);
    }
}