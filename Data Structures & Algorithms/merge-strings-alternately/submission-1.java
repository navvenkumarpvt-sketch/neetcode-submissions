class Solution {
    public String mergeAlternately(String word1, String word2) {
        int size1 = word1.length();
        int size2 = word2.length();
        StringBuilder result = new StringBuilder();
        int left = 0;
        while(left<size1 && left<size2){
            result.append(word1.charAt(left)).append(word2.charAt(left));
            left++;
        }

        if(left<size1){
            while(left<size1){
                result.append(word1.charAt(left));
                left++;
            }
        }

        if(left<size2){
            while(left<size2){
                result.append(word2.charAt(left++));
            }
        }

        return result.toString();
    }
}