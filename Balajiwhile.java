import java.util.Scanner;
class Balajiwhile
{
public static void main(String args[])
{
Scanner abi=new Scanner(System.in);
System.out.println("Enter the age:");
int age=abi.nextInt();
int i=50;
while(i>age)
{
if(i%9==0)
{
System.out.println("My age ="+(i + 2));
}
i--;
}
}
}