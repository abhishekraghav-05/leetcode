class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        int sum = 0;
        for(String i : operations) {
            if(i.equals("+")) {
                int a = stack.pop();
                int b = stack.peek();
                stack.push(a);
                int comb = a + b;
                sum += comb;
                stack.push(comb);
            }else if(i.equals("D")) {
                // int a = stack.pop();
                int doub = 2 * stack.peek();
                sum += doub;
                stack.push(doub);
            }else if(i.equals("C")) {
                int del = stack.pop();
                sum -= del;
            }else {
                int x = Integer.parseInt(i);
                sum += x;
                stack.push(x);
            }
        }

        return sum;
    }
}