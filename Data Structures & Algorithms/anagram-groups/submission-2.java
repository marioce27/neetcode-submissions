class Solution {
    
    public List<List<String>> groupAnagrams(String[] strs) {

        //code + each of its anagram
        Map<String, List<String> > map = new HashMap<>();


        for(String s : strs){
            String code = countCode(s);

            if(!map.containsKey(code)){
                ArrayList<String> list = new ArrayList<>();
                list.add(s);
                map.put(code,list);
            }else{
                map.get(code).add(s);
            }


        }

        return new ArrayList<>(map.values());

    }


    public static String countCode(String s){

        int[] counter = new int[26];


        for(char c : s.toCharArray()){
            counter[ c - 'a']++;
        }

        String result = Arrays.toString(counter);

        return result;
    }

}
