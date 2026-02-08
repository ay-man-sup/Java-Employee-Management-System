import java.util.ArrayList;

public class CmdApplyLeave extends RecordedCommand {
    private String employeeName;
    private String leaveType;
    private Day startDay;
    private Day endDay;
    private Leave leave;
    private ArrayList<Team> actingTeams=new ArrayList<Team>();
    private ArrayList<Employee> actingHeads=new ArrayList<>();

    public void execute(String[] cmdParts)
    {
        try {
            actingTeams.clear();
            actingHeads.clear();
            if (cmdParts.length < 5) {
                throw new ExInsufficientArguments();
            }

            employeeName = cmdParts[1];
            leaveType = cmdParts[2];
            String startDayString = cmdParts[3];
            String endDayString = cmdParts[4];

            Company company = Company.getInstance();
            Employee employee = company.findEmployee(employeeName);

            Validator.validateEmployeeDoesExists(company, employeeName);

            int i=5;
            while(i<cmdParts.length){
                if(i+1>=cmdParts.length){
                    throw new ExInsufficientArguments();
                }
                String teamName = cmdParts[i];
                String actingName=cmdParts[i+1];

                Team t=company.findTeam(teamName);
                if(t==null){
                    throw new TeamNotFoundException();
                }

                Employee actingEmployee=company.findEmployee(actingName);
                if(actingEmployee==null){
                    System.out.println("Employee ("+actingName+") not found for "+teamName+"!");
                    return;
                }


                Team tempTeam=company.findTeam(teamName);


                if(!t.getHead().getName().equals(employeeName)){
                    System.out.println("Employee "+employeeName+"is not the head of"+teamName+"!");
                    return;
                }
                if(!tempTeam.checkMember(actingName)){
                    System.out.println("Employee ("+actingName+") not found for "+teamName+"!");
                    return;
                }


                Day tempStart=new Day(startDayString);
                Day tempEnd=new Day(endDayString);
                Leave templeave=new Leave(tempStart,tempEnd,leaveType);
                if(actingEmployee.leaveOverlap(templeave)){
                    for(Leave l:actingEmployee.getLeaves()){
                        if(l.leavecompare(templeave)){
                            System.out.println(actingName+" is on leave during "+l.toString()+"!");
                            return;
                        }
                    }
                }

                actingTeams.add(t);
                actingHeads.add(actingEmployee);
                i+=2;
            }

            ArrayList<Team> allTeams=company.getAllTeams();

                for(Team t:allTeams){
                    if(t.getHead().getName().equals(employeeName)){
                        boolean prov=false;
                        for(Team e:actingTeams){
                           if(e.getTeamName().equals(t.getTeamName())){
                               prov=true;
                              break;
                           }

                        }
                        if(!prov){
                            System.out.println("Missing input:  Please provide the acting head for "+t.getTeamName());
                            return;
                        }
                    }

                    }








            startDay = new Day(startDayString);
            endDay = new Day(endDayString);
            leave=new Leave(startDay,endDay,leaveType);

            int days=leave.calculateDays();



            if(leaveType.equals("AL")&&days>=7){
                System.out.println("To apply annual leave for 7 days or more, please use the Block Leave (BL) type.");
                return;
            }
            else if(leaveType.equals("BL")&&days<7){
                System.out.println("To apply annual leave for "+days+" days or less, you should use the normal Annual Leave (AL) type.");
                return;
            }

            if(leaveType.equals("AL")&&!employee.hasTakenBlockLeave()){
                int balance=employee.getAnnualLeaves();
                int maxNonBlock=Math.max(0,balance-7);
                if(days>maxNonBlock){
                    System.out.println("The annual leave is invalid.");
                    System.out.println("The current balance is " + balance + " days only.");
                    System.out.println("The employee has not taken any block leave yet.");
                    System.out.println("The employee can take at most " + maxNonBlock + " days of non-block annual leave");
                    System.out.println("because of the need to reserve 7 days for a block leave.");
                    return;
                }
            }




            Day systemDate = SystemDate.getInstance();
            if(startDay.compareTo(systemDate) < 0) {
                System.out.println("Wrong Date. Leave start date must not be earlier than the system date (" + systemDate.toString() + ")!");
                return;
            }



            if(employee.leaveOverlap(leave)){
                employee.printOverlap();
                return;
            }

            int leaveDays=leave.calculateDays();
            if(leaveType.equals("AL")||leaveType.equals("BL")){
                int rem= employee.getAnnualLeaves();
                if(leaveDays>rem){
                    System.out.println("Insufficient balance of annual leaves. "+rem+" days left only!");
                    return;
                }
            }
            if(leaveType.equals("SL")){
                int rem= employee.getRemainingSickLeaves();
                if(leaveDays>rem){
                    System.out.println("Insufficient balance of sick leaves. "+rem+" days left only!");
                    return;
                }
            }

            ArrayList<Team>teamcheck=company.getAllTeams();

            for(Team t:teamcheck){
                Team.ActingHead assign=t.getActingheadAssignment(employee,leave);
                if(assign!=null){
                    System.out.println("Cannot take leave.  "+employeeName+" is the acting head of "+t.getTeamName()+" during "+assign.toString().split(":")[0]+"!");
                    return;
                }
            }


            employee.addLeave(leave);

            for (int k = 0; k < actingTeams.size(); k++) {
                actingTeams.get(k).addActingHead(startDay, endDay, actingHeads.get(k));
            }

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
        Employee employee = company.findEmployee(employeeName);
        employee.removeLeave(leave);
        for (int k = 0; k < actingTeams.size(); k++) {
            actingTeams.get(k).removeActingHead(startDay, endDay, actingHeads.get(k));
        }
        addRedoCommand(this);
    }
    public void redoMe(){
        Company company = Company.getInstance();
        Employee employee = company.findEmployee(employeeName);
        employee.addLeave(leave);
        for (int k = 0; k < actingTeams.size(); k++) {
            actingTeams.get(k).addActingHead(startDay, endDay, actingHeads.get(k));
        }
        addUndoCommand(this);
    }
}