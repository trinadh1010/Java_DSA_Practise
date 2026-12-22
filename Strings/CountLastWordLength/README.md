My Approach

I solved this problem using backward traversal with two while loops.

First, I initialize i to the last index of the string using s.length() - 1 and set count to 0.

In the first while loop, I skip all the spaces at the end of the string by decrementing i.

After skipping the spaces, I use the second while loop to count the characters of the last word. Whenever I find a non-space character, I increase count and move i backwards.

The loop stops when I find a space or reach the beginning of the string.

Finally, count gives the length of the last word.

Complexity Analysis

Time Complexity: O(n) – In the worst case, we traverse the entire string.

Space Complexity: O(1) – I use only two variables, i and count.