class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            }
            else{
                map.put(num, 1);
            }
        }
        
        // Min Heap : as we need to remove smaller frequencies whenever we encounter more than k distinct elements
        PriorityQueue<Integer> minheap = new PriorityQueue<>((a,b)->map.get(a)-map.get(b));
        int count = 0;
        for(int num : map.keySet()){
            count++;
            if(count>k){
                /*WRONG APPROACH:
                minheap.poll();
                count--;
                minheap.add(num);
                */
                minheap.add(num);
                minheap.poll();
                count--;
            }
            else{
                minheap.add(num);
            }
        }
        int[] res = new int[k];
        for(int i=0; i<k; i++){
            res[i]=minheap.poll();
        }
        return res;
    }
}