/*
Check whether given number is perfect square or not.
Input Format
Accept a integer as input

Output Format
Perfect square/Not
Sample Input 0
10000

Sample Output 0
Perfect Square

Sample Input 1
145

Sample Output 1
Not
*/
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a==0){
           System.out.println("");
        }
        else{
            int result=(int)Math.sqrt(a);
            int answer=result*result;
            if(answer==a){
            System.out.println("Perfect Square");
        }
       else{
           System.out.println("Not");
       }
        }
        
    }
}
