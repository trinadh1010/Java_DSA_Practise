import java.util.Scanner;

public class SolutionLast {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your string");
        String s = scan.nextLine();
        int i=s.length()-1;
        int count=0;
        while(i>=0 && s.charAt(i)==' '){
            i--;
        }
        while(i>=0 && s.charAt(i)!=' '){
            count++;
            i--;
        }
        System.out.println(count);
    }
}
