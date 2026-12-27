class Solution {
    public int[] nextGreaterElements(int[] nums) {
         Stack<Integer> stack = new Stack<>();
      
        int[] arr=new int[nums.length];
        int n=nums.length;
        Arrays.fill(arr,-1);

        for (int i = 2*nums.length-1; i >=0 ; i--) {
            int num=nums[i%n];

            while (!stack.isEmpty() && stack.peek() <= num) {
                stack.pop();
            }
            if(i<n&&!stack.isEmpty()){
                 arr[i]=stack.peek();
            }

            stack.push(num);
        }

       

        return arr;
    }
}