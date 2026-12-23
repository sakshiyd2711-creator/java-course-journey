//print all subset
subset--->oder not matter [1,2]==[2,1]
import java.util.*;
public class Main
{
    static void gensubset(int [] arr,int i,ArrayList<Integer>subset){
        if(i==arr.length){
            System.out.println(subset);
            return;
        }
        
        //exclude
        gensubset(arr,i+1,subset);
        
        //include
        subset.add(arr[i]);
        gensubset(arr,i+1,subset);
        subset.remove(subset.size()-1);
    }
	public static void main(String[] args) {
	 int [] arr={5,4,1};
	 ArrayList <Integer> subset=new ArrayList<>();
	 gensubset(arr,0,subset);
	
	}
}


[]
[1]
[4]
[4, 1]
[5]
[5, 1]
[5, 4]
[5, 4, 1]


//store all arraylist in subset ans
ans global variable

import java.util.*;
public class Main
{   
    static ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
    static void gensubset(int [] arr,int i,ArrayList<Integer>subset){
        if(i==arr.length){
            ans.add(new ArrayList<> (subset));
            return;
        }
        
        //exclude
        gensubset(arr,i+1,subset);
        
        //include
        subset.add(arr[i]);
        gensubset(arr,i+1,subset);
        subset.remove(subset.size()-1);
    }
	public static void main(String[] args) {
	 int [] arr={5,4,1};
	 ArrayList <Integer> subset=new ArrayList<>();
	 gensubset(arr,0,subset);
	 System.out.println(ans);
	
	}
}

// Why do we use new ArrayList<>(subset)?

// We want to store a copy of the current subset in ans.
// - subset is the current list.
// - new ArrayList<>(subset) creates a separate copy.
// - This is important because later subset changes during backtracking.


//if only ans.add(subset)---> then it print [][][][][][] empty arraylist


 generate all subset T.C-->2^n each iteam 2 possibility either take or not
S.C--->0(n)--->largest branch of tree


78 subset problem acciojob
target subset sum acciojob --->order mae problem

    public static ArrayList<ArrayList<Integer>> findSubsets(int i,int[] arr, int tar,int sum,ArrayList<Integer> subset) {
        if(i>=arr.length || sum> tar){
            return;
        }
        if(sum==tar){
            return;
        }
        //take
        subsets.add(arr[i]);
        findSubsets(i+1,arr,tar,sum+arr[i],subset);
        subsets.remove(subsets.size()-1);

        //not take
        findSubsets(i+1,arr,tar,sum,subset);
      
        
    }



494 Target Sum Leetcode
class Solution {

    static int sum(int i,int[]nums,int sum,int target){
        if(i==nums.length && sum==target){
            return 1;
        }
        if(i==nums.length){
            return 0;
        }
        
        return sum(i+1,nums,sum+(nums[i]),target)+sum(i+1,nums,sum-(nums[i]),target);
    }
    public int findTargetSumWays(int[] nums, int target) {
        return sum(0,nums,0,target);
    }
}
Example 1:

Input:
int[] nums = new int[]{1, 1, 1, 1, 1};
int target = 3;

Output: 5
Explanation: There are 5 ways to assign symbols to make the sum of nums be target 3.
-1 + 1 + 1 + 1 + 1 = 3
+1 - 1 + 1 + 1 + 1 = 3
+1 + 1 - 1 + 1 + 1 = 3
+1 + 1 + 1 - 1 + 1 = 3
+1 + 1 + 1 + 1 - 1 = 3


	416 partition equal subset sum-->leetcode
class Solution {
    static boolean subsetsum(int i,int[] nums,int target,int sum){
        if(sum==target){
            return true;
        }
        if(i==nums.length){
            return false;
        }

        return subsetsum(i+1,nums,target,sum) ||subsetsum(i+1,nums,target,sum+nums[i]);//any one of pair then true
    }
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        if(sum%2==1){//1, 2, 3, 5 if sum=11 odd 11/2 5.5 not ble to divide in 2 bz integer
            return false;
        }

        return subsetsum(0,nums,sum/2,0);
        
    }
}
//T.C-->2^n





