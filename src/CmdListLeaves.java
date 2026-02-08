public class CmdListLeaves implements Command{

    @Override
    public void execute(String[] cmdParts)
    {

        try{
            Company company = Company.getInstance();
            if(cmdParts.length==1){
                company.listAllLeaves();
            }
            else if(cmdParts.length==2){
                String name = cmdParts[1];
                Validator.validateEmployeeDoesExists(company, name);
                Employee employee=company.findEmployee(name);
                employee.listLeaves();
            }
        }
        catch(CompanyException e){
            System.out.println(e.getMessage());
            return;
        }
    }
}