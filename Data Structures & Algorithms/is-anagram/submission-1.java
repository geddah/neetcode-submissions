class Solution {
    public boolean isAnagram(String s, String t) {
        
        char[] s_array = s.toCharArray();
        char[] t_array = t.toCharArray();
        if (s_array.length != t_array.length) {
            return false;
        }
        Map<Character, Integer> s_map = new HashMap<>();
        for(int i = 0; i < s_array.length; i++) {
            if(s_map.containsKey(s_array[i])) {
                s_map.put(s_array[i], s_map.get(s_array[i]) + 1);
            } else {
                s_map.put(s_array[i], 1);
            }
        }

        for(int i = 0; i < t_array.length; i++) {
            if(s_map.containsKey(t_array[i])) {
                if(s_map.get(t_array[i]) > 0) {
                    s_map.put(t_array[i], s_map.get(t_array[i]) - 1);
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
