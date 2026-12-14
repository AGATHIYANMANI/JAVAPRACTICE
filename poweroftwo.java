import java.util.*;
public class poweroftwo {
    public boolean isPowerOfTwo(int n) {
        if(n <= 0) {
            return false;
        }
        for(int i = 0; i < 31; i++) {
            int pow = (int)Math.pow(2, i);
            if(pow == n) {
                return true;
            }
            else if(pow > n) {
                return false;
            }
        }
        return false;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        poweroftwo pt=new poweroftwo();
       System.out.println("The number is power of 2 or not:"+pt.isPowerOfTwo(n));
    }
}

