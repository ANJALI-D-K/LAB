import java.net.*;
import java.util.StringTokenizer;

public class TrigUDPServer {
    public static void main(String[] args) throws Exception {

        try (DatagramSocket ds = new DatagramSocket(6000)) {
            byte[] buf = new byte[1024];

            System.out.println("Trigonometry UDP Server running...");

            while (true) {
                DatagramPacket dp = new DatagramPacket(buf, buf.length);
                ds.receive(dp);

                String input = new String(dp.getData(), 0, dp.getLength());
                System.out.println("Client: " + input);

                StringTokenizer st = new StringTokenizer(input);
                String op = st.nextToken();
                double value = Double.parseDouble(st.nextToken());

                double result = switch (op.toLowerCase()) {
                    case "sin" -> Math.sin(Math.toRadians(value));
                    case "cos" -> Math.cos(Math.toRadians(value));
                    case "tan" -> Math.tan(Math.toRadians(value));
                    default -> Double.NaN;
                };

                String reply = "Result = " + result;
                byte[] sendData = reply.getBytes();

                DatagramPacket dpSend =
                    new DatagramPacket(sendData, sendData.length,
                                       dp.getAddress(), dp.getPort());

                ds.send(dpSend);
            }
        }
    }
}
