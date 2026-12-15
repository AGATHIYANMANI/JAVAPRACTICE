import java.io.*;
import java.util.Arrays;
public class arrayprem1{
    public int[] buildArray(int[] nums) {
       int[] result=new int[nums.length];
       for(int i=0;i<nums.length;i++){
        result[i]=nums[nums[i]];
    }
    return result;
}
public static void main(String[] args) throws IOException{
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
    int n=Integer.parseInt(br.readLine());
    int[] nums=new int[n];
    for(int i=0;i<n;i++){
        nums[i]=Integer.parseInt(br.readLine());
    }
    arrayprem1 ap=new arrayprem1();

    bw.write("The result is: "+Arrays.toString(ap.buildArray(nums)));
    bw.flush();
}
}


