import java.util.Scanner;
import java.lang.Math;
class RootsScanner
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
Double a,b,c,D,X,Y,R1,R2, Z;
System.out.println("Enter the value of a ");
a= sc.nextDouble();
System.out.println("Enter the value of b ");
b= sc.nextDouble();
System.out.println("Enter the value of c ");
c= sc.nextDouble();
X = -b/2*a;
D = Math.pow(b,2)-4*a*c;
Y = Math.sqrt(-D)/2*a;
R1 =(-b + Math.sqrt(D))/2*a;
R2 = (-b - Math.sqrt(D))/2*a;
Z=-b/2*a;
System.out.println("Value of Discriminant is " +D);
if (D>0)
System.out.println("The Roots of the given Equation is " +R1+ " and " +R2);
else if(D==0)
System.out.println("The Roots of the given Equation are equal i.e " +Z);
else
System.out.println("The Roots of the given Equation is " +X+ " and " +Y);
}
}
