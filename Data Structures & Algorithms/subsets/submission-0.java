class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        if(nums.length == 0) {
            List<List<Integer>> result = new ArrayList<>();
            result.add(new ArrayList<>());
            return result;
        }

        List<List<Integer>> subsets = subsets(Arrays.copyOfRange(nums,1,nums.length));

        List<List<Integer>> finalResult = new ArrayList<>(subsets);
        for(List<Integer> res : subsets) {
            List<Integer> copy = new ArrayList<>(res);
            copy.add(nums[0]);
            finalResult.add(copy);
        }
        return finalResult;

        
    }
}
