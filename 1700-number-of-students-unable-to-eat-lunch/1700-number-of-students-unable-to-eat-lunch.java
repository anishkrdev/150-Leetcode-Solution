class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> dq = new ArrayDeque<>();

        for(int student:students){
            dq.offer(student);
        }

        int i = 0 ; // sandwitches arr ke 0th index pe
        int count = 0;
        int n = students.length;
        while(!dq.isEmpty() && count < n ){
            if(dq.peekFirst()== sandwiches[i]){
                dq.poll();
                count = 0;
                i++;
                n = dq.size();
            }
            else{
                dq.offerLast(dq.poll());
                count++;
            }
        }
        return dq.size();
        
    }
}