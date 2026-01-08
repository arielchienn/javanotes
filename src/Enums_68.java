public class Enums_68 {
    public static void main(String[] args) {

        // enums = (enumerations) a special kind of class that
        // represents a fixed set of constants
        // they improve code readability and are easy to maintain
        // more efficient with switches than Strings

        //建object的時候直接打名字
        Day_68 day = Day_68.SUNDAY;

        System.out.println(day);
        System.out.println(day.getDayNumber());

        //用switch的時候用enum比用string更有效率
        switch (day){
            //java8不支援這種寫法
            //case MONDAY,
            //    TUESDAY :  System.out.println("it's weekday");
            case TUESDAY :  System.out.println("it's weekday");
            case SUNDAY :
                System.out.println("it's weekend");
        }

    }
}
