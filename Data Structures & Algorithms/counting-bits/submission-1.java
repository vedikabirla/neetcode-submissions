class Solution {
    public int[] countBits(int n) {
        int[] numBits = new int[n+1];
   
        for(int i = 0; i <= n;i++) {
            int count = i/2;
            numBits[i] = numBits[count];

            if(i%2 != 0) {
                numBits[i] = numBits[i] + 1;
            } 
        } 
        return numBits;

        
    }
}
