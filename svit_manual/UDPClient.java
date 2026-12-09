import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket client = new DatagramSocket()) {
            InetAddress server = InetAddress.getByName("localhost");
            byte[] message = "Hello Server".getBytes(StandardCharsets.UTF_8);
            client.send(new DatagramPacket(message, message.length, server, 9876));

            byte[] buffer = new byte[1024];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            client.receive(reply);
            System.out.println("From server: " + new String(
                    reply.getData(), reply.getOffset(), reply.getLength(),
                    StandardCharsets.UTF_8));
        }
    }
}
