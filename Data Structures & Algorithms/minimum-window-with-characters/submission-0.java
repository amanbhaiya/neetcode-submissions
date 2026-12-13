class Solution {
    
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }
        Map<Character, Integer> required = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            required.put(c, required.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> window = new HashMap<>();

        int left = 0;
        int have = 0;
        int need = required.size();

        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);
            if (required.containsKey(c)
                    && window.get(c).intValue() == required.get(c).intValue()) {
                have++;
            }
            while (have == need) {
                int windowLength = right - left + 1;
                if (windowLength < minLength) {
                    minLength = windowLength;
                    startIndex = left;
                }
                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);
                if (required.containsKey(leftChar)
                        && window.get(leftChar) < required.get(leftChar)) {
                    have--;
                }
                left++;
            }
        }
        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(startIndex, startIndex + minLength);
    }

}
