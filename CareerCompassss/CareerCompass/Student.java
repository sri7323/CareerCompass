public class Student {

    private String name;
    private double cgpa;
    private String skills;

    public Student(String name, double cgpa, String skills) {
        this.name = name;
        this.cgpa = cgpa;
        this.skills = skills;
    }

    public String getName() { return name; }
    public double getCgpa() { return cgpa; }

    // IMPORTANT: returns array
    public String[] getSkills() {
        return skills.split(",");
    }
}