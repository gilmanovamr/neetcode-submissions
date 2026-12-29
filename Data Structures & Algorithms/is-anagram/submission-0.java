class Solution {
    public boolean isAnagram(String s, String t) {
        char[] x1 = s.toCharArray();
        char[] x2 = t.toCharArray();

        Arrays.sort(x1);
        Arrays.sort(x2);

        String x3 = new String(x1);
        String x4 = new String(x2);

        if(x3.equals(x4)){
            return true;
        }
        return false;
    }
}
