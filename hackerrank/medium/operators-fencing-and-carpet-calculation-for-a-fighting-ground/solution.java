import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int b = sc.nextInt();
        int rl = 2*(l+b);
        int cb = l*b;
        System.out.println("The required length is " + rl+" m");
        System.out.println("The required area of carpet is " + cb+" sqm");
    }
}
