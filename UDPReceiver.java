import java.net.*;

public class UDPReceiver {
    public static void main(String[] args) {
        try (DatagramSocket ds = new DatagramSocket(6000)) {
            System.out.println("Receiver: Čekam UDP pakete na portu 6000...");
            
            byte[] buffer = new byte[1024];

            int count = 0;
            for (int i = 1; i <= 100; i++) {
                DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
                ds.receive(dp);
                String poruka = new String(dp.getData(), 0, dp.getLength());
                count++; // Povećavamo brojač za svaku primljenu poruku
                System.out.println("Primljeno: " + poruka);
}
System.out.println("EKSPERIMENT GOTOV. Ukupno poslato: 100, Ukupno primljeno: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}