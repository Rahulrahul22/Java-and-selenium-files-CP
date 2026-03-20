import java.util.Scanner;

public class ArrayDemo {
 public static void main(String[] args) {
	Scanner s =new Scanner(System.in);
	System.out.println("Enter size of an Array");
	int size =s.nextInt();
	int a[] =new int [size];
	
System.out.println("enter "+size+" Array Element");
for (int i=0;i<a.length;i++)
{
	a[i] =s.nextInt();
	
}
System.out.println("Array elements are as follows: ");
for (int i:a)
{
	System.out.println(i);
	}
 }
 
}

