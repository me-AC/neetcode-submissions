class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // [
        //     {[{a,1},{c,1},{d,1}     ,   ['act']]}
        // ]
        Map<Map<Character,Integer>,List<String>> map = new HashMap<>();

        for (String s : strs) {
            Map<Character,Integer> charmap = new HashMap<>();
            for (int i = 0; i<s.length(); i++) {
                char c = s.charAt(i);
                charmap.put(c, charmap.getOrDefault(c, 0) + 1);
            }
            if (map.containsKey(charmap)) {
                map.get(charmap).add(s);
            } else {
                List<String> l = new ArrayList<>();
                l.add(s);
                map.put(charmap, l);
            }
        }

        return new ArrayList<>(map.values());
    }
}