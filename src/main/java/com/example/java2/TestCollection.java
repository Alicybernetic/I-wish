package com.example.java2;
import java.util.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;
import java.util.TreeSet;
//set is unique and sorted


public class TestCollection {

    public static void main(String[] args) {

         //Case-insensitive TreeSet , to avoid printing gamal at the last //Ignores uppercase & lowercase while sorting
        TreeSet<String> names = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add a name");
            System.out.println("2. Display all names");
            System.out.println("3. Search for a name");
            System.out.println("4. Remove a name");
            System.out.println("5. Show total number of names");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter name to add: ");
                    String name = sc.nextLine();
                    if (names.add(name)) {
                        System.out.println("Name added successfully.");
                    } else {
                        System.out.println("Name already exists.");
                    }
                    break;

                case 2:
                    if (names.isEmpty()) {
                        System.out.println("No names to display.");
                    } else {
                        System.out.println("Names (sorted):");
                        for (String n : names) {
                            System.out.println(n);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String search = sc.nextLine();
                    if (names.contains(search)) {
                        System.out.println("Name found.");
                    } else {
                        System.out.println("Name not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter name to remove: ");
                    String remove = sc.nextLine();
                    if (names.remove(remove)) {
                        System.out.println("Name removed.");
                    } else {
                        System.out.println("Name not found.");
                    }
                    break;

                case 5:
                    System.out.println("Total names: " + names.size());
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();


//        //No order in map , keys must be unique
//        HashMap<Integer , String> hm = new HashMap<Integer , String>(); //stored data in key-value pairs , Integer is the key and string is the value
//
//        hm.put(100,"Marmoush");
//        hm.put(101,"Abotrika");
//        hm.put(102,"Salah");
//
//        for(Map.Entry m:hm.entrySet()){
//            System.out.println(m.getKey()+" "+m.getValue());
//        }
//
//        System.out.println(hm.get(101));
//        System.out.println(hm.size());
//
//        for (Integer key : hm.keySet()) {
//            System.out.println(key);
//        }



    }

}
