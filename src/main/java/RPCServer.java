import org.apache.xmlrpc.server.PropertyHandlerMapping;
import org.apache.xmlrpc.server.XmlRpcServer;
import org.apache.xmlrpc.webserver.WebServer;

public class RPCServer {

    /**
     * This class contains the methods that the client can call remotely.
     * All public methods in this class will be exposed by the server.
     */
    public static class Calculator {
        public int add(int x, int y) {
            System.out.println("Executing add(" + x + ", " + y + ")");
            return x + y;
        }

        public int subtract(int x, int y) {
            System.out.println("Executing subtract(" + x + ", " + y + ")");
            return x - y;
        }

        public int multiply(int x, int y) {
            System.out.println("Executing multiply(" + x + ", " + y + ")");
            return x * y;
        }

        public double divide(int x, int y) {
            System.out.println("Executing divide(" + x + ", " + y + ")");
            if (y == 0) {
                // XML-RPC can handle exceptions. The client will receive this error.
                throw new ArithmeticException("Cannot divide by zero.");
            }
            return (double) x / y;
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println("Starting Java XML-RPC Server...");

            // The WebServer is a simple HTTP server for XML-RPC requests.
            WebServer webServer = new WebServer(3000);
            XmlRpcServer xmlRpcServer = webServer.getXmlRpcServer();

            // This maps a name ("calculator") to our Calculator class.
            PropertyHandlerMapping phm = new PropertyHandlerMapping();
            phm.addHandler("calculator", Calculator.class);
            xmlRpcServer.setHandlerMapping(phm);

            // Start the server
            webServer.start();

            System.out.println("Server started successfully on port 8080.");
            System.out.println("Waiting for client requests...");

        } catch (Exception exception) {
            System.err.println("Java Server Error: " + exception.getMessage());
        }
    }
}
