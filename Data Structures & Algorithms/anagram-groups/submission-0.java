class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm = new HashMap<>();

        for(String word: strs){
            char arr[] = word.toCharArray();
            Arrays.sort(arr);
            String sortedWord = new String(arr);
            if(!hm.containsKey(sortedWord)){
                hm.put(sortedWord,new ArrayList<>());
            }

            hm.get(sortedWord).add(word);
            
        }
        return new ArrayList<>(hm.values());
    }

}