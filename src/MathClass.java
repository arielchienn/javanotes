public class MathClass {

    public static void  main(String[] args){

        System.out.println(Math.PI);

        double result;

        //次方
        result = Math.pow(2, 3);
        System.out.println(result);

        //絕對值
        result = Math.abs(-10);
        System.out.println(result);

        //開根號
        result = Math.sqrt(9);
        System.out.println(result);

        //四捨五入
        result = Math.round(3.3);
        System.out.println(result);

        //強制round up
        result = Math.ceil(3.3);
        System.out.println(result);

        //強制round down
        result = Math.floor(3.3);
        System.out.println(result);

        //max value
        result = Math.max(10, 20);
        System.out.println(result);

        //min value
        result = Math.min(10, 20);
        System.out.println(result);

    }
}
