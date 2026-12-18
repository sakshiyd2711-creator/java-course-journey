
import java.util.*;
public class Main
{
    
//     static String reverse(String str){
//         if(str.length()==1){
//             return str;
//         }
//         return str.substring(1)+ str.charAt(0);
        
//     }
 //t.c 0(n);   
    
// 	public static void main(String[] args) {
// 	    System.out.println(reverse("Hello"));
	
// 	}
   
   //optimize using string builder bcz in sb appent at constatnt time
//   static void reverse(String str,StringBuilder ans,int i){
//       if(i<0){
//           return;
//       }
//       ans.append(str.charAt(i));
//       reverse(str,ans,i-1);
//   }
   
//   public static void main(String[] args){
//         String str="Hello";
//       StringBuilder ans=new StringBuilder();
//       reverse(str,ans,str.length()-1);
       
//       System.out.println(ans);
//   }
//t.c 0(n)

static String ans="";
static void reverse(String str,int i){
      if(i<0){
          return;
      }
      ans+=str.charAt(i);
      reverse(str,i-1);
  }
   
  public static void main(String[] args){
        String str="Hello";
       
      reverse(str,str.length()-1);
       
      System.out.println(ans);
  } 
  
  //t.c and s.c 0(n2)


}
