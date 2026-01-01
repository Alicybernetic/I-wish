package com.example.java2;

import java.net.ServerSocket;
import java.net.Socket;

public class WishServerMain {

    public static void main(String[] args) {

        try {
            // Create a server socket on port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Wish Server started on port 5000...");

            // Keep accepting clients forever
            while (true) {
                Socket client = serverSocket.accept(); // Wait for a client
                System.out.println("Client connected: " + client.getInetAddress());

                // Handle each client in a new thread
                ClientHandler handler = new ClientHandler(client);
                handler.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
