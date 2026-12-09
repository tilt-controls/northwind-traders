package com.pluralsight;

public class App {
    public static void main(String[] args) {
         String password = System.getenv("DB_PASSWORD");

         if (password == null) {
             System.out.println("No password set");
         } else {
             System.out.println("Password length: " + password.length());
         }
    }
}
