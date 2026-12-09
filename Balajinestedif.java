import java.util.Scanner;
class Balajinestedif
{
public static void main(String args[])
{
Scanner abi=new Scanner(System.in);
System.out.println("Enter the age:");
int age=abi.nextInt();
if(age>50)
{
if(age>=51 && age<=100)
{
System.out.println("Yes my age is between 51 to 100");
}
else
{
System.out.println("my age is greater than 100");
}
}
else if(age==50)
{
System.out.println("Jokes apart");
}
else
{
System.out.println("my age is less than 50");
}


}

}