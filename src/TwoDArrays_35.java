public class TwoDArrays_35 {

    public static void main(String[] args) {

        // 2D array = an array where each element is an array
        // = multidimensional arrays
        // useful for storing a matrix(矩陣) of data

        String[] fruits = {"apple", "banana"};
        String[] drinks = {"water", "milk", "tea"};

        String[][] groceries = {fruits, drinks};
        // 或是String[][] groceries = {{"apple", "banana"},
        //                             {"water", "milk", "tea"}};
        // [0][0]"apple" [0][1] "banana"
        // [1][0]"water" [1][1] "milk" [1][2]"tea"
        // [row][column]

        //第一層在groceries裡的element的dataType是array, 所以用array
        for(String[] foods : groceries){
            //依序處理2個array裡面的值
            for(String food : foods){
                System.out.print(food + " ");
            }
            System.out.println();
        }


    }
}
