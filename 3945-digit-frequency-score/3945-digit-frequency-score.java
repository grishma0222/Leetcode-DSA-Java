class Solution {
    public int digitFrequencyScore(int n) {
        int[] freq=new int[10];
        int temp=n;
        int sum=0;
        while(n>0){
            int rem=n%10;
            freq[rem]++;
            sum +=rem*freq[rem];
            freq[rem]--;
            n=n/10;
        }
      
        return sum;
    }
}