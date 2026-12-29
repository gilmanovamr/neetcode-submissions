class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return ""; 
        
        Arrays.sort(strs);
        
        String x1 = strs[0];
        String x2 = strs[strs.length - 1];
        
        StringBuilder countString = new StringBuilder();
        
        int minLen = Math.min(x1.length(), x2.length());
        
        for (int i = 0; i < minLen; i++) {
            if (x1.charAt(i) == x2.charAt(i)) {  
                countString.append(x1.charAt(i));
            } else {
                break; 
            }
        }
        
        return countString.toString();
    }
}