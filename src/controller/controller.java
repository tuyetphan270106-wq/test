/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.Scanner;
import model.model;
import view.view;

/**
 *
 * @author adm
 */
public class controller {

    private model m;
    private view v;

    public controller(model m, view v) {
        this.m = m;
        this.v = v;
    }

    public int inputValue() {
        Scanner sc = new Scanner(System.in);
        int n;
        while (true) {
            System.out.print("Enter the number of sequences: ");

            String input = sc.nextLine();
            try {
                int value = Integer.parseInt(input);

                if (value <= 0) {
                    v.showMessager("Enter an integer > 0");
                    continue;                  
                }
                n = value;
                return n; // ✅ THOAT VONG LAP
            } catch (Exception e) {
                v.showMessager("Invalid input! Please enter a number and not too big.");
            }
        }
    }
 
    public void showArray(int n) {
        System.out.println("The " + n + " sequences of Fibonacci:");
        for (int i = 0; i < n; i++) {
            long value = m.Fibonacci(i);  
            if (value > Integer.MAX_VALUE) {
                System.out.println();
                System.out.println("Exceed the range of integer!");
                return;
            }
            v.showValue(value);
        }
        System.out.println();
    }
}
