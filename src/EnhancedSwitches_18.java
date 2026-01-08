public class EnhancedSwitches_18 {
    public static void  main(String[] args) {


        // enhanced switch = a replacement to many else if statements
        //(java 14 feature)

        String day = "Monday";

        switch (day) {
            case "Monday" -> System.out.println("It's weekday");
            case "Saturday", "sunday" -> System.out.println("It's weekday");
            default -> System.out.println("default");
        }


        int num = 2;

        switch (num) {
            //String:  case "Sunday":
            case 1:
                System.out.println("一");
                break;
            case 2:
                System.out.println("二");
                break;
            case 3:
                System.out.println("三");
                break;
            default:
                System.out.println("エラー");
        }

    }
}
