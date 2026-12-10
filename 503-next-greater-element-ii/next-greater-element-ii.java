

// Approach : Use Monotonic Stack + Circular Array Traversal !!!
// Note : Traverse the array twice from right to left to simulate a circular array.
//         For every element, pop all smaller or equal elements from the stack.
//         The remaining stack top represents its Next Greater Element.
//         *** Store the result only during the second traversal (original array) i.e from n-1 to 0 real indices :)
// TC : O(n) [ Each element is pushed and popped at most once ]
// SC : O(n) [ for Stack and Result Array ]

class Solution {
    public int[] nextGreaterElements(int[] nums) {
         
            
            int n = nums.length;

            int[] nge = new int[n];

            Deque<Integer> stack = new ArrayDeque<>();

            for(int i=2*n-1;i>=0;i--)
            { 
                 int curr = nums[i%n];

                 while(!stack.isEmpty() && curr >= stack.peek())
                 stack.pop();

                 if(i<n) // only calculate nge for real indices -> n-1 to 0 
                 nge[i] = ((stack.size() == 0) ? -1 : stack.peek());

                 stack.push(curr);
            } 

            return nge;



    }
}