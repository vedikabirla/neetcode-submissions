class Solution {
    public int[] countBits(int n) {
        int[] numBits = new int[n+1];
        numBits[0] = 0;
        if(n == 0) {
            return numBits;
        }
        numBits[1] = 1;
        if(n == 1) {
            return numBits;
        }
        for(int i = 2; i <= n;i++) {
            int count = i/2;
            int remainder = i%2;
            if(remainder == 0) {
                numBits[i] = numBits[count];
            } else {
                numBits[i] = numBits[count] + 1;
            }
        } 
        return numBits;

        
    }
}
