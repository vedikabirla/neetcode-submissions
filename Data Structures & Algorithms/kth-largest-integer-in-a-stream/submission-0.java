class KthLargest {
    private int largestNum;
    private ArrayList<Integer> numbers;

    public KthLargest(int k, int[] nums) {
        largestNum = k;
        numbers = new ArrayList<>();
        for(int num : nums) {
            numbers.add(num);
        }
        
    }
    
    public int add(int val) {
        numbers.add(val);
        Collections.sort(numbers);
        return numbers.get(numbers.size() - largestNum);
    }
}
