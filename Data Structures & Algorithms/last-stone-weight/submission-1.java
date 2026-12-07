class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heaviestStones = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone : stones) {
            heaviestStones.offer(stone);
        }
        while(heaviestStones.size()>1){
            int heaviest = heaviestStones.poll();
            int secondHeaviest = heaviestStones.poll();
            int difference = heaviest - secondHeaviest;
            if(difference != 0){
                heaviestStones.offer(difference);
            }
        }
        if(heaviestStones.size()==1) {
            return heaviestStones.poll();
        }
        return 0;
        
        
    }
}
