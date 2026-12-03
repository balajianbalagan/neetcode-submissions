class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        /*
        hash map 
        key: list<values>

        how to get key
        since we have only lowercase english letters
        let's assign int[26] and this array we can use as key
        but in java the hash for int array will check reference so we wont be able to compare it. we can either override the hash function or we can convert it into a string ind1_ind2_ind3.....

        */
        Map<String,List<String>> mp = new HashMap<>();
        for(String s:strs){
            int[] arr = new int[26];
            for(char ch:s.toCharArray()){
                arr[ch-'a']++;    
            }
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<26;i++){
                sb.append(arr[i]);
                sb.append('#');
            }
            mp.computeIfAbsent(sb.toString(),k->new ArrayList()).add(s);
        }
        return new ArrayList<>(mp.values());
    }
}
