import java.util.Scanner;

public class problem1 {
    static void main() {
        int num;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        num =sc.nextInt();
        sc.close();
        int count=0;
        int copy=num;
        while(copy!=0)
        {
            copy=copy/10;
            count++;

        }
        System.out.println(count);


    }
}
