class Solution {

     public boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (Character.toLowerCase(s.charAt(right)) != Character.toLowerCase(s.charAt(left))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        partitionBackTrack(s, res, 0, new ArrayList<>());
        return res;
    }

    private void partitionBackTrack(
        String str, List<List<String>> result, int index, List<String> current) {
        if (index == str.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = index; i < str.length(); i++) {
            if (isPalindrome(str.substring(index, i + 1))) {
                current.add(str.substring(index, i + 1));
                partitionBackTrack(str, result, i + 1, current);
                current.remove(current.size() - 1);
            }
        }
    }
}
