import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class FileClient {
    public static void main(String[] args) throws Exception {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter server address: ");
        String address = keyboard.nextLine();
        System.out.print("Enter file name: ");
        String filename = keyboard.nextLine();

        // Create the client socket on port 5000.
        try (Socket socket = new Socket(address, 5000);
             DataOutputStream request = new DataOutputStream(socket.getOutputStream());
             DataInputStream reply = new DataInputStream(socket.getInputStream())) {
            request.writeUTF(filename);
            request.flush();
            if (!reply.readUTF().equals("OK")) {
                System.out.println("File not found on server.");
                keyboard.close();
                return;
            }

            long remaining = reply.readLong();
            File output = new File("client-" + new File(filename).getName());
            try (FileOutputStream contents = new FileOutputStream(output)) {
                byte[] buffer = new byte[1024];
                while (remaining > 0) {
                    int count = (int) Math.min(buffer.length, remaining);
                    reply.readFully(buffer, 0, count);
                    contents.write(buffer, 0, count);
                    remaining -= count;
                }
            }
            System.out.println("Saved as " + output.getName());
        }
        keyboard.close();
    }
}
