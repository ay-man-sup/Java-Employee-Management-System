public class CmdAddTeamMember extends RecordedCommand{
    String teamName;
    String memberName;


    public void execute(String[] cmdParts)
    {
        try {
            Validator.validateArgumentCount(cmdParts,3);
            teamName = cmdParts[1];
             memberName = cmdParts[2];

            Company company=Company.getInstance();
            Validator.validateTeamExists(company,teamName);
            Validator.validateEmployeeDoesExists(company,memberName);
            Validator.validateEmployeeAlreadyJoinedTheTeam(company,teamName, memberName);
            company.addTeamMember(teamName,memberName);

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
        company.removeTeamMember(teamName,memberName);
        addRedoCommand(this);
    }
    public void redoMe(){
        Company company = Company.getInstance();
        company.addTeamMember(teamName,memberName);
        addUndoCommand(this);
    }
}

