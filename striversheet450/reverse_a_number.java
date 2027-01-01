import java.util.Scanner;

public class reverse_a_number {
    static void main() {
        int number;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number:");
        number= sc.nextInt();
        int n=number;
        int mod;
        int reminder=0;
        while(n!=0)
        {mod=n%10;
            reminder=reminder*10+mod;
            n=n/10;

        }
        System.out.println(reminder);

        }


}
