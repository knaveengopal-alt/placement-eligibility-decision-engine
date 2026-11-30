
// Rule that verifies the candidate's graduation year matches the job requirement
public class GraduationRule extends EligibilityRule {

    // Returns the display name of this rule
    @Override
    public String getRuleName() {
        return "Graduation Year";
    }

    // Compares candidate graduation year with job's required graduation year
    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getGraduationYear() == job.getRequiredGraduationYear();
    }
}
