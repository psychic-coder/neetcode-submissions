class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

      
        int[] shoppingList = new int[128];
        for (char c : t.toCharArray()) {
            shoppingList[c]++;
        }

        int left = 0;
        int lettersStillNeeded = t.length(); 
        int minLength = Integer.MAX_VALUE;   
        int bestStart = 0;                  

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);

         
            if (shoppingList[rightChar] > 0) {
                lettersStillNeeded--;
            }
         
            shoppingList[rightChar]--;

          
            while (lettersStillNeeded == 0) {
                
               
                int currentWindowSize = right - left + 1;
                if (currentWindowSize < minLength) {
                    minLength = currentWindowSize;
                    bestStart = left;
                }

                
                char leftChar = s.charAt(left);
                shoppingList[leftChar]++;

                
                if (shoppingList[leftChar] > 0) {
                    lettersStillNeeded++; 
                }

                left++; 
            }
        }

        
        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

       
        return s.substring(bestStart, bestStart + minLength);
    }
}
