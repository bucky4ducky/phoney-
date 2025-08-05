package com.example.phone;

public class ApiResponse {
    private int status_Code;
    private String status;
    private String message;
    private Data data;

    public int getStatus_Code() { return status_Code; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public Data getData() { return data; }
}
