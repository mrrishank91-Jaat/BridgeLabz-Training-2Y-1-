package Advanced_Recursion;

import java.util.ArrayList;
import java.util.Collections;

public class FindSubSequence {
    public static ArrayList<String> getSSQ(String input) {
        if (input.isEmpty()) {
            ArrayList<String> result = new ArrayList<>();
            result.add("");
            return result;
        }

        char ch = input.charAt(0);
        ArrayList<String> smallAns = getSSQ(input.substring(1));
        ArrayList<String> result = new ArrayList<>();
        for (String ss : smallAns) {
            result.add(ss);
            result.add(ch + ss);
        }
        Collections.sort(result);
        return result;
    }
}
