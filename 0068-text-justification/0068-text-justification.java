import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int n = words.length;

        while (i < n) {
            int j = i;
            int lineCharLen = 0;

            // Greedily pack as many words as fit in the current line
            while (j < n && lineCharLen + words[j].length() + (j - i) <= maxWidth) {
                lineCharLen += words[j].length();
                j++;
            }

            int numWords = j - i;
            int totalSpaces = maxWidth - lineCharLen;
            boolean isLastLine = (j == n);

            StringBuilder line = new StringBuilder();

            if (isLastLine || numWords == 1) {
                // Left-justified: single space between words, remaining spaces at the end
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        line.append(' ');
                    }
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            } else {
                // Fully justified: distribute spaces evenly, extra spaces to left slots
                int gaps = numWords - 1;
                int evenSpaces = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int slotIndex = k - i;
                        int spacesToAdd = evenSpaces + (slotIndex < extraSpaces ? 1 : 0);
                        line.append(" ".repeat(spacesToAdd));
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }
}