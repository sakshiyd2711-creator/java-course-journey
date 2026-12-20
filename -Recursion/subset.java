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


if only ans.add(subset)---> then it print [][][][][][] empty arraylist
