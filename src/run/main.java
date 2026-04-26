/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package run;

import controller.controller;
import java.util.Scanner;
import model.model;
import view.view;

/**
 *
 * @author adm12.54432
 */
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        model m = new model();
    view v = new view();
    controller c = new controller(m, v);
    int n = c.inputValue();
    c.showArray(n);
    }
    
}
