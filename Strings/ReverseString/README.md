This is a string reversal problem using a character array. We need to reverse the given string.

I'm using the two-pointer technique to solve this problem. I initialize two pointers: left and right.

The left pointer starts at the beginning of the character array, and the right pointer starts at the end.

Then, I swap the characters at these two positions. After swapping, I increment the left pointer and decrement the right pointer.

I repeat this process until both pointers meet or cross each other. Finally, we get the reversed string.

This approach takes O(n) time and O(1) extra space.