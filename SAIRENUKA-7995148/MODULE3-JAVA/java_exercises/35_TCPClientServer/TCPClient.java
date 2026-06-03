// Exercise 35: TCP Client-Server Chat (Client)
// Objective: Use Java sockets for TCP communication.
// Make sure TCPServer.java is running first.

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    private static final String HOST = "localhost";
    private static final int    PORT = 9999;

    public static void main(String[] args) throws Exception {
        System.out.println("Connecting to server at " + HOST + ":" + PORT);

        try (Socket socket = new Socket(HOST, PORT)) {
            BufferedReader in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter    out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            // Read welcome message
            System.out.println("Server: " + in.readLine());

            String message;
            while (true) {
                System.out.print("You: ");
                message = console.readLine();
                out.println(message);
                if ("bye".equalsIgnoreCase(message)) {
                    System.out.println("Server: " + in.readLine());
                    break;
                }
                System.out.println("Server: " + in.readLine());
            }
        }
    }
}
