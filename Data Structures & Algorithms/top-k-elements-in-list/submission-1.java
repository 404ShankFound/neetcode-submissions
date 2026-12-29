class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // STEP 1: Create a HashMap to store frequency of each element
        // Key   -> Actual element
        // Value -> Frequency of that element
        Map<Integer,Integer> map = new HashMap<>();

        // Traverse the input array and count frequencies
        for(int num : nums){

            // If element already exists, increment its frequency
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            }

            // If element appears for the first time,
            // initialize its frequency to 1
            else{
                map.put(num, 1);
            }

            // Alternative one-line implementation:
            // map.put(num, map.getOrDefault(num, 0) + 1);
        }


        // STEP 2: Create a Min Heap based on frequency
        //
        // WHY MIN HEAP?
        // We want to retain the K most frequent elements.
        // Whenever heap size exceeds K, we remove the element
        // having the LOWEST frequency.
        //
        // The heap stores actual elements (keys of HashMap),
        // but compares them based on their frequencies (values).
        //
        // Comparator:
        // map.get(a) - map.get(b)
        // Negative -> a has higher priority (lower frequency)
        // Positive -> b has higher priority (lower frequency)
        // Zero     -> Both have equal priority

        PriorityQueue<Integer> minheap =
            new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));


        // STEP 3: Maintain a Min Heap of at most K elements

        // Tracks the number of elements retained in the heap
        int count = 0;

        // map.keySet() returns all distinct elements of the array
        // This ensures each distinct element is inserted only once
        for(int num : map.keySet()){

            // Account for the incoming element
            count++;

            // If inserting the new element exceeds the limit K
            if(count > k){

                /*
                 * WRONG APPROACH:
                 *
                 * minheap.poll();
                 * count--;
                 * minheap.add(num);
                 *
                 * Removing before inserting is incorrect because
                 * the incoming element itself might have the
                 * lowest frequency.
                 *
                 * Example:
                 * K = 2
                 * Existing frequencies = [5, 8]
                 * Incoming frequency   = 2
                 *
                 * Remove first -> [8]
                 * Insert 2     -> [2, 8]  WRONG
                 *
                 * Insert first -> [2, 5, 8]
                 * Remove 2     -> [5, 8]  CORRECT
                 */

                // First insert the incoming element so that
                // it also participates in the comparison
                minheap.add(num);

                // Remove the element having the minimum frequency
                minheap.poll();

                // Decrement count since one element was removed
                count--;
            }

            // If heap has space, simply insert the element
            else{
                minheap.add(num);
            }
        }


        // STEP 4: Extract the K most frequent elements
        // At this point, the heap contains exactly K elements

        int[] res = new int[k];

        for(int i = 0; i < k; i++){

            // poll() removes and returns the root of the Min Heap
            // Elements are extracted in increasing order of frequency
            // among the K most frequent elements.
            //
            // LeetCode accepts the answer in any order.
            res[i] = minheap.poll();
        }

        return res;
    }
}