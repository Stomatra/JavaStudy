import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p236_1 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferReader = new BufferedReader(new FileReader("BufferedReaderTest.txt"));
        String str=bufferReader.readLine();
        while(str!=null){
            System.out.println(str+'\n');
            str=bufferReader.readLine();
        }
        bufferReader.close();
    }
}
