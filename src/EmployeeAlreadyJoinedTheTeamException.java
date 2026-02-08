public class EmployeeAlreadyJoinedTheTeamException extends CompanyException{
    public EmployeeAlreadyJoinedTheTeamException() {
            super("The employee has joined the team already!");
    }
}
