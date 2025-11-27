import java.io.*;
import java.net.*;

public class UDPChatServer {
    public static void main(String[] args) throws Exception {

        try (DatagramSocket ds = new DatagramSocket(5000);
             BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {

            byte[] recvBuf = new byte[1024];

            System.out.println("UDP Server started...");

            while (true) {
            DatagramPacket dp = new DatagramPacket(recvBuf, recvBuf.length);
            ds.receive(dp);

            String msg = new String(dp.getData(), 0, dp.getLength());
            System.out.println("Client: " + msg);

            if (msg.equalsIgnoreCase("bye")) {
                System.out.println("Client ended the chat.");
                break;
            }

            System.out.print("You: ");
            String reply = br.readLine();

            byte[] sendData = reply.getBytes();
            DatagramPacket dpSend = new DatagramPacket(
                    sendData, 
                    sendData.length,
                    dp.getAddress(), 
                    dp.getPort()
            );

            ds.send(dpSend);

            if (reply.equalsIgnoreCase("bye")) {
                System.out.println("Server ended the chat.");
                break;
            }
        }

        } 
    }
}
