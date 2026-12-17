class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans=new int[nums.length];
        int n=nums.length;
        int p=1;
        int s=1;
            for(int j=0;j<n;j++){
                ans[j]=p;
                p *=nums[j];
            }
            for(int j=n-1;j>=0;j--){
                ans[j] *=s;
                s *=nums[j];
            }
            
            
    
        return ans;
    }
}