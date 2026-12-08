class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        for(String word: strs){
            char[] c = word.toCharArray();
            Arrays.sort(c);
            map.computeIfAbsent(new String(c),k->new ArrayList<>()).add(word);
        }
        return new ArrayList<>(map.values());
    }
}
