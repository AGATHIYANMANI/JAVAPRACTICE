import java.util.*;
public class arrayprem{
    public int[] buildArray(int[] nums) {
       int[] result=new int[nums.length];
       for(int i=0;i<nums.length;i++){
        result[i]=nums[nums[i]];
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
    arrayprem ap=new arrayprem();

    System.out.println("The result is: "+Arrays.toString(ap.buildArray(nums)));
}
}


