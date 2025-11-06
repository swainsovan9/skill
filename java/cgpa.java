import java.util.Scanner;
class cgpa{
public static void main(String[]args){
float grade1 ,grade2,grade3,grade4,grade5,grade6,scgp;
Scanner mark = new Scanner(System.in);
System.out.println("enter  mark of math");
int x= mark.nextInt();System.out.println("enter  mark of subskill ");
int y= mark.nextInt();
System.out.println("enter mark of acc1 ");
int z= mark.nextInt();
System.out.println("enter mark of opps");
int v= mark.nextInt();
System.out.println("enter mark of ob ");
int r= mark.nextInt();
System.out.println("enter mark of ds ");
int p= mark.nextInt();System.out.println("enter mark of science ");
grade1=x/10;
grade2=y/10;
grade3=z/10;
grade4=v/10;
grade5=r/10;
grade6=p/10;
scgp=((grade1+grade2+grade3+grade4+grade5+grade6)/6);
System.out.println(" cgp of your " + scgp+"%");
}
}













