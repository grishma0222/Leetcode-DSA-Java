/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* getConcatenation(int* nums, int numsSize, int* returnSize) {
    int i;
    *returnSize=numsSize*2;
        int* ans=(int*)malloc(numsSize*2*sizeof(int));

    for(i=0;i<numsSize;i++)
    {
        ans[i]=nums[i];
    }
    for(i=0;i<numsSize;i++)
    {
   ans[numsSize+i]=nums[i];
    }
    return ans;

}