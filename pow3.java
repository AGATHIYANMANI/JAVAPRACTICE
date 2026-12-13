import java.util.*;
public class pow3{
   
    public boolean isPowerOfThree(int n) {
        int cal=0;
        if(n<=0){
            return false;
        }else{
        while(n>1){
            if(n%3!=0){
                return false;
            }
            n/=3;
            cal++;
        }
            
        }
        return true;
        }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            pow3 p3=new pow3();
            System.out.println("The number is power of 3 :"+p3.isPowerOfThree(n));
        }
    }

