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


        // STEP 2: Create an array of ArrayLists (Buckets)
        //
        // Index of bucket -> Frequency
        // Elements inside bucket -> Numbers having that frequency
        //
        // WHY nums.length + 1?
        // Maximum possible frequency of any element is n.
        // Since indexing starts from 0, we need n+1 buckets
        // to access bucket[n].
        //
        // WHY ArrayList?
        // Multiple distinct elements can have the same frequency.

        List<Integer>[] bucket = new ArrayList[nums.length + 1];


        // STEP 3: Populate buckets according to frequency
        //
        // map.entrySet() returns all key-value pairs
        // e.getKey()   -> Actual element
        // e.getValue() -> Frequency of that element

        for(Map.Entry<Integer,Integer> e : map.entrySet()){

            int num = e.getKey();
            int freq = e.getValue();

            // Initially, every index of the bucket array is null.
            // Create an ArrayList only when required.
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<>();
            }

            // Store the element at the index corresponding
            // to its frequency.
            bucket[freq].add(num);
        }


        // STEP 4: Extract the K most frequent elements

        int[] res = new int[k];

        // Tracks the next available index in the result array
        int j = 0;

        // Traverse buckets backwards because higher indices
        // represent higher frequencies.
        // Start from maximum possible frequency n.
        // Stop at 1 because frequency 0 is irrelevant.

        for(int i = nums.length; i >= 1; i--){

            // Skip buckets having no elements
            if(bucket[i] != null){

                // Traverse all elements having frequency i
                for(int num : bucket[i]){

                    // Store element and increment result index
                    res[j++] = num;

                    // Return immediately once K elements
                    // have been collected
                    if(j == k){
                        return res;
                    }
                }
            }
        }

        return res;
    }
}