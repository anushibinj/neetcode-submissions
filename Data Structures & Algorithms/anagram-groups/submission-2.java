class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mapMap = new HashMap<>();
        for(String str : strs) {
            String mappedStr = mapStringToMap(str);
            List<String> existingGroup = mapMap.getOrDefault(mappedStr, new ArrayList<>());
            existingGroup.add(str);
            mapMap.put(mappedStr, existingGroup);
        }
        List<List<String>> res = new ArrayList<>();
        for(List<String> aList : mapMap.values()) {
            res.add(aList);
        }
        return res;
    }

    private String mapStringToMap(String str) {
        int[] cnt = new int[26];
        for(char c : str.toCharArray()) {
            cnt[c - 'a']++;
        }
        StringBuffer buf = new StringBuffer(26  *2);
        for(int i = 0; i < cnt.length; i++) {
            if(cnt[i] <= 0) continue;
            buf.append((char) 'a' + i);
            buf.append(cnt[i]);
        }
        return buf.toString();
    }
}
