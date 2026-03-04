package service;

import java.util.ArrayList;

public class CompanyDB {

    public static ArrayList<Company> getCompanies() {

        ArrayList<Company> companies = new ArrayList<>();

        companies.add(new Company(
                "TCS", 6.5, "System Engineer",
                "4 LPA", "Java, SQL, OOPS",
                "https://www.tcs.com",
                "https://www.tcs.com/careers"));

        companies.add(new Company(
                "Infosys", 6.0, "Digital Specialist",
                "6 LPA", "DSA, Java, DBMS",
                "https://www.infosys.com",
                "https://www.infosys.com/careers"));

        companies.add(new Company(
                "Amazon", 7.5, "SDE-1",
                "25 LPA", "Advanced DSA, System Design",
                "https://www.amazon.jobs",
                "https://www.amazon.jobs/en/"));

        companies.add(new Company(
        "Capgemini", 6.0, "Software Engineer",
        "5 LPA", "Java, SQL, DSA",
        "https://www.capgemini.com",
        "https://www.capgemini.com/careers/"));

companies.add(new Company(
        "Cognizant", 6.5, "Programmer Analyst",
        "4.5 LPA", "Java, DBMS, OOPS",
        "https://www.cognizant.com",
        "https://careers.cognizant.com/"));

companies.add(new Company(
        "Wipro", 6.0, "Project Engineer",
        "3.5 LPA", "Java, HTML, CSS",
        "https://www.wipro.com",
        "https://careers.wipro.com/"));

companies.add(new Company(
        "Accenture", 6.5, "Associate Software Engineer",
        "6.5 LPA", "Java, DSA, DBMS",
        "https://www.accenture.com",
        "https://www.accenture.com/in-en/careers"));

companies.add(new Company(
        "HCLTech", 6.0, "Graduate Engineer Trainee",
        "4 LPA", "Java, SQL, OOPS",
        "https://www.hcltech.com",
        "https://www.hcltech.com/careers"));

companies.add(new Company(
        "Tech Mahindra", 6.0, "Associate Software Engineer",
        "3.6 LPA", "Java, SQL, OOPS",
        "https://www.techmahindra.com",
        "https://careers.techmahindra.com/"));

companies.add(new Company(
        "LTIMindtree", 6.0, "Software Engineer",
        "4.2 LPA", "Java, DSA, DBMS",
        "https://www.ltimindtree.com",
        "https://www.ltimindtree.com/careers/"));

companies.add(new Company(
        "Zoho", 7.0, "Software Developer",
        "8 LPA", "Advanced DSA, Java, Problem Solving",
        "https://www.zoho.com",
        "https://careers.zohocorp.com/"));

companies.add(new Company(
        "Flipkart", 7.0, "SDE-1",
        "18 LPA", "Advanced DSA, System Design",
        "https://www.flipkartcareers.com",
        "https://www.flipkartcareers.com/#!/joblist"));

companies.add(new Company(
        "Tata Elxsi", 6.5, "Embedded Software Engineer",
        "5 LPA", "C++, OOPS, Data Structures",
        "https://www.tataelxsi.com",
        "https://www.tataelxsi.com/careers"));

companies.add(new Company(
        "Persistent Systems", 6.5, "Software Engineer",
        "5.5 LPA", "Java, Spring Boot, SQL",
        "https://www.persistent.com",
        "https://www.persistent.com/careers/"));

companies.add(new Company(
        "IBM", 6.5, "Associate Developer",
        "7 LPA", "Java, Cloud, DBMS",
        "https://www.ibm.com",
        "https://www.ibm.com/employment/"));

companies.add(new Company(
        "Oracle", 7.0, "Software Developer",
        "15 LPA", "Advanced DSA, SQL, System Design",
        "https://www.oracle.com",
        "https://www.oracle.com/careers/"));

        return companies;
    }
}