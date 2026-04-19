package day5;

import java.util.Scanner;

public class NumberSeries2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = in.nextInt();
        int start=1;
        int mul=2;
        for(int i=1;i<n;i++){
            start=start*mul;
            mul+=1;
        }
        System.out.println(start);
    }
}
