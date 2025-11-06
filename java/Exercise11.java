class Exercise11{
 public static void main(String[] args){
double m=24 ;
double k=(m/1.6);
double min=40;
double sec=35;
double hr=(1+((min+sec/60.0)/60));
double speed=(k/hr);

System.out.println("avgspeed"+speed);

}

}