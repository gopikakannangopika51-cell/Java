import java.util.Scanner;

public class ArrayEx {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int[] arr=new int[5];
        int[] arr1={1,2,3,4,5};
        for(int i=0;i<arr1.length;i++){
        arr[i]=in.nextInt();
        }
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+" ");

        }
            

         

    }
    
}
