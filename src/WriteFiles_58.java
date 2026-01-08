import java.io.FileWriter;
import java.io.IOException;

public class WriteFiles_58 {
    public static void main(String[] args) {

        // how to write a file using java (4 popular options)

        // FileWriter = good for small or medium-sized text files
        // BufferedWriter = better performance for large amounts of text
        // PrintWriter = best for structured data, like reports or logs
        // FileOutputStream = best for binary files (e.g., images, audio files)

        //多行String, 三個""", java 8不支援
        //String textContent = """
        //好多好多字~~~~~~~~~~~
        //""";

        // FileWriter objectName = new FileWriter(file path/file name)
        try(FileWriter writer = new FileWriter("test.txt")){
            //不存在的話會自己建檔
            //指定路徑: (C:\\Users\\HP\\Desktop\\test.txt) 只有一個\會被視為escape sequence
            //寫檔
            writer.write("I like cake");

        }catch (IOException e){
            //開檔有問題的話走這
            System.out.println("could not write file");
        }

    }
}