
// Approach : Use a single Stack with Mathematical Encoding Technique !!!
// Note : Whenever a new minimum arrives, store an encoded value instead of the actual value.
// The encoded value helps us identify the new minimum and recover the previous minimum.
// TC : O(1) for each operation
// SC : O(n)

class MinStack {

    ArrayDeque<Long> stack;
    long minValue;

    public MinStack() {
        stack = new ArrayDeque<>();
        minValue = Long.MAX_VALUE;
    }

    public void push(int value) {

        if(value < minValue) {
            long encodedValue = 2 * (long)value - minValue;
            stack.push(encodedValue);
            minValue = value;
        }
        else {
            stack.push((long)value);
        }
    }

    public void pop() {

        if(stack.peek() < minValue) {
            long encodedValue = stack.pop();
            minValue = 2 * (long)minValue - encodedValue;
        }
        else {
            stack.pop();
        }

        if(stack.isEmpty())
            minValue = Long.MAX_VALUE;
    }

    public int top() {

        if(stack.peek() < minValue)
            return (int)minValue;

        return (int)(stack.peek() + 0);
    }

    public int getMin() {
        return (int)minValue;
    }
}


/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */