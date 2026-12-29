class Solution {
    public boolean isPalindrome(String s) {
        String[] palindrome = s.split("[!?.,': \\[\\]]+");
        StringBuilder ss1 = new StringBuilder();     
        StringBuilder ss2 = new StringBuilder();
        for(int i = 0; i < palindrome.length; i++){
                ss1.append(palindrome[i]);
                ss2.append(palindrome[i]);
        }
        ss2.reverse();
        if(ss1.toString().equalsIgnoreCase(ss2.toString())){
            return true;
        }
        return false;

    }
}
