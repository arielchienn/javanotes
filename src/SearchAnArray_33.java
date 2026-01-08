public class SearchAnArray_33 {

    public static void main(String[] args) {

         int[] numbers = {1, 9 ,2};
         int target = 2;

        //linear search using comparison operator
         for (int i = 0 ; i < numbers.length ; i++){
                if(target == numbers[i]){
                    System.out.println(numbers[i]);
                    break;
                }
         }

         //using equals method
        //if(fruits[i].equals(target))

    }

}
