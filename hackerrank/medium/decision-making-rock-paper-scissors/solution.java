import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String M = sc.nextLine();
        if(M.equals("rock")){
            System.out.println("Paper");
        }
        else if(M.equals("paper")){
            System.out.println("Scissors");
        }
        else{
            System.out.println("Rock");
        }
        sc.close();
    }
}
