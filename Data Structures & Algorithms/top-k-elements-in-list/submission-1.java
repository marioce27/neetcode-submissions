class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        

        //count frequency
        for( int num : nums){

          if( frequencyMap.get(num) == null ){
            frequencyMap.put(num, 1);
          }else{
            frequencyMap.put(num, frequencyMap.get(num)+1);
          }


        }

        // creating buckets where index = apperance
        List<Integer>[] buckets = new List[ nums.length + 1];

        for(int i = 0; i < buckets.length; i++){
            buckets[i] = new ArrayList<>();
        }

        for( Map.Entry <Integer,Integer> entry : frequencyMap.entrySet()){

            int number = entry.getKey();
            int count = entry.getValue();

            buckets[ count ].add(number);
        }


        int[]result = new int[k];

        int resultIndex = 0;

        for(int count = buckets.length - 1 ; count > 0 ; count --){

            for( int number : buckets[count]){
                result[resultIndex] = number;
                resultIndex ++;

                if(resultIndex == k){
                    return result;
                }

            }

        }


        return result;

    }
}
