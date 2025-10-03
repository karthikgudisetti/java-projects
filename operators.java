//arthmetic operators(+,-,*,/)
import java.util.*;
public class operators{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the first number: ");
        int a= sc.nextInt();
        System.out.println("enter second number: ");
        int b= sc.nextInt();
        System.out.println("the addition of two numbers: "+(a+b)+"\n"
        +"the substraction of two numbers: "+(a-b)+"\n"+
        "the multplication of two numbers: "+(a*b)+"\n"+
        "the division of twon numbers: "+(a/b));
        sc.close();
    }
}
