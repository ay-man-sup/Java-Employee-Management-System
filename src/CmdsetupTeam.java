public class CmdsetupTeam extends RecordedCommand {
    private String teamName;
    private String head;
    private Team team;

    public void execute(String[] cmdParts)
    {
        try {
            Validator.validateArgumentCount(cmdParts,3);

            Company company = Company.getInstance();

            teamName = cmdParts[1];
            head = cmdParts[2];
            Validator.validateEmployeeDoesExists(company,head);
            Validator.validateTeamDoesNotExists(company,teamName);

            team = company.createTeam(teamName, head);


            if (team != null) {
                addUndoCommand(this);
                clearRedoList();
                System.out.println("Done.");
            } else {
                System.out.println("Team creation failed. Employee '" + teamName + "' not found.");
            }
        }
        catch(CompanyException e){
            System.out.println(e.getMessage());
            return;

        }



    }
    public void undoMe(){
        if(team!=null) {
            Company company = Company.getInstance();
            company.removeTeam(team);
            addRedoCommand(this);
        }
    }
    public void redoMe(){
        if(team!=null) {
        Company company = Company.getInstance();
        team=company.createTeam(teamName,head);

            addUndoCommand(this);
        }

    }
}
