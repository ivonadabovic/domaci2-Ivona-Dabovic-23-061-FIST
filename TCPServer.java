import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server je pokrenut i čeka klijenta...");

            // Prihvata vezu od klijenta
            Socket socket = serverSocket.accept();
            System.out.println("Klijent se povezao!");

            // Alati za čitanje i slanje poruka
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Razmjena 100 poruka
            for (int i = 1; i <= 100; i++) {
                String porukaOdKlijenta = in.readLine();
                System.out.println("Klijent kaže: " + porukaOdKlijenta);
                out.println("Server primio poruku br. " + i);
            }

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}