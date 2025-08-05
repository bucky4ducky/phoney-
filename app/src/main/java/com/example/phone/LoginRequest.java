package com.example.phone;

public class LoginRequest {
    private String EmployeeCode;
    private String Password;

    public LoginRequest(String employeeCode, String password) {
        this.EmployeeCode = employeeCode;
        this.Password = password;
    }
}
