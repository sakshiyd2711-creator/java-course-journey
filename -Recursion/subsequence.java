//Get subsequence 
//subsequence--->order matter


import java.util.*;

public class Main {

    static void subsequence(int i, String str, String res, ArrayList<String> ans) {

        if (i == str.length()) {
            if (res.length() > 0) {//to avoid empty string on array
                ans.add(res);
            }
            return;
        }

        // Take
        subsequence(i + 1, str, res + str.charAt(i), ans);

        // Not take
        subsequence(i + 1, str, res, ans);
    }

    public static void main(String[] args) {

        String str = "abc";

        ArrayList<String> ans = new ArrayList<>();

        subsequence(0, str, "", ans);

        System.out.println(ans);
    }
}
//Get subsequence 
//subsequence--->order matter


import java.util.*;

public class Main {

    static void subsequence(int i, String str, String res, ArrayList<String> ans) {

        if (i == str.length()) {
            if (res.length() > 0) {//to avoid empty string on array
                ans.add(res);//here bcz string immutable last time we use arraylist so create new refernceee...
            }
            return;
        }

        // Take
        subsequence(i + 1, str, res + str.charAt(i), ans);

        // Not take
        subsequence(i + 1, str, res, ans);
    }

    public static void main(String[] args) {

        String str = "abc";

        ArrayList<String> ans = new ArrayList<>();

        subsequence(0, str, "", ans);

        System.out.println(ans);
    }
}
[abc, ab, ac, a, bc, b, c]
