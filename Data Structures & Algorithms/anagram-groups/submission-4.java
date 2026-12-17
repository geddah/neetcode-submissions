class Solution {

    private Boolean checkAnagram(String a, String b) {
        
        if(a.length() != b.length()) {
            return false;
        }
        
        Map<Character, Integer> a_map = new HashMap<>();
        Map<Character, Integer> b_map = new HashMap<>();

        for(int i = 0; i < a.length(); i++) {
            if(a_map.containsKey(a.charAt(i))) {
                a_map.put(a.charAt(i), a_map.get(a.charAt(i)) + 1);
            } else {
                a_map.put(a.charAt(i), 1);
            }

            if(b_map.containsKey(b.charAt(i))) {
                b_map.put(b.charAt(i), b_map.get(b.charAt(i)) + 1);
            } else {
                b_map.put(b.charAt(i), 1);
            }
        }

        return a_map.equals(b_map);
    }

    public List<List<String>> groupAnagrams(String[] strs) {  
        //Construct maps for all the strs.

        List<Map<Character, Integer>> maps_list = new ArrayList<>();
        Set<Integer> matched_indices = new HashSet<>();


        List<List<String>> res = new ArrayList<>();

        for(String str: strs) {
            Map<Character, Integer> char_map = new HashMap<>();
            for(Character letter: str.toCharArray()) {
                if(char_map.containsKey(letter)) {
                    char_map.put(letter, char_map.get(letter) + 1);
                } else {
                    char_map.put(letter, 1);
                }
            }
            maps_list.add(char_map);
        }


        for(int i = 0; i < maps_list.size(); i++) {
            List<String> anagram_group = new ArrayList<>();

            for(int j = i ; j < maps_list.size(); j++) {

                if(maps_list.get(i).equals(maps_list.get(j)) && !matched_indices.contains(j)) {
                    anagram_group.add(strs[j]);
                    matched_indices.add(j);
                }
            }
            if(!matched_indices.contains(i)) {
                anagram_group.add(strs[i]);
                matched_indices.add(i);
            }
            if(!anagram_group.isEmpty()) {
                res.add(new ArrayList(anagram_group));
            }
            
        }

        return res;

    }
}
