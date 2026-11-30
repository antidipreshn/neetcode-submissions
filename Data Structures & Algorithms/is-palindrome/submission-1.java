class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        String sn = s.toLowerCase();
        while (left<=right) {
            while (left<right && !Character.isLetterOrDigit(sn.charAt(left))) left++;
            while (left<right && !Character.isLetterOrDigit(sn.charAt(right))) right--;
            if (sn.charAt(left)!=sn.charAt(right)) {
                return false;
            }
            right--;
            left++;
        }
        return true;
    }
}
