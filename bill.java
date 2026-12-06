import java.util.Scanner;
public class bill {
    public static void main(String[] args){
   Scanner sc=new Scanner(System.in);
   int bill=0;
   System.out.println("Enter total current units:");
   int units=sc.nextInt();
    if(units>0 && units<=100){
        bill=units*2;}
      else if(units>=101 && units<=200){
         bill=(100*2)+(units-100)*3;
      }
         else if(units>=201 && units<=300){
           bill=(100*2)+(100*3)+(units-200)*5;
         }
           else if(units>300){
              bill=(100*2)+(100*3)+(100*5)+(units-300)*7;
          }
   

System.out.println("TOTAL COST :"+bill);
}

}