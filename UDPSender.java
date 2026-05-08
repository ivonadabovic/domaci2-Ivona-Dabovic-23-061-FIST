import java.net.*;

public class UDPSender {
    public static void main(String[] args) {
        try (DatagramSocket ds = new DatagramSocket()) {
            InetAddress ip = InetAddress.getByName("localhost");

            for (int i = 1; i <= 100; i++) {
                String str = "UDP poruka broj " + i;
                DatagramPacket dp = new DatagramPacket(str.getBytes(), str.length(), ip, 6000);
                
                ds.send(dp);
                System.out.println("Poslato: " + str);
                Thread.sleep(500); // Pauza od pola sekunde između slanja
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}