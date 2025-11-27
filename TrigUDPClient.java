import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;

public class TrigUDPClient {
    public static void main(String[] args) throws Exception {

        try (DatagramSocket ds = new DatagramSocket()) {
        InetAddress ip = InetAddress.getByName("127.0.0.1");

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter operation (sin/cos/tan) and angle (e.g., sin 30): ");
        String msg = br.readLine();

        byte[] buf = msg.getBytes();

        DatagramPacket dp =
                new DatagramPacket(buf, buf.length, ip, 6000);

        ds.send(dp);

        byte[] recv = new byte[1024];
        DatagramPacket dpReply = new DatagramPacket(recv, recv.length);
        ds.receive(dpReply);

        String ans = new String(dpReply.getData(), 0, dpReply.getLength());
        System.out.println(ans);
        }
    }
}
