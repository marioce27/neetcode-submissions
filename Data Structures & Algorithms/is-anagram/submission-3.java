class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> mapS = countChar(s);
        HashMap<Character, Integer> mapT = countChar(t);

        for (Character key : mapS.keySet()) {
            if (!mapT.containsKey(key) || !mapS.get(key).equals(mapT.get(key))) {
                return false;
            }
        }

        return true;
    }

    public HashMap<Character,Integer> countChar( String s){

        HashMap<Character,Integer> result = new HashMap<>();

        for( int i = 0; i < s.length() ; i++){
            
            char c = s.charAt( i );

            if( !result.containsKey( c ) ){
                result.put( c , 1);
            }else{
                result.put( c , result.get( c ) + 1 );
            }
        }

        return result;
    }

}
