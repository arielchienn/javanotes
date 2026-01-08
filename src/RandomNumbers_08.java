import java.util.Random;

public class RandomNumbers_08 {

    public static void main(String[] args){

        Random random = new Random();
        int number;

        //範圍很大
        number = random.nextInt();
        //在0-2之間的數字
        number = random.nextInt(3);
        //在1-3之間的數字
        number = random.nextInt(3) + 1;

        //random double, boolean
        //random.nextDouble()
        //random.nextBoolean()

        System.out.println(number);

    }

}
