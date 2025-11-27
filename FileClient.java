import java.io.*;
import java.net.*;

public class FileClient {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("127.0.0.1", 8081);

            FileInputStream fis = new FileInputStream("send.txt");
            OutputStream os = s.getOutputStream();

            byte[] buffer = new byte[1024];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }

            System.out.println("File sent successfully.");

            fis.close();
            s.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
 
