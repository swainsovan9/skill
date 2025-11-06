import java.util.Scanner;
class swap2{
public static void main(String[] args){
Scanner is= new Scanner(System.in);
System.out.println("enter a number");
int x =is.nextInt();
System.out.println("enter a number");
int y= is.nextInt();System.out.println("before  swap x="+x+ "y="+y);
int swap=x;
x=y;
y=swap;
System.out.println("after swap x="+x+ "y="+y);


}
}