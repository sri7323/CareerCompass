import java.util.ArrayList;

public class EligibilityService {

   ArrayList<Company> companies = CompanyDB.getCompanies();
    public void checkEligibility(Student student) {

        System.out.println("\n=== Eligibility Report ===");

        for (Company company : companies) {

            if (student.getCgpa() >= company.getMinCGPA()) {
                System.out.println("Eligible for: " + company.getName());
            } else {
                System.out.println("Not Eligible for: " + company.getName());
            }
        }
    }
}