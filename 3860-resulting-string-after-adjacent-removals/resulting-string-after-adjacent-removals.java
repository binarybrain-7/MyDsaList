class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            if (sb.length() > 0) {
                char top = sb.charAt(sb.length() - 1);
                int diff = Math.abs(c - top);
                // Consecutive in standard alphabet (diff == 1) or circular ('a' & 'z', diff == 25)
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(c);
        }
        
        return sb.toString();
    }
}