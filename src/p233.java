import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class p233 {
    public static void main(String[] args) throws IOException {
        try {
            FileReader filereader = new FileReader("example.txt");
            int num = filereader.read();
            while (num != -1) {
                System.out.println((char) num);
                num = filereader.read();
            }
            filereader.close();
        }catch (Exception e) {
            System.out.println(e);
        }
    }
}
