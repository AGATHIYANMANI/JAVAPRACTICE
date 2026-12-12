import java.util.*;
class number1bit {
    public int hammingWeight(int n) {
        int[] carr=new int[32];
        int count=0;
        int i=0;
        while(n>0){
            int last=n%2;
            carr[i]=last;
            n/=2;
            i++;

        }
        for(int j=0;j<i;j++){
            if(carr[j]==1){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        number1bit nb=new number1bit();
        System.out.println(nb.hammingWeight(n));
    }
}