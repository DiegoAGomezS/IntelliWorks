package org.example;


public class Main {
    public static void div(int a, int b) throws ArithmeticException {
        System.out.println(a/b);
    }

    public static void main(String[] args) {
        try {
            div(5, 0);
        }
        catch (Exception e) {
            System.out.println("Exception caught");
        }
    }
}