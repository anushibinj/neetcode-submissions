class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] prefix = new int[words.length + 1];
        for(int i = 0; i < words.length; i++) {
            boolean isValid = validString(words[i]);
            int prefIdx = i + 1;
            prefix[prefIdx] = prefix[prefIdx - 1] + (isValid ? 1 : 0);
            // System.out.print(prefix[prefIdx] + " ");
        }
        int[] result = new int[queries.length];
        for(int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            int l = query[0];
            int r = query[1];
            int count = prefix[r + 1] - prefix[l];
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