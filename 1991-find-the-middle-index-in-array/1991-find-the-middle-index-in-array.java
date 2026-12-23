class Solution {
    public int findMiddleIndex(int[] nums) {
        int tot=0,ls=0,rs=0;
        for(int i=0;i<nums.length;i++){
            tot +=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            rs=tot-nums[i]-ls;
            if(ls==rs){
                return i;
            }
            ls +=nums[i];
        }
        return -1;
    }
}