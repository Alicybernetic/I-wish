package com.example.java2;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientTest {

    public static void main(String[] args) {

        try {
            // Connect to the server
            Socket socket = new Socket("localhost", 5000);
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            Scanner sc = new Scanner(System.in);

            System.out.println("Choose action: 1 = Register, 2 = Login");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                out.writeObject("REGISTER");

                System.out.print("Enter username: ");
                String username = sc.nextLine();
                System.out.print("Enter email: ");
                String email = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();

                out.writeObject(username);
                out.writeObject(email);
                out.writeObject(password);

                String response = (String) in.readObject();
                System.out.println("Server response: " + response);

            } else if (choice == 2) {
                out.writeObject("LOGIN");

                System.out.print("Enter username: ");
                String username = sc.nextLine();
                System.out.print("Enter password: ");
                String password = sc.nextLine();

                out.writeObject(username);
                out.writeObject(password);

                String response = (String) in.readObject();
                System.out.println("Server response: " + response);
            }

            sc.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
