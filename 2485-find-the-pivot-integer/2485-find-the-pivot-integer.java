class Solution {
    public int pivotInteger(int n) {
        int tot=0,ls=0,rs=0;
        for(int i=0;i<=n;i++){
            tot +=i;
        }
        for(int i=0;i<=n;i++){
            rs=tot-ls-i;
            if(ls==rs){
                return i;
            }
            ls +=i;
        }
        return -1;
    }
}