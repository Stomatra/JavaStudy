enum Day{
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
}

class DayEnum{
    Day day;

    public DayEnum(Day day){
        this.day=day;
    }

    public void matching(){
        switch (day){
            case MONDAY:
                System.out.println("今天是星期一");
                break;
            case FRIDAY:
                System.out.println("今天是星期五");
                break;
            case SATURDAY:
                System.out.println("今天是星期六");
                break;
            case SUNDAY:
                System.out.println("今天是星期天");
                break;
            default:
                System.out.println("一周的中间");
                break;

        }
    }
}

public class p103 {
    public static void main(String[] args) {
        DayEnum firstday=new DayEnum(Day.MONDAY);
        firstday.matching();
        DayEnum secondday=new DayEnum(Day.TUESDAY);
        secondday.matching();
        DayEnum fifthday=new DayEnum(Day.FRIDAY);
        fifthday.matching();
        DayEnum seventhday=new DayEnum(Day.SATURDAY);
        seventhday.matching();
        DayEnum eighthday=new DayEnum(Day.SUNDAY);
        eighthday.matching();
    }
}
