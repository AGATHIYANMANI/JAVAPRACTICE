import java.io.*;
public class maxcons1{
 
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int j=0;
        int[] mmax=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
            }else if(nums[i]==0 && j<nums.length){
                mmax[j]=count;
               count=0;
               j++;
            }

        }
        if(j<mmax.length){
        mmax[j]=count;
        }
        int max=0;
        for(int i=0;i<mmax.length;i++){
            if(max<=mmax[i]){
                max=mmax[i];
            }
        }
        return max;
        
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int n=Integer.parseInt(br.readLine());
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=Integer.parseInt(br.readLine());
        }
        maxcons mc=new maxcons();
        bw.write(String.valueOf(mc.findMaxConsecutiveOnes(nums)));
        bw.flush();
    }
}
