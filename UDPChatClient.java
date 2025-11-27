import java.io.*;
import java.net.*;

public class UDPChatClient {
    public static void main(String[] args) throws Exception {

        InetAddress ip = InetAddress.getByName("127.0.0.1");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        byte[] recvBuf = new byte[1024];

        try (DatagramSocket ds = new DatagramSocket()) {

            while (true) {
                System.out.print("You: ");
                String msg = br.readLine();
                byte[] sendData = msg.getBytes();

                DatagramPacket dp = new DatagramPacket(sendData, sendData.length, ip, 5000);
                ds.send(dp);

                if (msg.equalsIgnoreCase("bye")) {
                    System.out.println("Client ended the chat.");
                    break;
                }

                DatagramPacket dpReply = new DatagramPacket(recvBuf, recvBuf.length);
                ds.receive(dpReply);

                String reply = new String(dpReply.getData(), 0, dpReply.getLength());
                System.out.println("Server: " + reply);

                if (reply.equalsIgnoreCase("bye")) {
                    System.out.println("Server ended the chat.");
                    break;
                }
            }
        }
    }
}
