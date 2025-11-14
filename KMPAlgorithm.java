package org.example;
// kmp algorithm implementation
// time complexity: O(n + m)
// space complexity: O(m)

import java.util.ArrayList;
import java.util.List;

public class KMPAlgorithm {

    // build lps array for pattern
    // lps stores longest prefix that is also suffix
    private static int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        lps[0] = 0;

        int i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    // main search function using kmp
    // returns all positions where pattern is found
    public static List<Integer> search(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();

        // edge cases
        if (text == null || pattern == null || pattern.length() == 0) {
            return matches;
        }

        if (pattern.length() > text.length()) {
            return matches;
        }

        int n = text.length();
        int m = pattern.length();

        // get LPS array
        int[] lps = computeLPSArray(pattern);

        // search pattern in text
        int i = 0; // text pointer
        int j = 0; // pattern pointer

        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == m) {
                // found match
                matches.add(i - j);
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return matches;
    }

    private static void displayResults(String text, String pattern, List<Integer> matches) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TEXT: \"" + text + "\" (length: " + text.length() + ")");
        System.out.println("PATTERN: \"" + pattern + "\" (length: " + pattern.length() + ")");
        System.out.println("-".repeat(80));

        if (matches.isEmpty()) {
            System.out.println("Pattern not found in text.");
        } else {
            System.out.println("Pattern found at " + matches.size() + " position(s): " + matches);
            System.out.println("\nMatches visualization:");
            for (int index : matches) {
                System.out.println("  Position " + index + ": ..." +
                        text.substring(Math.max(0, index - 5), Math.min(text.length(), index + pattern.length() + 5)) +
                        "...");
                System.out.println("  " + " ".repeat(Math.min(5, index) + 13) + "^".repeat(pattern.length()));
            }
        }
        System.out.println("=".repeat(80));
    }

    // test the algorithm
    public static void main(String[] args) {
        System.out.println("\n*** KMP STRING MATCHING ALGORITHM - TEST CASES ***\n");

        // test 1: short string
        System.out.println("\n### TEST CASE 1: SHORT STRING ###");
        String text1 = "ABABCABAB";
        String pattern1 = "ABAB";
        List<Integer> result1 = search(text1, pattern1);
        displayResults(text1, pattern1, result1);

        // test 2: medium string
        System.out.println("\n### TEST CASE 2: MEDIUM-LENGTH STRING ###");
        String text2 = "The quick brown fox jumps over the lazy dog. The fox is quick and clever.";
        String pattern2 = "fox";
        List<Integer> result2 = search(text2, pattern2);
        displayResults(text2, pattern2, result2);

        // test 3: long string
        System.out.println("\n### TEST CASE 3: LONGER STRING ###");
        String text3 = "In computer science, the Knuth-Morris-Pratt algorithm (or KMP algorithm) is a " +
                "string-searching algorithm that searches for occurrences of a word within a main " +
                "text string by employing the observation that when a mismatch occurs, the word " +
                "itself embodies sufficient information to determine where the next match could " +
                "begin, thus bypassing re-examination of previously matched characters.";
        String pattern3 = "algorithm";
        List<Integer> result3 = search(text3, pattern3);
        displayResults(text3, pattern3, result3);

        // additional tests
        System.out.println("\n### ADDITIONAL TEST CASES ###");

        // test 4: pattern not found
        System.out.println("\n--- Test 4: Pattern not found ---");
        String text4 = "Hello World";
        String pattern4 = "xyz";
        List<Integer> result4 = search(text4, pattern4);
        displayResults(text4, pattern4, result4);

        // test 5: overlapping patterns
        System.out.println("\n--- Test 5: Overlapping patterns ---");
        String text5 = "AAAAAAA";
        String pattern5 = "AAA";
        List<Integer> result5 = search(text5, pattern5);
        displayResults(text5, pattern5, result5);

        // test 6: pattern equals text
        System.out.println("\n--- Test 6: Pattern equals text ---");
        String text6 = "MATCH";
        String pattern6 = "MATCH";
        List<Integer> result6 = search(text6, pattern6);
        displayResults(text6, pattern6, result6);

        // complexity analysis
        System.out.println("\n\n" + "=".repeat(80));
        System.out.println("COMPLEXITY ANALYSIS");
        System.out.println("=".repeat(80));
        System.out.println("\nTIME COMPLEXITY:");
        System.out.println("  • LPS Array Construction: O(m) where m = pattern length");
        System.out.println("  • Pattern Searching: O(n) where n = text length");
        System.out.println("  • Overall: O(n + m)");
        System.out.println("\nSPACE COMPLEXITY:");
        System.out.println("  • LPS Array: O(m)");
        System.out.println("  • Result List: O(k) where k = number of matches");
        System.out.println("  • Overall: O(m + k)");
        System.out.println("\nADVANTAGES:");
        System.out.println("  • Linear time complexity - very efficient");
        System.out.println("  • No backtracking in the text");
        System.out.println("  • Useful when pattern needs to be searched multiple times");
        System.out.println("=".repeat(80) + "\n");
    }
}