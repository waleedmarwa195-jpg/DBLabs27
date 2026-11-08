package Array;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Arrayss arr = new Arrayss();
        int []num=new int[5];
        System.out.println("Enter 5 numbers :");

        for (int i =0 ; i< num.length ; i++){
            System.out.println(i+1);
            num[i] = Scanner.nextInt();
        }
    }
}
