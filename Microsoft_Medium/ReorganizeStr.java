package Microsoft_Medium;

import java.util.*;

public class ReorganizeStr {

    public static class Info {
        char ch;
        int freq;

        Info(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }
    }

    public static String reorganize(String str) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequencies
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Max Heap
        PriorityQueue<Info> pq = new PriorityQueue<>((a, b) -> b.freq - a.freq);

        for (Character ch : map.keySet()) {
            pq.add(new Info(ch, map.get(ch)));
        }

        StringBuilder sb = new StringBuilder();

        while (!pq.isEmpty()) {

            Info first = pq.poll();

            // Safe to use the most frequent character
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != first.ch) {
                sb.append(first.ch);
                first.freq--;

                if (first.freq > 0) {
                    pq.add(first);
                }
            }
            // Need to use the second most frequent character
            else {

                if (pq.isEmpty()) {
                    return "";
                }

                Info second = pq.poll();

                sb.append(second.ch);
                second.freq--;

                if (second.freq > 0) {
                    pq.add(second);
                }

                pq.add(first);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String s1 = "abcdaad";
        String s2 = "aaabbc";
        String s3 = "aaab";

        System.out.println(reorganize(s1));
        System.out.println(reorganize(s2));
        System.out.println(reorganize(s3));
    }
}