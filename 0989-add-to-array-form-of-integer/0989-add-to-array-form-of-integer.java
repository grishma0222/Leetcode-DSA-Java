import java.math.BigInteger;
class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        int n=num.length;
       BigInteger sum;
        String s="";
        for (int i=0;i<n;i++){
            s +=num[i];
        }
        sum = new BigInteger(s);
BigInteger tot = sum.add(BigInteger.valueOf(k));
BigInteger temp = tot;
        ArrayList<Integer> arr=new ArrayList<>();
        while(temp.compareTo(BigInteger.ZERO) > 0) {
    int rem = temp.mod(BigInteger.TEN).intValue();
    arr.add(rem);
    temp = temp.divide(BigInteger.TEN);
}

        Collections.reverse(arr);
        return arr;
    }
}