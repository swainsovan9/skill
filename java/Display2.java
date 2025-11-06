import java.util.Scanner;
class dispaly2{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("enter a number");
int num=sc.nextInt();
int g=0;
for(int i=2;i<num-1;i++)
{
if(num%i==0)
{ 
g=1;
break;
}
}
if(g==0){
System.out.println("number is prime");
}else{
System.out.println("number is  not prime");
}
}
}