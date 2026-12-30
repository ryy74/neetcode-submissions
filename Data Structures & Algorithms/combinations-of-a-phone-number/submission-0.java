class Solution {

    private static final Map<Character, String> mapping = Map.of(
        '2', "abc",
        '3', "def",
        '4', "ghi",
        '5', "jkl",
        '6', "mno",
        '7', "pqrs",
        '8', "tuv",
        '9', "wxyz"
    );

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        combinations(digits, "", result);
        return result;
    }

    private void combinations(String digits, String curr, List<String> result) {
        if (digits.equals("")) {
            return;
        }

        if (curr.length() == digits.length()) {
            result.add(curr);
            return;
        }

        for (char c : mapping.get(digits.charAt(curr.length())).toCharArray()) {
            combinations(digits, curr + c, result);
        }
    }
}
