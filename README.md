# Bonus_Task
Report: Implementation of the Knuth-Morris-Pratt (KMP) Algorithm
Student: Zhaskairat Ayaulym

1. Introduction and Problem Statement
Objective: To develop and test an efficient implementation of the Knuth-Morris-Pratt (KMP) algorithm in Java to find all occurrences of a given Pattern within a target Text.

KMP's Core Idea: The main goal of KMP is to solve the string matching problem with an optimal linear time complexity of O(N+M) (where N is the text length and M is the pattern length). It achieves this by utilizing the pattern's internal structure to ensure that the pointer for the main text never moves backward (no backtracking) during the search.

2. Implementation Structure
My implementation is organized into two primary, interconnected components:

2.1. Building the LPS Array (Prefix Function)
The computeLPSArray method calculates the LPS (Longest Proper Prefix which is also a Suffix) array.
What it Stores: LPS[i] holds the length of the longest proper prefix of the pattern substring P[0..i] that is also a suffix of P[0..i].
Significance: This array is the foundation of KMP. It tells us exactly where to shift the pattern upon a mismatch, allowing us to resume comparison from a point where we know a partial match already exists.
Construction Complexity: O(M), as the algorithm performs a single linear pass over the pattern.
2.2. The Main Search Function (search)
The search method performs the pattern matching using the pre-computed LPS array.
Pointers: It uses two pointers, i for the text and j for the pattern.
Handling Mismatch: When a mismatch occurs (text.charAt(i) != pattern.charAt(j)):
If j>0, we apply the optimal shift: j is reset to LPS[j−1]. The text pointer i remains stationary.
If j=0, the mismatch is at the very beginning of the pattern, so we simply move to the next character in the text: i++.
Handling Match: When the entire pattern is matched (j reaches M), we record the match position and then immediately use the LPS array (j=lps[j−1]) to prepare for finding any overlapping occurrences without wasting time.
3. Complexity Analysis
Overall Time Complexity: O(N+M). This is the sum of O(M) for the LPS calculation and O(N) for the text search. This confirms the algorithm's optimal linear performance.

Overall Space Complexity: O(M). This space is required to store the LPS array, which is proportional to the length of the pattern.

4. Testing and Results
The implemented main function includes several test cases to validate the algorithm's correctness across different scenarios:
Standard Cases: Successfully found non-overlapping occurrences (e.g., "ABAB" in "ABABCABAB").
Overlapping Patterns: Crucially, the test with "AAAAAAA" and pattern "AAA" correctly identified all five overlapping matches (indices 0, 1, 2, 3, 4). This confirms the proper use of the LPS[j−1] shift logic after a full match.
No Match: Handled cases where the pattern does not exist in the text.
All test cases passed successfully, validating the correct implementation of the KMP algorithm's core logic.

5. Conclusion
The implementation of the Knuth-Morris-Pratt algorithm is successful. The code is logically sound, well-structured, and achieves the required linear time complexity O(N+M), making it a highly efficient solution for the single-pattern string matching problem.
