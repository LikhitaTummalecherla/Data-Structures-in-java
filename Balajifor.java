import java.util.Scanner;
class Balajifor
{
public static void main(String args[])
{
Scanner abi=new Scanner(System.in);
System.out.println("Enter the age:");
int age=abi.nextInt();
int i;
for(i=50;i>age;i--)
{
System.out.println("My age ="+i);
}
}
}