import java.nio.channels.ClosedByInterruptException;
import java.util.ArrayList;
import java.util.Collections;

public class Team implements Comparable<Team> {
    private String teamName;
    private Employee head;
    private Day dateSetup;
    private ArrayList<Employee> employees=new ArrayList<>();
    private ArrayList<Team> teams=new ArrayList<>();
    private ArrayList<ActingHead>  actingHeads=new ArrayList<>();
    public Team(String n, Employee hd)  {
        teamName = n;
        head = hd;
        try {
            dateSetup = SystemDate.getInstance().clone();
        }
        catch (CloneNotSupportedException e) {
            dateSetup = new Day(SystemDate.getInstance().toString());
        }

    }
    public class ActingHead implements Comparable<ActingHead> {
        private Day startDay;
        private Day endDay;
        private Employee actingHead;

        public ActingHead(Day startDay,Day endDay, Employee actingHead) {
            this.startDay=startDay;
            this.endDay=endDay;
            this.actingHead=actingHead;
        }

        @Override
        public int compareTo(ActingHead AnotherActingHead) {
            return startDay.compareTo(AnotherActingHead.startDay);
        }
        @Override
        public String toString() {
            return startDay.toString()+" to "+endDay.toString()+": "+actingHead.getName();
        }


    }
    public void addActingHead(Day startDay,Day endDay, Employee actingHead) {
        actingHeads.add(new ActingHead(startDay,endDay,actingHead));
        Collections.sort(actingHeads);
    }
    public void removeActingHead(Day startDay,Day endDay, Employee actingHead) {
        ActingHead toRemove=null;
        for(ActingHead a: actingHeads){
            if(a.startDay.compareTo(startDay)==0&&a.endDay.compareTo(endDay)==0&&a.actingHead.getName().equals(actingHead.getName())){
                toRemove=a;
                break;
            }
        }
        if(toRemove!=null){
            actingHeads.remove(toRemove);
        }
    }
    public String getTeamName() {
        return teamName;
    }
    public static void list(ArrayList<Team> list)
    {
        //Learn: "-" means left-aligned
        System.out.printf("%-30s%-10s%-13s\n", "Team Name", "Leader","Setup Date");
        for (Team t : list)
            System.out.printf("%-30s%-10s%-13s\n",t.teamName,t.head.getName(),t.dateSetup);
    }
    @Override
    public int compareTo(Team another) {
        return this.teamName.compareTo(another.teamName);
    }
    public boolean teamExists(String name){
        if (teamName.equals(name)){
            return true;
        }
        return false;
    }
    public Employee getHead() {
        return head;
    }
    public void addMember(Employee e){
        employees.add(e);
    }
    public void removeMember(Employee e){
        employees.remove(e);
    }
    public boolean checkMember(String name){
        for(Employee s:employees){
            if(s.getName().equals(name)){
                return true;
            }
        }
       if(name.equals(head.getName())){
            return true;
        }

        return false;
    }
    public void ListEmployees()
    {
        ArrayList<Employee> list=new ArrayList<>();
        list.add(head);
        list.addAll(employees);
        Collections.sort(list);
        System.out.println(this.getTeamName()+":");
        for(Employee e:list){
            if(e.getName().equals(head.getName())){
                System.out.println(e.getName()+" (Head of Team)");
            }
            else{
                System.out.println(e.getName());
            }
        }
        if(!actingHeads.isEmpty()){
            System.out.println("Acting heads:");
            for(ActingHead a:actingHeads){
                System.out.println(a.toString());
            }
        }
        System.out.println();

        list.clear();
    }
    public ActingHead getActingheadAssignment(Employee e,Leave leave)
    {
        for(ActingHead a:actingHeads){
            if(!a.actingHead.getName().equals(e.getName())){
                continue;
            }

            Leave l=new Leave(a.startDay,a.endDay,"Acting");
                    if(l.leavecompare(leave)){
                        return a;
                    }

        }
        return null;
    }

}
