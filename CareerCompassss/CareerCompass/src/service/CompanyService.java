package service;

import java.util.ArrayList;
import service.Company;
import service.CompanyDB;

public class CompanyService {

    ArrayList<Company> companies = CompanyDB.getCompanies();

    public void displayCompanies() {

        for (Company c : companies) {

            System.out.println("\n===== Company Details =====");
            System.out.println("Company: " + c.getName());
            System.out.println("Role: " + c.getRole());
            System.out.println("Package: " + c.getPackageOffered());
            System.out.println("Required Skills: " + c.getSkillsRequired());
            System.out.println("Min CGPA: " + c.getMinCGPA());
            System.out.println("Apply Link: " + c.getApplyLink());

        }
    }

    public void searchCompany(String name) {

    ArrayList<Company> companies = CompanyDB.getCompanies();
    boolean found = false;

    for (Company c : companies) {

        if (c.getName().equalsIgnoreCase(name)) {

            System.out.println("\n==== Company Details ====");
            System.out.println("Company: " + c.getName());
            System.out.println("Role: " + c.getRole());
            System.out.println("Package: " + c.getPackageOffered());
            System.out.println("Skills: " + c.getSkillsRequired());
            System.out.println("Min CGPA: " + c.getMinCGPA());
            System.out.println("Apply Link: " + c.getApplyLink());

            found = true;
        }
    }

    if (!found) {
        System.out.println("Company not found.");
    }
    }

}