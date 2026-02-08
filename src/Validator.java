public class Validator {
    public static void validateArgumentCount(String[] cmdparts,int expected)throws ExInsufficientArguments{
        if(cmdparts.length<expected){
            throw new ExInsufficientArguments();
        }
    }
    public static void validateAnnualLeaves(int leaves) throws InvalidAnnualLeaveException{
            if(leaves<0||leaves>300){
                throw new InvalidAnnualLeaveException();
            }
    }
    public static void validateEmployeeDoesExists(Company company , String name) throws EmployeeNotFoundException{
        if(company.findEmployee(name)==null){
            throw new EmployeeNotFoundException();
        }
    }
    public static void validateEmployeeDoesNotExists(Company company ,String name) throws EmployeeAlreadyExistsException{
        if(company.findEmployee(name)!=null){
            throw new EmployeeAlreadyExistsException();
        }
    }
    public static void validateTeamExists(Company company, String name)throws TeamNotFoundException{
        if(!company.teamExists(name)){
            throw new TeamNotFoundException();

        }
    }
    public static void validateTeamDoesNotExists(Company company, String name)throws TeamAlreadyExistsException{
        if(company.teamExists(name)){
            throw new TeamAlreadyExistsException();
        }
    }
    public static void validateEmployeeAlreadyJoinedTheTeam(Company company, String teamName,String memberName)throws TeamNotFoundException, EmployeeAlreadyJoinedTheTeamException {
        Team t=company.findTeam(teamName);
        if(t==null) {
            throw new TeamNotFoundException();
        }
        if(t.checkMember(memberName)) {
            throw new EmployeeAlreadyJoinedTheTeamException();
        }
    }

}
