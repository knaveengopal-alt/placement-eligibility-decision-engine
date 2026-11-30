// Abstract parent class defining the contract for all eligibility rules
public abstract class EligibilityRule {

    // Returns the rule's label for display in output
    public abstract String getRuleName();

    // Checks if a candidate satisfies this rule for the given job
    public abstract boolean check(Candidate candidate, Job job);

}

