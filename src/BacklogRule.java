
// Rule that verifies the candidate does not exceed allowed backlogs
public class BacklogRule extends EligibilityRule {

    // Returns the display name of this rule
    @Override
    public String getRuleName() {
        return "Backlogs";
    }

    // Compares candidate backlogs against job maximum allowed backlogs
    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getBacklogs() <= job.getMaximumBacklogs();
    }
}
