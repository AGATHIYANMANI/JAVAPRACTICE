import java.io.*;
class insertposition1 {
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
    public static void main(String[] args) throws IOException{
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
    bw.write("Enter length of an data:");
    bw.flush();
    int n=Integer.parseInt(br.readLine());
    int[] nums=new int[n];
    for(int i=0;i<n;i++){
       bw.write("Enter element "+i+ " data:");
       bw.flush();
        nums[i]=Integer.parseInt(br.readLine());
    }
    bw.write("Enter target element:");
    bw.flush();
    int target=Integer.parseInt(br.readLine());
    insertposition ip=new insertposition();
    bw.write("Element at position:"+ip.searchInsert(nums,target));
    bw.flush();
    }
   
}
        
        
    
