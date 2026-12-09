class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        boolean[] vowelMap = new boolean[words.length];
        for(int i = 0; i < words.length; i++) {
            vowelMap[i] = validString(words[i]);
        }
        int[] result = new int[queries.length];
        for(int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            int l = query[0];
            int r = query[1];
            int count = 0;
            for(int j = l; j <= r; j++) {
                if(vowelMap[j]) {
                    count++;
                }
            }
            result[i] = count;
        }
        return result;
    }

    private boolean validString(String word) {
        if(word == null || word.length() == 0) return false;
        return isVowel(word.charAt(0)) && isVowel(word.charAt(word.length() - 1));
    }

    private boolean isVowel(char c) {
        return switch(c) {
            case 'a', 'e', 'i', 'o', 'u' -> true;
            default -> false;
        };
    }
}