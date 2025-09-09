/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author Administrator
 */
public class BAI6 {
   public static void main(String[] args) {
       
        Scanner scanner;
       scanner = new Scanner(System.in);

       
        System.out.print("Nhap he so a: ");
        double a = scanner.nextDouble();
        System.out.print("Nhap he so b: ");
        double b = scanner.nextDouble();
        System.out.print("Nhap he so c: ");
        double c = scanner.nextDouble();

        
        double delta = b * b - 4 * a * c;

       
        if (a == 0) {
            System.out.println("Khong phai phuong trinh bat 2.");
        } else if (delta > 0) {
          
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("Phuong trinh co 2 nghiem phan biet: x1 = " + x1 + " va x2 = " + x2);
        } else if (delta == 0) {
           double x = -b / (2 * a);
            System.out.println("Phuong trinh co nghiem kep: x = " + x);
        } else {
           
            System.out.println("Phuong trinh vo nghiem (delta < 0).");
        }

        scanner.close();
    }
}
