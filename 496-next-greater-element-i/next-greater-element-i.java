class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

          Map<Integer,Integer> nge = new HashMap<>();

          Deque<Integer> stack = new ArrayDeque<>();

          int n2 = nums2.length;

          for(int i=n2-1;i>=0;i--)
          {
              int curr_num = nums2[i];

              while(!stack.isEmpty() && curr_num > stack.peek())
                stack.pop();

                if(!stack.isEmpty())
                nge.put(curr_num,stack.peek());
                else
                nge.put(curr_num,-1);

                stack.push(curr_num);
          } 

         int n1 = nums1.length;

         int[] res = new int[n1];

         for(int i=0;i<n1;i++)
              res[i] = nge.get(nums1[i]);

        return res;


            
    }
}