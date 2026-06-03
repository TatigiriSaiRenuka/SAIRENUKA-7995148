// Exercise 35: TCP Client-Server Chat (Server)
// Objective: Use Java sockets for TCP communication.
// Run this FIRST in one terminal, then run TCPClient.java in another.

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    private static final int PORT = 9999;

    public static void main(String[] args) throws Exception {
        System.out.println("Server starting on port " + PORT + "...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Waiting for client connection...");
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress());

            BufferedReader in  = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter    out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

            out.println("Welcome! You are connected to the Java TCP Server.");

            String clientMsg, serverMsg;
            while ((clientMsg = in.readLine()) != null) {
                System.out.println("Client: " + clientMsg);
                if ("bye".equalsIgnoreCase(clientMsg)) {
                    out.println("Goodbye!");
                    break;
                }
                System.out.print("Server reply: ");
                serverMsg = console.readLine();
                out.println(serverMsg);
            }
            System.out.println("Connection closed.");
        }
    }
}
