
import java.util.*;

class Solution {
    public int secondHighest(String s) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }

        int largest = -1;
        int secondLargest = -1;

        for (int num : set) {

            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest) {
                secondLargest = num;
            }
        }

        return secondLargest;
    }
}
