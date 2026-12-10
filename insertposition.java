import java.util.*;
class insertposition {
    public int searchInsert(int[] nums, int target) {
        int result=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
              result=i;  
            }
            else if(i<nums.length-1 && nums[i]<target && nums[i+1]>target){
                result=i+1;
                
            }
        }
        if(target>nums[nums.length-1]){
            result=nums.length;
        }
        return result;
      
    }
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter length of an data:");
    int n=sc.nextInt();
    int[] nums=new int[n];
    for(int i=0;i<n;i++){
        System.out.println("Enter element "+i+ " data:");
        nums[i]=sc.nextInt();
    }
    System.out.println("Enter target element:");
    int target=sc.nextInt();
    insertposition ip=new insertposition();
    System.out.println("Element at position:"+ip.searchInsert(nums,target));
    }
   
}
        
        
    
