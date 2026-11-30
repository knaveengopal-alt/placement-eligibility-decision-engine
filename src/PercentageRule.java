
// Rule that verifies the candidate meets the job's minimum percentage
public class PercentageRule extends EligibilityRule {

    // Default constructor
    public PercentageRule() {
    }

    // Returns the display name of this rule
    @Override
    public String getRuleName() {
        return "Percentage";
    }

    // Compares candidate percentage against job minimum percentage
    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getPercentage() >= job.getMinimumPercentage();
    }
}
