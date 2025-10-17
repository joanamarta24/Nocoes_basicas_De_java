package org.example.exercicios;

public class EXER01 {
public static void main(String[] args){
    int a = 10;
    int b = 5;
    System.out.println("Operações básicas em Java:");
    System.out.println("--------------------------");
    System.out.println("Soma: " + (a + b));
    System.out.println("Subtração:" + (a - b));
    System.out.println("Multiplicação:" +(a * b));
    System.out.println("Divisão: " +(a /b));
    System.out.println("Resto da divisão (módulo): " + (a % b));


    // Operações lógicas e relacionais
    System.out.println("\nOperações lógicas e relacionais:");
    System.out.println("----------------------------");
    System.out.println("a > b : " + (a > b));
    System.out.println("a < b : " + (a < b));
    System.out.println("a == b : " + (a == b));
    System.out.println("a != b : " + (a != b));
    System.out.println("(a > b) && (b > 0): " + ((a > b) && (b > 0)));
    System.out.println("(a < b) || (b > 0): " + ((a < b) || (b > 0)));
}
}
