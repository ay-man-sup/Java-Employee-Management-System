public class CmdListTeams implements Command{
    @Override
    public void execute(String[] cmdParts)
    {
        try {
            Validator.validateArgumentCount(cmdParts, 1);
            Company company = Company.getInstance();
            company.listTeams();
        }
        catch (CompanyException e){
            System.out.println(e.getMessage());
            return;
        }
    }
}
