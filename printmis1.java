import java.io.*;
import java.util.*;
public class printmis1 {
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

public static void main(String[] args) throws IOException{
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
    int n=Integer.parseInt(br.readLine());
    int[] nums=new int[n];
    for(int i=0;i<n;i++){
        nums[i]=Integer.parseInt(br.readLine());
    }
    printmis pm=new printmis();
    bw.write("Missing number is:"+String.valueOf(pm.missingNumber(nums)));
    bw.flush();
}
}

