import java.io.*;
class goodpair1 {
    public int numIdenticalPairs(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=1;j<nums.length;j++){
                if(nums[i]==nums[j] && i<j){
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) throws IOException{
       BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[] nums=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=Integer.parseInt(br.readLine());
            goodpair gp=new goodpair();
            System.out.println(gp.numIdenticalPairs(nums));

    }}
}