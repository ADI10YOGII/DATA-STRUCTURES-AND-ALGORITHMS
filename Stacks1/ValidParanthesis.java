package leet.Stacks;
import java.util.*;
public class ValidParanthesis 
{
	 public static boolean isValid(String s) 
	 {
	        Stack<Character> st=new Stack<>();
	        int n=s.length();
	        for(int i=0;i<n;i++)
	        {
	            char ch=s.charAt(i);
	            if(ch=='('||ch=='{'||ch=='[')
	            {
	                st.push(ch);
	            }
	            else
	            {
	                if(st.size()==0)
	                {
	                    return false;
	                }
	                char top=st.peek();

	                
	                if(ch==')'&&top=='('||ch=='}'&&top=='{'||ch==']'&&top=='[')
	                {
	                    st.pop();
	                }
	                else
	                {
	                    return false;
	                }
	            }
	        }

	        if(st.size()!=0)
	        {
	            return false;
	        }
	        else
	        {
	            return true;
	        }
	    }
	

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		System.out.println(isValid(s));
		
		sc.close();
		
	}

}
