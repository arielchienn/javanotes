import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFiles_59 {
    public static void main(String[] args) {

        // how to read a file using java (3 popular options)

        // ButteredReader + FileReader : best for reading text files line-by-line
        // FileInputStream : best for binary files (e.g., images, audio files)
        // RandomAccessFile : best for read/write specific portions of a large file

        String filePath = "test.txt";

        //一定要pass reader object才能用
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while ((line = reader.readLine()) != null){
                //如果讀不到=沒有了, 會是null
                System.out.println(line);
            }

        }catch (FileNotFoundException e){

        } catch (IOException e) {
        }

    }
}
