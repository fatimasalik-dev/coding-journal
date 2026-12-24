
package com.smartretail.model;

public class Administrator extends User {

    private String employeeCode;

    public Administrator(
            int userId,
            String fullName,
            String email,
            String employeeCode) {

        super(userId, fullName, email);

        this.employeeCode = employeeCode;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    @Override
    public String getRole() {
        return "Administrator";
    }
}
