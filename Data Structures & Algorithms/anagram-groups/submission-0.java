class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            // It groups strings by key: if key isn't in the map yet, it creates an empty ArrayList for it, then adds strs[i] to that key's list (this is the standard Group Anagrams pattern, where key is usually the sorted characters of the string).
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}
