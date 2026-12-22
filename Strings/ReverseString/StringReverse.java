package ReverseString;

import java.util.Scanner;

public class StringReverse {
    public void reverse(char c[]){
        int left=0;
        int right=c.length-1;
        while(left<right){
            char t= c[left];
            c[left]=c[right];
            c[right]=t;
            left++;
            right--;
        }
    }
    public static void main(String args[]){
        StringReverse s = new StringReverse();
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter how many characters you want");
        int n = scan.nextInt();
        char a[] = new char[n];
        for(int i=0;i<n;i++){
            a[i] = scan.next().charAt(0);
        }
        s.reverse(a);
        for(int i=0;i<n;i++){
            System.out.print(a[i]);
        }
    }
}
