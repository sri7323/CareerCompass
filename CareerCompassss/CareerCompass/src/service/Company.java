package service;

public class Company {

    private String name;
    private double minCGPA;
    private String role;
    private String packageOffered;
    private String skillsRequired;
    private String websiteLink;
    private String applyLink;

    public Company(String name, double minCGPA, String role,
                   String packageOffered, String skillsRequired,
                   String websiteLink, String applyLink) {

        this.name = name;
        this.minCGPA = minCGPA;
        this.role = role;
        this.packageOffered = packageOffered;
        this.skillsRequired = skillsRequired;
        this.websiteLink = websiteLink;
        this.applyLink = applyLink;
    }

    public String getName() { return name; }
    public double getMinCGPA() { return minCGPA; }
    public String getRole() { return role; }
    public String getPackageOffered() { return packageOffered; }
    public String getSkillsRequired() { return skillsRequired; }
    public String getWebsiteLink() { return websiteLink; }
    public String getApplyLink() { return applyLink; }
}