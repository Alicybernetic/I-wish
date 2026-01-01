package com.example.java2;

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

//        dao.insertStudent("Ahmed", 22);
//        dao.insertStudent("Sara", 21);
//        dao.insertStudent("Amr", 20);
//        dao.insertStudent("Kamel", 18);


        System.out.println("----- All Students -----");



//        dao.deleteStudent(4);
        dao.getAllStudents();

    }
}
