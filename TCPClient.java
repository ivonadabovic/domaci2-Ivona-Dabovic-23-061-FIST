import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {
            
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            for (int i = 1; i <= 100; i++) {
                out.println("Zdravo Servere, ovo je poruka " + i);
                String odgovor = in.readLine();
                System.out.println("Odgovor od servera: " + odgovor);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}