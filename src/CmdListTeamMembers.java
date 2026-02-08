public class CmdListTeamMembers implements  Command{


        @Override
        public void execute(String[] cmdParts)
        {
            try {
                Validator.validateArgumentCount(cmdParts, 1);
                Company company = Company.getInstance();
                company.listTeamMembers();
            }
            catch (CompanyException e){
                System.out.println(e.getMessage());
                return;
            }
        }
    }
