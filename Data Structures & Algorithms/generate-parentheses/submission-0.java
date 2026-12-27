class Solution {
    public List<String> generateParenthesis(int n) {
        return generate("", n, 0, 0);
    }

    private List<String> generate(String curr, int n, int used, int closed) {
        if (used == n) {
            for (int i = 0; i < n - closed; i++) {
                curr += ")";
            }

            return new ArrayList<>(List.of(curr));
        }

        List<String> open = generate(curr + "(", n, used + 1, closed);

        if (used > closed) {
            List<String> close = generate(curr + ")", n, used, closed + 1);
            open.addAll(close);
        }

        return open;
    }
}
