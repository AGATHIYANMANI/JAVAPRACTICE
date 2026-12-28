import java.io.*;
import java.util.*;
public class shufflee1{
    public int[] shuffle(int[] nums, int n) {
        int[] nn = new int[nums.length];

        for (int i = 0; i < n; i++) {
            nn[2 * i] = nums[i];
            nn[2 * i + 1] = nums[i + n];
        }

        return nn;
    }
    public static void main(String[] args) throws IOException{
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[] nums=new int[2*n];
        for(int i=0;i<nums.length;i++){
            nums[i]=Integer.parseInt(br.readLine());
        }
        shufflee1 sh=new shufflee1();
        bw.write(Arrays.toString(sh.shuffle(nums, n)));
        bw.flush();
    }
}

