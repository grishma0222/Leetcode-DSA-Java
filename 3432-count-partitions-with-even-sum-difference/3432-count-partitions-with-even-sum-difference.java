class Solution {
    public int countPartitions(int[] nums) {
        int n=nums.length;
        int ls=0,rs=0,c=0;
        for(int i=0;i<n-1;i++){
            ls=0;rs=0;
      for(int j=0;j<=i;j++){
        ls +=nums[j];
      }
      for(int j=i+1;j<n;j++){
        rs +=nums[j];
      }
      if(Math.abs(ls-rs)%2==0){
        c++;
      }
        }
        return c;
    }
}