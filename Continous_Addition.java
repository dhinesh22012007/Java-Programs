import java.util.Scanner;

public class continous_sum {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Digit's: ");
        int d=sc.nextInt();
        
        while (d>=10) { 

            int sum=0;
            while (d!=0) {
                int ld=d%10;
                sum+=ld;
                d/=10;
            }
            d=sum;
        }
        System.out.println(d);
        
        sc.close();
    }
}

/*adding the number untill it become single digit .
  only user input. the user can give 2 or 3 or 4 or 5 or more digit's of number's*/
