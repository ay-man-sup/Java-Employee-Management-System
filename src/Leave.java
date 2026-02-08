public class Leave implements Comparable<Leave>{
    private Day startDay;
    private Day endDay;
    private String leaveType;

    public Leave(Day startDay, Day endDay, String leaveType) {
        this.startDay=startDay;
        this.endDay=endDay;
        this.leaveType=leaveType;
    }
    public Day getStartDay() {
        return startDay;
    }
    public Day getEndDay() {
        return endDay;
    }
    public String getLeaveType() {
        return leaveType;
    }
    @Override
    public int compareTo(Leave leave) {
        return this.startDay.compareTo(leave.startDay);

    }
    @Override
    public String toString() {
        return startDay.toString()+" to "+endDay.toString()+" ["+leaveType+"]";
    }
    public boolean leavecompare(Leave leave){
        boolean startsBeforeOrOnEnd=false;
        if (this.startDay.compareYear(leave.endDay)<0) {
            startsBeforeOrOnEnd=true;
        } else if (this.startDay.compareYear(leave.endDay)==0) {
            if (this.startDay.compareMonth(leave.endDay)<0) {
                startsBeforeOrOnEnd=true;
            } else if (this.startDay.compareMonth(leave.endDay)==0) {
                if (this.startDay.compareDay(leave.endDay)<=0) {
                    startsBeforeOrOnEnd=true;
                }
            }
        }
        boolean endsOnOrAfterStart=false;
        if (this.endDay.compareYear(leave.startDay)>0) {
            endsOnOrAfterStart=true;
        } else if (this.endDay.compareYear(leave.startDay)==0) {
            if (this.endDay.compareMonth(leave.startDay)>0) {
                endsOnOrAfterStart=true;
            } else if (this.endDay.compareMonth(leave.startDay)==0) {
                if (this.endDay.compareDay(leave.startDay)>=0){
                    endsOnOrAfterStart=true;
                }
            }
        }

        return startsBeforeOrOnEnd && endsOnOrAfterStart;
    }
    public int calculateDays(){
        int days=1;
        Day current=new Day(startDay.toString());

        while(current.compareTo(endDay)<0){
            days++;
            current=nextDay(current);
        }
        return days;
    }
    private Day nextDay(Day day){
        String dateStr=day.toString();
        String[] parts=dateStr.split("-");
        int d=Integer.parseInt(parts[0]);
        int y=Integer.parseInt(parts[2]);
        String months="JanFebMarAprMayJunJulAugSepOctNovDec";
        int m = months.indexOf(parts[1])/3 + 1;



        int []daysinmonth={31,28,31,30,31,30,31,31,30,31,30,31};
        if(Day.isLeapYear(y)){
            daysinmonth[1]=29;
        }
        d++;
        if(d>daysinmonth[m-1]){
            d=1;
            m++;
            if(m>12){
                m=1;
                y++;
            }
        }
        return new Day(y,m,d);
    }
    }

