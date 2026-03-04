import java.net.*;

public class NetworkAnalyzer {

    public static void main(String[] args) {

        try {

            InetAddress localHost = InetAddress.getLocalHost();

            System.out.println("Network Packet Monitoring System");
            System.out.println("----------------------------------");

            System.out.println("Host Name: " + localHost.getHostName());
            System.out.println("Local IP Address: " + localHost.getHostAddress());

            System.out.println("\nTesting Network Connectivity...\n");

            InetAddress testAddress = InetAddress.getByName("google.com");

            if(testAddress.isReachable(3000)) {
                System.out.println("Network Status: Reachable");
            }
            else {
                System.out.println("Network Status: Not Reachable");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}