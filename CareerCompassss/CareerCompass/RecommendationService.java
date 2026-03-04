
 import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class RecommendationService {

    ArrayList<Company> companies = CompanyDB.getCompanies();

    public void recommendCompanies(Student student) {

        System.out.println("==== Skill Match Recommendations ====");

        ArrayList<MatchResult> results = new ArrayList<>();

        for (Company c : companies) {

            String[] requiredSkills = c.getSkillsRequired().split(",");
            int matchCount = 0;
            ArrayList<String> missingSkills = new ArrayList<>();

            for (String req : requiredSkills) {

                boolean matched = false;

                for (String userSkill : student.getSkills()) {

                    if (req.trim().equalsIgnoreCase(userSkill.trim())) {
                        matchCount++;
                        matched = true;
                        break;
                    }
                }

                if (!matched) {
                    missingSkills.add(req.trim());
                }
            }

            int totalSkills = requiredSkills.length;
            int matchPercent = (matchCount * 100) / totalSkills;

            if (matchPercent > 0) {
                results.add(new MatchResult(c, matchPercent, missingSkills));
            }
        }

        // Sort by highest match %
        Collections.sort(results, new Comparator<MatchResult>() {
            public int compare(MatchResult a, MatchResult b) {
                return b.getMatchPercent() - a.getMatchPercent();
            }
        });

        if (results.isEmpty()) {
            System.out.println("No matching companies found.");
            return;
        }

        for (MatchResult r : results) {
            System.out.println("Company: " + r.getCompany().getName());
            System.out.println("Match: " + r.getMatchPercent() + "%");
            System.out.println("Missing Skills: " + r.getMissingSkills());
            System.out.println("--------------------------------");
        }
    }
}