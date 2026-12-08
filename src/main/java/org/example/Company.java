
package org.example;

public class Company {

    private int companyId;
    private String companyName;
    private String jobRole;

    public Company(int companyId, String companyName,
                   String jobRole) {

        this.companyId = companyId;
        this.companyName = companyName;
        this.jobRole = jobRole;
    }

    public int getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void displayCompany() {
        System.out.println("Company ID: " + companyId);
        System.out.println("Company: " + companyName);
        System.out.println("Role: " + jobRole);
    }
}

