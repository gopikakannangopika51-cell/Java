import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int Reverse=0;
        while(n>0){
            int digit=n%0;
            Reverse=Reverse*10+digit;
            n=n/10;

        }
        System.out.println("reverse");
    }
    
}
