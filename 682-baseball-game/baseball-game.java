class Solution {
    public int calPoints(String[] operations) {


        Stack<Integer> st = new Stack<>();

        for(int i =0;i<operations.length;i++){

            String s = operations[i];

            if(s.equals("C")){
                st.pop();
            }

            else if(s.equals("D")){
                int prev = 2 * st.peek();
                st.push(prev);
            }
            else if(s.equals("+")){
                int a = st.pop();
                int b = st.pop();
                int ans = a + b;

                st.push(b);
                st.push(a);
                st.push(ans);
            }
            else{
                int c = Integer.parseInt(s);
                st.push(c);
            }


        }

        int sum=0;
                for(int s :st){
            System.out.println(s);
        }
        while(!st.isEmpty()){
            sum += st.pop();
        }

        return sum;
        
    }
}