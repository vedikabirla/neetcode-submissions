class KthLargest {
    private int largestNum;
    private PriorityQueue<Integer> numbers;

    public KthLargest(int k, int[] nums) {
        largestNum = k;
        numbers = new PriorityQueue<>();
        for(int num : nums) {
            add(num);
        }
    }
    
    public int add(int val) {
        numbers.offer(val);
        if(numbers.size() > largestNum) {
            numbers.poll();
        } 
        return numbers.peek();
    }
}
