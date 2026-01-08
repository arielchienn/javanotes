public class o46fish extends Animal_44 {

    //@アノテーション（annotation、注釈）
    /*
    このとき、「コーディングスタイルについてルールを決めて、
    そのルールに従ったコードを記述する」という方法がありますが、
    文書や口頭による申し合わせでは徹底できないことがあります。
    これを徹底させるためにアノテーションは利用できます。
     */

    String name = "ako";

    // 使用@的註釋，java會檢查下面的code是否符合要求
    @Override
    void eat(){
        System.out.println("not eating");
    }

    //因為用sout時會call到toString(), 在這邊複寫掉, 之後用sout時就會直接print出想要的格式
    @Override
    public String toString(){
        return this.name +" fish override";
    }


}
