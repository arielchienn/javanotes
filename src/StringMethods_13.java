public class StringMethods_13 {

    public static void  main(String[] args) {

        String name = "   ako chan   ";

        //字串長度
        int length = name.length();
        System.out.println(length);

        //找該位置的字元
        char letter = name.charAt(0);
        System.out.println(letter);

        //找該字元的index
        int index = name.indexOf('a');
        System.out.println(index);

        //找該字元最後出現的位置
        index = name.lastIndexOf('a');
        System.out.println(index);

        //to upper case
        name = name.toUpperCase();
        System.out.println(name);
        //to lower case
        name = name.toLowerCase();
        System.out.println(name);

        //去空白
        name = name.trim();
        System.out.println(name);

        //取代
        name = name.replace(" ", "*");
        System.out.println(name);

        //字串是否空白
        System.out.println(name.isEmpty());

        //字串中是否包含某字串
        System.out.println(name.contains("ako"));

        //兩字串是否相同(case sensitivity)
        System.out.println(name.equals("Ako*chan"));

        //兩字串是否相同(ignore case sensitivity)
        System.out.println(name.equalsIgnoreCase("Ako*chan"));

    }
}
