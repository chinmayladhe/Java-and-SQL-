public class CountAndSay {
    public String countAndSay(int n) {
        if (n == 1) return "1"; // base case
        
        String current = "1";

        for (int i = 2; i <= n; i++) {
            StringBuilder next = new StringBuilder();
            int j = 0;

            while (j < current.length()) {
                char ch = current.charAt(j);
                int count = 0;

                // Count how many times ch repeats
                while (j < current.length() && current.charAt(j) == ch) {
                    count++;
                    j++;
                }

                next.append(count); // say how many times
                next.append(ch);    // say which number
            }

            current = next.toString(); // prepare for next round
        }

        return current;
    }
}

