/*
-Here in this program first we  will take size of the strings
-If the size of the string a and string b are not equal then  return -1
-Here the first string, source string and second string is the second string
-If any character in the second string is larger than character in the first string at respective index then retrun -1 bz
conversion to target string is not possible
-Now , if the character in the second string at respective index is less than or equal to character at that index in the
first string then we have to convert to target character
-But while converting we have to count the number of operations
-So, number of operations is equal to number of distinct target characters in second string where the character at source
and target string does not match


You are given an integer N and two strings A (initial) and B (target), and in one operation you can pick any subset of
positions in A and replace all those characters with the smallest character among them, so your task is to find the
minimum number of operations to convert A into B or print -1 if impossible; the key idea is that you can only convert
characters to the same or smaller (never increase), so if any A[i] < B[i] then answer is -1, otherwise you don’t count
mismatches individually but instead count how many distinct characters in B are needed at positions where A and B differ
,because all characters that need to become the same letter can be handled in a single operation; for example, A=abab,
B=abaa → 1 (all b→a in one step), A=abcab, B=aaabb → 2 (targets {a,b}), A=ab, B=ba → -1 (a→b not allowed), A=dcba,
B=aaaa → 1, and A=aaa, B=aaa → 0.
*/
package tcs1;
import java.util.*;
public class Question1 {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        String a=in.next();
        String b=in.next();
        char[] aa=new char[n];
        char[] bb=new char[n];
        if(a.length() != n || b.length() != n){
            System.out.print(-1);
            return;
        }
        for(int i=0;i<n;i++){
            aa[i]=a.charAt(i);
            bb[i]=b.charAt(i);
        }
        Set<Character> set=new HashSet<>();
        for(int i=0;i<n;i++){
            if(bb[i]>aa[i]){
                System.out.print(-1);
                return;
            }
            if(aa[i]!=bb[i]){
               set.add(bb[i]);
            }

            }
        System.out.print("Number of operations required are : "+set.size());
        }
}

