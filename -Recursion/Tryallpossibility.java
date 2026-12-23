//Try all possibility
//previous only 2 choices here all try choices

syntax
//base case
//Try all possibility
//for(){
//choose
//recursive call
//remove } }

//17 Letter combination of phone nhumber
//sb --->heap memory mae stor hota hai
import java.util.*;
public class Main
{   
    
    static String [] keys={"","","abc","def","ghi","jkl","mno","pqr"} ;
    
    static void combination(int i,String digit,StringBuilder str,ArrayList<String> ans){
        if(i==digit.length()){
            ans.add(str.toString());
            return;
        }
        
        int currdigit=digit.charAt(i)-'0';
        String CurrString=keys[currdigit];
        
        str.append(CurrString.charAt(0));
        combination(i+1,digit,str,ans);
        str.deleteCharAt(str.length()-1);
        
         str.append(CurrString.charAt(1));
        combination(i+1,digit,str,ans);
        str.deleteCharAt(str.length()-1);
        
        
         str.append(CurrString.charAt(2));
        combination(i+1,digit,str,ans);
        str.deleteCharAt(str.length()-1);
    }
	public static void main(String[] args) {
	    StringBuilder str=new StringBuilder();
	    ArrayList<String> ans=new ArrayList<>();
	    combination(0,"23",str,ans);
	    System.out.println(ans);
		
	}
}
//[ad, ae, af, bd, be, bf, cd, ce, cf]



//correct way with for loop
import java.util.*;
public class Main
{   
    
    static String [] keys={"","","abc","def","ghi","jkl","mno","pqr"} ;
    
    static void combination(int i,String digit,StringBuilder str,ArrayList<String> ans){
        if(i==digit.length()){
            ans.add(str.toString());
            return;
        }
        
        int currdigit=digit.charAt(i)-'0';
        String CurrString=keys[currdigit];
        
        for(int index=0;index<CurrString.length();index++){
        str.append(CurrString.charAt(index));
        combination(i+1,digit,str,ans);
        str.deleteCharAt(str.length()-1);
    }
       
    }
	public static void main(String[] args) {
	    StringBuilder str=new StringBuilder();
	    ArrayList<String> ans=new ArrayList<>();
	    combination(0,"23",str,ans);
	    System.out.println(ans);
		
	}
}
//[ad, ae, af, bd, be, bf, cd, ce, cf]



//17 leetcode
class Solution {
   
   static String [] keys={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public void combination(int i,StringBuilder str,String digits,ArrayList<String> ans){
        if(i==digits.length()){
            ans.add(str.toString());
            return;
        }
        int currdigit=digits.charAt(i)-'0';
        String currstring=keys[currdigit];
        
        for(int index=0;index<currstring.length();index++){
            str.append(currstring.charAt(index));
            combination(i+1,str,digits,ans);
            str.deleteCharAt(str.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        StringBuilder str=new StringBuilder();
        ArrayList<String> ans=new ArrayList<>();
        if(digits.length()==0){
            return ans;
        }
        combination(0,str,digits,ans);
        return ans;
        
    }
}
//for(char ch:currString.toCharArray())
    str.append(ch);



//77 Combinations Leetcode
class Solution {

    static void combination(int start,int n,int k,ArrayList<Integer>comb,List<List<Integer>>ans){
        if(comb.size()==k){
            ans.add(new ArrayList<>(comb));
            return;
        }

        for(int i=start;i<=n;i++){
            comb.add(i);
            combination(i+1,n,k,comb,ans);//here edge case through dry run understat here state change
            comb.remove(comb.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        ArrayList<Integer> comb=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        combination(1,n,k,comb,ans);

        return ans;
        
    }
}
//Input: n = 4, k = 2
Output: [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
Explanation: There are 4 choose 2 = 6 total combinations.
Note that combinations are unordered, i.e., [1,2] and [2,1] are considered to be the same combination.
