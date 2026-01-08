public class SubStrings_14 {
    public static void  main(String[] args) {

        // .substring(start, end) 包含開始不包含結尾

        String email = "123@gmail.com";
        String username = email.substring(0,3);
        username = email.substring(0,email.indexOf("@"));
        //也可以不用輸入結尾
        String domain = email.substring(4);
        domain = email.substring(email.indexOf("@")+1);

        System.out.println(username);
        System.out.println(domain);

    }
}
