public class Repeating {
    public static void main(String[] args) {
        int[] num={10,20,30,40,20,10,30}
        int n=nums.length;
        boolean flag=false;
        for(int i=n-1;i>0;1--){
            for(int j=0;j<1;j++){
                if(nums[i]==nums[j]){
                    System.out.println(nums[1]);
                    flag=true;
                    break;
                }
            }
            if(flag)
                break;
        }
    }
    
}
