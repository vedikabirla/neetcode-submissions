class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer> visitedNums = new HashSet<>();
        for(int num : nums) {
            if(visitedNums.contains(num)) {
                visitedNums.remove(num);
            } else {
                visitedNums.add(num);
            }
        }
        return visitedNums.stream().findFirst().get();
        
    }
}
