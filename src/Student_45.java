public class Student_45 extends Person_45 {

    double gpa = 0;

    Student_45(String first, String last, double gpa){
        //因為在parent的constructor裡需要這兩個參數
        //java規定要用super傳入給parent
        //如果parent不需要參數就不需要super
        super(first, last);
        this.gpa = gpa;
    }

}
