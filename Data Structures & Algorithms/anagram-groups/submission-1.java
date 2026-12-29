class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            String t = s;
            char[] ar= s.toCharArray();
            Arrays.sort(ar);
            String key = new String(ar);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }
        return new ArrayList(map.values());
    }
}