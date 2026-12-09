class Carrot
{
public static void main(String args[])
{
int a=100;

int result=++a - ++a - --a + a++ - ++a;


System.out.println(result);
System.out.println(a);
}
}