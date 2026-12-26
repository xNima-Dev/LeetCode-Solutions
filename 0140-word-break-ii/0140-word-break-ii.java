import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        Set<String> wordSet = new HashSet<>(wordDict);

        int maxLen = 0;
        for (String word : wordDict) {
            if (word.length() > maxLen) {
                maxLen = word.length();
            }
        }

        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, n, maxLen, wordSet, memo);
    }

    private List<String> dfs(
        String s,
        int start,
        int n,
        int maxLen,
        Set<String> wordSet,
        Map<Integer, List<String>> memo
    ) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> sentences = new ArrayList<>();
        if (start == n) {
            sentences.add("");
            memo.put(start, sentences);
            return sentences;
        }

        int maxEnd = Math.min(n, start + maxLen);
        for (int end = start + 1; end <= maxEnd; end++) {
            String word = s.substring(start, end);
            if (!wordSet.contains(word)) {
                continue;
            }

            List<String> suffixes = dfs(s, end, n, maxLen, wordSet, memo);
            for (String suffix : suffixes) {
                if (suffix.isEmpty()) {
                    sentences.add(word);
                } else {
                    sentences.add(word + " " + suffix);
                }
            }
        }

        memo.put(start, sentences);
        return sentences;
    }
}