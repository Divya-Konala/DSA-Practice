class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> res = new Stack<>();
        int sum = 0;
        for(int i=0;i<operations.length;i++){
            String ch=operations[i];
            if (ch.equals("C")){
                sum -= res.pop();
            }else if(ch.equals("D")){
                int topMost = res.peek();
                res.push(topMost*2);
                sum += topMost*2;
            }else if(ch.equals("+")){
                int topOne = res.pop();
                int topSecond = res.peek();
                int topMost = topOne+topSecond;
                res.push(topOne);
                res.push(topMost);
                sum += topMost;
            }else{
                int num = Integer.parseInt(ch);
                res.push(num);
                sum += num;
            }
        }
        return sum;
    }
}