
import java.util.ArrayList;

public class MatchResult {

    private Company company;
    private int matchPercent;
    private ArrayList<String> missingSkills;

    public MatchResult(Company company, int matchPercent, ArrayList<String> missingSkills) {
        this.company = company;
        this.matchPercent = matchPercent;
        this.missingSkills = missingSkills;
    }

    public Company getCompany() { return company; }
    public int getMatchPercent() { return matchPercent; }
    public ArrayList<String> getMissingSkills() { return missingSkills; }
}