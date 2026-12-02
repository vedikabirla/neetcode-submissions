class Solution {
    public int hammingWeight(int n) {
        String binary = Integer.toBinaryString(n);
        int count = 0;
        for(char character : binary.toCharArray()) {
            if(character == '1') {
                count++;
            }
        }
        return count;
    }
}
