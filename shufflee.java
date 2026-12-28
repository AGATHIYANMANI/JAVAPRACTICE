import java.util.*;
public class shufflee{
    public int[] shuffle(int[] nums, int n) {
        int[] nn = new int[nums.length];

        for (int i = 0; i < n; i++) {
            nn[2 * i] = nums[i];
            nn[2 * i + 1] = nums[i + n];
        }

        return nn;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[2*n];
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        shufflee sh=new shufflee();
        System.out.println(Arrays.toString(sh.shuffle(nums, n)));
    }
}
