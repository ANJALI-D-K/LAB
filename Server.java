import java.io.*;
import java.net.*;
public class Server {

	
public static void main(String[] args) throws UnknownHostException, IOException {
		
		try (ServerSocket ss = new ServerSocket(9001);
			 Socket s = ss.accept();
			 DataInputStream din = new DataInputStream(s.getInputStream());
			 DataOutputStream dout = new DataOutputStream(s.getOutputStream())) {
			
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			
			String str1="";
			while(!str1.equals("bye"))
			{
				str1 = din.readUTF();
				System.out.println("Client Says:"+str1);
				str1= br.readLine();
				dout.writeUTF(str1);		
			}
		}	
		
	}
}
