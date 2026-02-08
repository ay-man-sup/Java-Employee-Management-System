public class EmployeeAlreadyExistsException extends CompanyException {
    public EmployeeAlreadyExistsException() {
        super("Employee already exists!");
    }
}
