import java.util.Scanner;

public class CareerCompass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Backend Services
        CompanyService companyService = new CompanyService();
        EligibilityService eligibilityService = new EligibilityService();
        RecommendationService recommendationService = new RecommendationService();
        Roadmap roadmap = new Roadmap();

        System.out.println("====================================");
        System.out.println("        Welcome to CareerCompass    ");
        System.out.println("====================================");

        // Student Input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your CGPA: ");
        double cgpa;

        // Safe CGPA input
        while (true) {
            if (sc.hasNextDouble()) {
                cgpa = sc.nextDouble();
                sc.nextLine(); // consume newline
                break;
            } else {
                System.out.print("Invalid CGPA. Enter numeric value: ");
                sc.next(); // discard wrong input
            }
        }

        System.out.print("Enter your skills (comma separated): ");
        String skills = sc.nextLine();

        Student student = new Student(name, cgpa, skills);

        // Menu Loop
        while (true) {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. View All Companies");
            System.out.println("2. Search Company (Get Apply Link)");
            System.out.println("3. Check Eligibility");
            System.out.println("4. Get Recommendations");
            System.out.println("5. Get Roadmap");
            System.out.println("6. Exit");
            System.out.println("==========================");

            System.out.print("Choose an option: ");

            // Safe menu input
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    companyService.displayCompanies();
                    break;

                case 2:
                    System.out.print("Enter company name: ");
                    String searchName = sc.nextLine();
                    companyService.searchCompanyByName(searchName);
                    break;

                case 3:
                    eligibilityService.checkEligibility(student);
                    break;

                case 4:
                    recommendationService.recommendCompanies(student);
                    break;

                case 5:
                    System.out.print("Enter company name for roadmap: ");
                    String companyName = sc.nextLine();
                    roadmap.generateRoadmap(companyName);
                    break;

                case 6:
                    System.out.println("Thank you for using CareerCompass!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}