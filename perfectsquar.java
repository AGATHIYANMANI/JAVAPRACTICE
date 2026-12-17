import java.util.*;
public class perfectsquar{
  
    public boolean isPerfectSquare(int num) {
        long result=0;
        int i=0;
    
        while(result<num){
           result=(long)i*i;
           i++;
           if(result==num){
              return true;
           }
        }
        
       
          return false;  
        }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
                int num=sc.nextInt();
                perfectsquar ps=new perfectsquar();
                System.out.println(ps.isPerfectSquare(num));
            
        }
    
}
