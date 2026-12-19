import java.util.*;
class sumbasek {
    public int sumBase(int n, int k) {
        int res=0;
        while(n>0){
            int rem=n%k;
            n/=k;
            res+=rem;
        }
        
        return res;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        sumbasek sk=new sumbasek();
        System.out.println(sk.sumBase(n,k));
    }
}