

public class CmdHire extends RecordedCommand {
    Employee employee;

    public void execute(String[] cmdParts)
    {
        try {
            Validator.validateArgumentCount(cmdParts,3);


            Company company = Company.getInstance();

            String name = cmdParts[1];

            int leave = Integer.parseInt(cmdParts[2]);
            Validator.validateAnnualLeaves(leave);

            Validator.validateEmployeeDoesNotExists(company,name);
            employee = company.createEmployee(name, leave);



            addUndoCommand(this);
            clearRedoList();
            System.out.println("Done.");
        }
        catch(CompanyException e){
            System.out.println(e.getMessage());
            return;

        }

    }
    public void undoMe(){
        Company company = Company.getInstance();
        company.removeEmployee(employee);
        addRedoCommand(this);
    }
    public void redoMe(){
       Company company = Company.getInstance();
       company.addEmployee(employee);
        addUndoCommand(this);
    }
}
