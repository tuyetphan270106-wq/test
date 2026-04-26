/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author adm
 */
public class model {
    //ham de quy
    public long Fibonacci(int n) {       
        if(n==0) return 0;
        if(n==1) return 1;
        return Fibonacci(n-1) + Fibonacci(n-2);
    }
}
