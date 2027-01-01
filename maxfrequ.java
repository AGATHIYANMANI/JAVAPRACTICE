import java.util.*;
class maxfrequ {
    public int majorityElement(int[] nums) {
        int max=0;
        int result=0;
        int count=0;
      for(int i=0;i<nums.length;i++){
        
      
    if(count == 0) {
        result = nums[i];
    }
    if(result == nums[i]) {
        count++;
    } else {
        count--;
    }
      }  
       return result;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        maxfrequ mf=new maxfrequ();
        System.out.println(mf.majorityElement(nums));
    }
}

