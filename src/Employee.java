import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Employee implements Comparable<Employee>{
    private static final int MAX_LEAVES=135;
    private String name;
    private int annualLeaves;
    private ArrayList<Leave> leaves=new ArrayList<>();
    private ArrayList<Leave> leaveoverlap=new ArrayList<>();
    public Employee(String n, int yle) {
        name = n;
        annualLeaves = yle;
    }
    public String getName() {return name;}
    public static Employee searchEmployee(ArrayList<Employee> list,  String nameToSearch) {
        Employee employee = null;
        for(Employee e:list){
        if(e.getName().equals(nameToSearch)){return e;}

        }
        return null;
    }
    @Override
    public int compareTo(Employee another) {
        return this.name.compareTo(another.name);
    }
    @Override
    public String toString() {
        return name + " (Entitled Annual Leaves: "+annualLeaves+" days)";
    }
    public static boolean isValidAnnualLeaves(int leaves){
        return leaves>=0&&leaves<=300;
    }
    public void addLeave(Leave leave) {
        leaves.add(leave);
        Collections.sort(leaves);
    }
    public void removeLeave(Leave leave) {
        leaves.remove(leave);
        Collections.sort(leaves);
    }
    public void listLeaves(){
        boolean chuti=true;
        Collections.sort(leaves);
        for(Leave leave:leaves){
            chuti=false;
            System.out.println(leave);
        }
        if(chuti){
            System.out.println("No leave record");
        }
    }
    public ArrayList<Leave> getLeaves() {
        return leaves;
    }
    public boolean leaveOverlap(Leave leave){
        leaveoverlap.clear();
        boolean chuti=false;
        for(Leave leave1:leaves){
            if(leave1.leavecompare(leave)){
                leaveoverlap.add(leave1);
                chuti=true;

            }
        }
        return chuti;



    }
    public void printOverlap(){
        Collections.sort(leaveoverlap);
        System.out.println("Leave overlapped: The leave period "+leaveoverlap.get(0).toString()+" is found!");

    }
    public int getAnnualLeaves() {
        int usedLeave=0;
        for(Leave leave:leaves){
            String leavetype=leave.getLeaveType();
            if(leavetype.equals("BL")||leavetype.equals("AL")){
                usedLeave+=leave.calculateDays();
            }
        }
        return annualLeaves-usedLeave;
    }
    public int getRemainingSickLeaves(){
        int usedLeave=0;
        for(Leave leave:leaves){
            if(leave.getLeaveType().equals("SL")){
                usedLeave+=leave.calculateDays();
            }
        }
        return MAX_LEAVES-usedLeave;
    }
    public boolean hasTakenBlockLeave(){
        for(Leave leave:leaves){
            if(leave.getLeaveType().equals("BL")){
                return true;
            }

        }
        return false;
    }


}
