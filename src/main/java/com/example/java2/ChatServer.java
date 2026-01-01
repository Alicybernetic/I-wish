    package com.example.java2;


    import java.io.*;
    import java.net.ServerSocket;
    import java.net.Socket;
    import java.util.Set;
    import java.util.concurrent.ConcurrentHashMap;

    public class ChatServer {

        private static final int PORT = 5555;
        private static Set<PrintWriter> clients = ConcurrentHashMap.newKeySet();

        public static void main(String[] args) {

            System.out.println("Chat Server started...");

            try (ServerSocket serverSocket = new ServerSocket(PORT)) {

                while (true) {
                    Socket socket = serverSocket.accept();
                    System.out.println("Client connected");

                    new ClientHandler(socket).start();
                }

            } catch (IOException e) {
                System.err.println("Server error: " + e.getMessage());
            }
        }

        static class ClientHandler extends Thread {

            private Socket socket;
            private PrintWriter out;

            ClientHandler(Socket socket) {
                this.socket = socket;
            }

            public void run() {

                try (
                        BufferedReader in = new BufferedReader(
                                new InputStreamReader(socket.getInputStream()));
                ) {
                    out = new PrintWriter(socket.getOutputStream(), true);
                    clients.add(out);

                    String message;
                    while ((message = in.readLine()) != null) {
                        broadcast(message);
                    }

                } catch (IOException e) {
                    System.err.println("Client error: " + e.getMessage());
                } finally {
                    clients.remove(out);
                    try {
                        socket.close();
                    } catch (IOException ignored) {}
                }
            }

            private void broadcast(String message) {
                for (PrintWriter writer : clients) {
                    writer.println(message);
                }
            }
        }
    }
