class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        partition(s, new ArrayList<>(), 0, result);
        return result;
    }

    private void partition(String s, List<String> curr, int index, List<List<String>> result) {
        if (index == s.length() - 1) {
            if (isPalindrome(s, 0, index)) {
                curr.add(s);
                result.add(new ArrayList<>(curr));
                curr.removeLast();
            }
            return;
        }

        if (isPalindrome(s, 0, index)) {
            curr.add(s.substring(0, index + 1));
            partition(s.substring(index + 1), curr, 0, result);
            curr.removeLast();
        }

        partition(s, curr, index + 1, result);
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
