import java.io.*;
import java.net.*;
public class client {

	public static void main(String[] args) throws UnknownHostException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String str1="";
		try (Socket sc = new Socket("localhost",9001);
			 DataInputStream din = new DataInputStream(sc.getInputStream());
			 DataOutputStream dout = new DataOutputStream(sc.getOutputStream())) {
			while(!str1.equals("bye"))
			{
				str1 = br.readLine();
				dout.writeUTF(str1);
				str1=din.readUTF();
				System.out.println("Server Says:"+str1);	
			}
		}	
	}
}