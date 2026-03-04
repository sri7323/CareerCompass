package ui;

import java.util.Scanner;
import service.CompanyService;
import service.RoadmapService;

public class MenuService {

    Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("===== Career Compass =====");
            System.out.println("1. View Companies");
            System.out.println("2. Search Company");
            System.out.println("3. Get Roadmap");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                CompanyService companyService = new CompanyService();
                companyService.displayCompanies();

            }

            else if (choice == 2) {

                System.out.println("Enter company name:");
                String name = sc.nextLine();

                CompanyService companyService = new CompanyService();
                companyService.searchCompany(name);

            }

            else if (choice == 3) {

                System.out.println("Enter company name:");
                String companyName = sc.nextLine();

                RoadmapService roadmapService = new RoadmapService();
                roadmapService.generateRoadmap(companyName);

            }

            else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            }
        }
    }
}