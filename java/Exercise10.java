class Exercise10{
 public static void main(String[] args){
double cp=312032486;
double ts=(365*24*60*60);
double be=(ts/7);
double de=(ts/13);
double im=(ts/45);
double net=(be-de+im);
System.out.println("us population for the next five year ");
for(int i=1;i<=5;i++){
cp+=net;
System.out.println("year"+i+":"+cp);

}

}
}