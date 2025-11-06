import java.util.Scanner;
class swapf2{
int swap(int x,int y){
int swap=x;
x=y;
y=swap;
System.out.println("after swap "+"x="+x+"y="+y);
return 0;
}
public static void main(String[] args){
Scanner is =new Scanner(System.in);
System.out.println("enter a num  ");
int x= is.nextInt();
System.out.println("enter a num  ");
int y= is.nextInt();
System.out.println("before swap "+"x="+x+"y="+y);
swapf2 od =new swapf2();
od.swap(x,y);
is.close();
}}


