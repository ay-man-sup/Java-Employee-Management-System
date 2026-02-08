public class EmployeeNotFoundException extends CompanyException {
    public EmployeeNotFoundException() {
        super("Employee not found!");
    }
}
