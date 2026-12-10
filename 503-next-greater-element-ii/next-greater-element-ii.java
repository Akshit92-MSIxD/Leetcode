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

                 if(i<n)
                 nge[i] = ((stack.size() == 0) ? -1 : stack.peek());

                 stack.push(curr);
            } 

            return nge;



    }
}