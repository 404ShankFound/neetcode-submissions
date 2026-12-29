class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // STEP 1: Create a HashMap to store frequencies
        // Key   -> Actual element
        // Value -> Frequency of that element
        Map<Integer,Integer> map = new HashMap<>();

        for(int num : nums){

            // If element already exists, increment its frequency
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            }

            // Otherwise, initialize its frequency to 1
            else{
                map.put(num, 1);
            }

            // Alternative:
            // map.put(num, map.getOrDefault(num, 0) + 1);
        }


        // STEP 2: Create a Min Heap of Map.Entry objects
        //
        // Map.Entry<Integer,Integer> represents a key-value pair.
        //
        // e.getKey()   -> Actual element
        // e.getValue() -> Frequency of that element
        //
        // Unlike the keySet() approach, we store references
        // to entire key-value pairs inside the PriorityQueue.
        //
        // WHY MIN HEAP?
        // We want to retain the K most frequent elements.
        // Whenever heap size exceeds K, we remove the entry
        // having the LOWEST frequency.
        //
        // Comparator:
        // a.getValue() - b.getValue()
        // Negative -> a has higher priority (lower frequency)
        // Positive -> b has higher priority (lower frequency)
        // Zero     -> Both have equal priority

        PriorityQueue<Map.Entry<Integer,Integer>> minheap =
            new PriorityQueue<>(
                (a,b) -> a.getValue() - b.getValue()
            );


        // STEP 3: Maintain a Min Heap of at most K entries

        // Tracks the number of entries retained in the heap
        int count = 0;

        // map.entrySet() returns a set of all key-value pairs
        // Each entry contains an element and its frequency
        for(Map.Entry<Integer,Integer> e : map.entrySet()){

            // Account for the incoming entry
            count++;

            // If inserting the new entry exceeds the limit K
            if(count > k){

                /*
                 * WRONG APPROACH:
                 *
                 * minheap.poll();
                 * count--;
                 * minheap.add(e);
                 *
                 * The incoming entry itself might have the
                 * lowest frequency. Therefore, it must also
                 * participate in the comparison.
                 */

                // First insert the entire key-value pair
                minheap.add(e);

                // Remove the entry having the lowest frequency
                minheap.poll();

                // Decrement count since one entry was removed
                count--;
            }

            // If heap has space, simply insert the entry
            else{
                minheap.add(e);
            }
        }


        // STEP 4: Extract the K most frequent elements
        // The heap now contains exactly K key-value pairs

        int[] res = new int[k];

        for(int i = 0; i < k; i++){

            // minheap.poll() returns a Map.Entry object
            // getKey() extracts the actual element
            // getValue() would extract its frequency
            //
            // We need the actual element in our result,
            // therefore we use getKey().

            res[i] = minheap.poll().getKey();
        }

        return res;
    }
}