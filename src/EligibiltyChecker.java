// Runs all eligibility rules for a candidate and job, and prints per-rule status
public class EligibiltyChecker {
     // List of eligibility rules to check
     EligibilityRule[] rules = {
            new PercentageRule(),
            new BacklogRule(),
            new GraduationRule()
        };
        // Evaluates every rule, prints PASS/FAIL, and returns overall eligibility
        public boolean evaluate(Candidate candidate, Job job){
        // Assume eligible until any rule fails
        boolean eligible = true;
        // Loop through each rule and check candidate against job
        for(int i = 0; i < rules.length; i++) {
            boolean pass = rules[i].check(candidate, job);
            // Print rule outcome and mark ineligible on failure
            if (pass) {
                System.out.println(rules[i].getRuleName() + ": PASS");
            } else {
                System.out.println(rules[i].getRuleName() + ": FAIL");
                eligible = false;
            }
        }
        // Return final eligibility status
        return eligible;
    }
}

