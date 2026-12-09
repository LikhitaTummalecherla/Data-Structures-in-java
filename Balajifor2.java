import java.util.Scanner;
class Balajifor2
{
public static void main(String args[])
{
Scanner abi=new Scanner(System.in);
System.out.println("Enter the age:");
int age=abi.nextInt();
int i;
for(i=50;i>age;i--)
{
if(i%7==0)
{
System.out.println("My age ="+i);
}
}
}
}