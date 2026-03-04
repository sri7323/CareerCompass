package service;

public class RoadmapService {

    public void generateRoadmap(String companyName) {

        if (companyName.equalsIgnoreCase("Amazon")) {

            System.out.println("Roadmap for Amazon:");
            System.out.println("1. Master Advanced DSA");
            System.out.println("2. Practice LeetCode Hard");
            System.out.println("3. Learn System Design");

        } else if (companyName.equalsIgnoreCase("TCS")) {

            System.out.println("Roadmap for TCS:");
            System.out.println("1. Revise OOPS");
            System.out.println("2. Practice Aptitude");
            System.out.println("3. Basic Java + SQL");

        } else {

            System.out.println("General Placement Roadmap:");
            System.out.println("1. DSA");
            System.out.println("2. Core Subjects");
            System.out.println("3. Mock Interviews");
        }
    }
}