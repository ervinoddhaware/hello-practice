import java.util.Scanner;

public class Hello{
    public static void main(String[] a){
        
        Scanner sc = new Scanner(System.in);
        String name;
        int age;

        System.out.println("***welcome to the full stack developer role ****");
        
        System.out.println("\n");        
        System.out.println("enter your name: ");
        name = sc.nextLine();
        System.out.println("enter your age: ");
        age = sc.nextInt();
        System.out.println("\n");        
        /* output */
        System.out.println("Hi "+name+" your age is "+age+" and you are eligible for the interview.");

        sc.close();

    }
}