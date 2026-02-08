public class CmdStartNewDay extends RecordedCommand{
    String day;
    public void execute(String[] cmdParts)
    {
        Company company = Company.getInstance();

        String name = cmdParts[1];
        Day d=SystemDate.getInstance();
        day=d.toString();
        d.set(name);


        addUndoCommand(this);
        clearRedoList();
        System.out.println("Done.");

    }
    public void undoMe(){
       Day d=SystemDate.getInstance();
       d.set(day);
        addRedoCommand(this);
    }
    public void redoMe(){
        Day d=SystemDate.getInstance();
        d.set(day);
        addUndoCommand(this);
    }}
