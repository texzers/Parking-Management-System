package com.example.Parking_Management_System.Pojo;

public class Error {
    private String msg;
    private int errorCode;
    private long localTimeAndDate;

    public Error() {
    }

    public Error(String msg, int errorCode, long localTimeAndDate) {
        this.msg = msg;
        this.errorCode = errorCode;
        this.localTimeAndDate = localTimeAndDate;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public long getLocalTimeAndDate() {
        return localTimeAndDate;
    }

    public void setLocalTimeAndDate(long localTimeAndDate) {
        this.localTimeAndDate = localTimeAndDate;
    }
}
