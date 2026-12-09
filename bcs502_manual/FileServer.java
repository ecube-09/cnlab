import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class FileServer {
    public static void main(String[] args) throws Exception {
        // Create the server socket on port 5000.
        try (ServerSocket server = new ServerSocket(5000)) {
            while (true) {
                try (Socket socket = server.accept();
                     DataInputStream request = new DataInputStream(socket.getInputStream());
                     DataOutputStream reply = new DataOutputStream(socket.getOutputStream())) {
                    String filename = request.readUTF();
                    File file = new File(filename);
                    if (!file.isFile()) {
                        reply.writeUTF("NOT_FOUND");
                        reply.flush();
                        continue;
                    }

                    reply.writeUTF("OK");
                    reply.writeLong(file.length());
                    try (FileInputStream contents = new FileInputStream(file)) {
                        byte[] buffer = new byte[1024];
                        int read;
                        while ((read = contents.read(buffer)) != -1) {
                            reply.write(buffer, 0, read);
                        }
                    }
                    reply.flush();
                }
            }
        }
    }
}
