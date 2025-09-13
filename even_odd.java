import java.util.Scanner;

public class even_odd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        for(int num:arr){       //for each loop is used to retrieve only values and to do some operations on array. 
            if(num%2 == 0){
                System.out.println(num + " is even");
            }
            else{
                System.out .println(num+ " is odd");
            }
        }
        sc.close();
    }
}
