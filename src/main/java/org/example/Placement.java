
package org.example;

public class Placement {

    private int placementId;
    private int studentId;
    private int companyId;
    private double packageLpa;

    public Placement(int placementId, int studentId,
                     int companyId, double packageLpa) {

        this.placementId = placementId;
        this.studentId = studentId;
        this.companyId = companyId;
        this.packageLpa = packageLpa;
    }

    public int getPlacementId() {
        return placementId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public double getPackageLpa() {
        return packageLpa;
    }

    public void displayPlacement() {
        System.out.println("Placement ID: " + placementId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Company ID: " + companyId);
        System.out.println("Package: " + packageLpa + " LPA");
    }
}
