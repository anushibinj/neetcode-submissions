class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] countArrS = buildCountArr(s);
        int[] countArrT = buildCountArr(t);
        for(int i = 0; i < countArrS.length; i++) {
            if(countArrS[i] != countArrT[i]) return false;
        }
        return true;
    }

    private int[] buildCountArr(String s) {
        int[] countArr = new int[26];
        for(char c : s.toCharArray()) {
            countArr[c - 'a']++;
        }
        return countArr;
    }
}
