class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            char[] st = str.toCharArray();
            Arrays.sort(st);
            String s = String.valueOf(st);
            if(map.containsKey(s)){
                map.get(s).add(str);
            }
            else{
                map.put(s,new ArrayList<String>());
                map.get(s).add(str);
            }
        }
        return new ArrayList<>(map.values());
    }
}
