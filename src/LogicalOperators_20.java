public class LogicalOperators_20 {
    public static void  main(String[] args) {

        // && = and
        // || = or
        // ! = not

        double temp = 20;
        boolean isSunny = true;

        //可以用多個判斷
        if(temp <=10 || !isSunny || temp >= 0){
            System.out.println("X || X || O => O");
        }

        if(temp <=10 && !isSunny || temp >= 0){
            System.out.println("X && X || O => O");
        }

        //可以加括號
        if((temp <=10 || isSunny) || temp <= 0){
            System.out.println("(X || O)|| X => O");
        }


    }
}
