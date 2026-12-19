class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        boolean[] ans=new boolean[candies.length];
       int max= Arrays.stream(candies).max().getAsInt();
        for(int i=0;i<candies.length;i++){
            if(candies[i]+extraCandies >= max){
                ans[i]=true;
            }
            else{
            ans[i]=false;  }      
               }
    List<Boolean> arr=new ArrayList<>();
    for(boolean val: ans){
        arr.add(val);
    }
    return arr;
}
}