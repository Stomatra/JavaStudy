import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p236_2 {
    public static void main(String[] args) throws IOException {
        char c;
        int i;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        while((i=bufferedReader.read())!=-1){
            c=(char) i;
            System.out.print(c);
        }
        bufferedReader.close();
    }
}
