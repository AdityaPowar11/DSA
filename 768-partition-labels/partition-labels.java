class Solution {
    public List<Integer> partitionLabels(String s) {

        List<Integer> partitions = new ArrayList<>();

        for(int i=0;i<s.length();i++){
            int start_index =i;
            int end_index = s.lastIndexOf(s.charAt(start_index));

            for(int j = start_index+1 ;j<=end_index-1;j++){

                int last_index_of_next_char = s.lastIndexOf(s.charAt(j));

                if(last_index_of_next_char > end_index){
                    end_index = last_index_of_next_char;
                }
            }

            partitions.add(end_index-start_index + 1);
            i= end_index;
        }

        return partitions;
        
    }
}