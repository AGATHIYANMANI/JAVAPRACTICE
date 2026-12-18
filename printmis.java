import java.util.*;
public class printmis {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        if(nums[0]!=0){
            return 0;
        }
        for(int i=0;i<nums.length-1;i++){
            if(nums[i+1]==nums[i]+1){ 
                continue; 
            }
            else{
                return (nums[i]+1);
            }
        }
        return nums.length;
    }

public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] nums=new int[n];
    for(int i=0;i<n;i++){
        nums[i]=sc.nextInt();
    }
    printmis pm=new printmis();
    System.out.println("Missing number is:"+pm.missingNumber(nums));
}
}

