public class InvalidAnnualLeaveException extends CompanyException {
    public InvalidAnnualLeaveException() {
        super("Out of range (Entitled Annual Leaves should be within 0-300)!");
    }
}
