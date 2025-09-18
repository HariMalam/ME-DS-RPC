import org.apache.xmlrpc.client.XmlRpcClient;
import org.apache.xmlrpc.client.XmlRpcClientConfigImpl;

import java.net.URL;
import java.util.Scanner;

public class RPCClient {

    public static void main(String[] args) {
        try {
            // Client Configuration
            XmlRpcClientConfigImpl config = new XmlRpcClientConfigImpl();
            config.setServerURL(new URL("https://test.harimalam.in/xmlrpc"));
            XmlRpcClient client = new XmlRpcClient();
            client.setConfig(config);

            Scanner scanner = new Scanner(System.in);

            // Loop to keep the client running
            while (true) {
                System.out.println("\n--- Remote Calculator ---");
                System.out.println("Enter operation (add, subtract, multiply, divide) or 'exit' to quit:");
                String operation = scanner.nextLine().trim().toLowerCase();

                if ("exit".equals(operation)) {
                    System.out.println("Exiting client.");
                    break;
                }

                if (!operation.matches("add|subtract|multiply|divide")) {
                    System.out.println("Invalid operation. Please try again.");
                    continue;
                }

                System.out.print("Enter first number: ");
                int num1 = scanner.nextInt();
                System.out.print("Enter second number: ");
                int num2 = scanner.nextInt();
                scanner.nextLine(); // Consume the rest of the line

                Object[] params = new Object[]{num1, num2};
                String remoteMethod = "calculator." + operation;

                try {
                    // Execute the remote procedure call
                    Object result = client.execute(remoteMethod, params);
                    System.out.println(">>> Server Response: " + result);
                } catch (Exception e) {
                    System.err.println("Error calling remote method: " + e.getMessage());
                }
            }
        } catch (Exception exception) {
            System.err.println("Java Client Error: " + exception.getMessage());
        }
    }
}
