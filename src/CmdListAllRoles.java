public class CmdListAllRoles implements Command {
    private String name;

    public void execute(String[] cmdParts) {
        try {
            Validator.validateArgumentCount(cmdParts, 2);

            String name = cmdParts[1];

            Company company = Company.getInstance();

            Validator.validateEmployeeDoesExists(company, name);
            company.listRoles(name);





        } catch (CompanyException e) {
            System.out.println(e.getMessage());
            return;

        }

    }
}

