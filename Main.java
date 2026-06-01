import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        // System.out.println("Hello Namaskara!");
        // System.out.println("JAVA!");
        // int a=12;
        // System.out.println(a);
        // boolean c=true;
        // System.out.println(c);
        Scanner scanner=new Scanner(System.in);  
        // System.out.println("enter your name");
        // String name= scanner.nextLine();
        // System.out.println("hello"+name);       
        
        System.out.println("enter your first name");
        String fname=scanner.nextLine();
        System.out.println("firstname:"+fname);

        System.err.println("enter your last name");
        String lname=scanner.nextLine();
        System.out.println("lastname:"+lname);

        System.out.println("enter your age");
        int age=scanner.nextInt();
        System.out.println("age:"+age);

        if (age >18){
            System.out.println("You are eligible for voting");
        }
        else{
            System.out.println("not eligible for voting!");

        }
        System.out.println("enter a number:");
        int num=scanner.nextInt();
        for(int i=1; i<=10; i++){
            System.out.println(num+" x "+i+" = "+(num*i));
        }
          
    }
}