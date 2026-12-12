class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(char c : arr){
            if(Character.isLetterOrDigit(c)){
                sb.append(Character.toLowerCase(c));
            }
        }
        String trim = sb.toString();
        char[] trimArr = trim.toCharArray();
        int left = 0;
        int right = trim.length() - 1;
        while(left < right){
            if(trimArr[left] != trimArr[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
