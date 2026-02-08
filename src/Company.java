import java.util.ArrayList;
import java.util.Collections;
public class Company {
    private ArrayList<Employee> allEmployees;
    private ArrayList<Team> allTeams;
    private static Company instance = new Company();
    private Company() {
        allEmployees = new ArrayList<>();
        allTeams = new ArrayList<>();
    }
    public static Company getInstance(){return instance;}
    public Employee createEmployee(String name,int annul){
        Employee e = new Employee(name,annul);
        allEmployees.add(e);
        Collections.sort(allEmployees);
        return e;
    }
    public Team createTeam(String name, String head)//See how it is called in main()
    {
        Employee e = Employee.searchEmployee(allEmployees, head);

        Team t = new Team(name,e);
        allTeams.add(t);
        Collections.sort(allTeams); // allTeams
        return t; // the return value is useful for later undoable command.
    }
    public void addTeam(Team team) {
        if (team != null && !allTeams.contains(team)) {
            allTeams.add(team);
            Collections.sort(allTeams);
        }
    }
    public void removeTeam(Team team)
    {
        if(team==null)
            return;
        allTeams.remove(team);
        Collections.sort(allTeams);

    }
    public void listTeams() //See how it is called in main()
    {
        Team.list(allTeams); // allTeams
    }
    public void listEmployees() {
        for (Employee e : allEmployees) {
            System.out.println(e);
        }
    }

    public void addEmployee(Employee e){
        allEmployees.add(e);
        Collections.sort(allEmployees);
    }
    public Employee findEmployee(String name){
        Employee employee=null;
        for (Employee e : allEmployees) {
            if(e.getName().equals(name)){
                employee=e;
            }
        }
        return employee;
    }
    public Team findTeam(String name){
        Team team=null;
        for (Team t : allTeams) {
            if(t.getTeamName().equals(name)){
                team=t;
            }
        }
        return team;
    }
    public ArrayList<Team> getAllTeams(){
        return allTeams;
    }
    public void removeEmployee(Employee e){
        allEmployees.remove(e);
    }
    public boolean teamExists(String name){
        for (Team t : allTeams) {
            if(t.getTeamName().equals(name)){
                return true;
            }

        }
        return false;
    }
    public void addTeamMember(String teamName,String memberName){
        Employee e = findEmployee(memberName);

        Team t = findTeam(teamName);

        if(!t.checkMember(memberName)&&!t.getHead().getName().equals(memberName)){
            t.addMember(e);
        }


    }
    public void removeTeamMember(String teamName,String memberName){
        Employee e = findEmployee(memberName);
        if(e==null){
            return;
        }
        Team t = findTeam(teamName);
        if(t==null){
            return;
        }
        t.removeMember(e);
    }
    public void listRoles(String name)
    {
        boolean printed=false;
        for (Team t : allTeams) {
            if(t.getHead().getName().equals(name)) {
                System.out.println(t.getTeamName()+ " (Head of Team)");
                printed=true;
            }else if(t.checkMember(name)){
                    System.out.println(t.getTeamName());
                    printed=true;
                }

            }
        if(!printed){
            System.out.println("No role");
        }
        }
        public void listTeamMembers()
        {

            for (Team t : allTeams) {
                t.ListEmployees();
            }
        }
        public boolean checkEmployeeinTeam(String name){
            for(Team t : allTeams){
                if(t.checkMember(name)){
                    return true;
                }
            }
            return false;
        }
        public void listAllLeaves()
        {
            for (Employee e : allEmployees) {
                System.out.println(e.getName()+":");
                e.listLeaves();
            }
        }
    }




