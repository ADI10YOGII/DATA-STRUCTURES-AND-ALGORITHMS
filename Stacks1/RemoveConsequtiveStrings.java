package leet.Stacks;
import java.util.*;
public class RemoveConsequtiveStrings 
{

	public static void main(String[] args) 
	{
		
		String s="aaaffbcddg";
		int n=s.length();
		
		Stack<Character> st=new Stack<>();
		
		for(int i=0;i<n;i++)
		{
			char ch=s.charAt(i);
			if(st.size()==0||st.peek()!=ch)
			{
				st.push(ch);
			}
			else if(st.peek()==ch)
			{
				if(i==n-1||s.charAt(i)!=s.charAt(i+1))
				   st.pop();
				
			}
		}
		StringBuilder sb=new StringBuilder();
		while(st.size()>0)
		{
		   sb.append(st.pop());
		}
		int m=sb.length();
		for(int i=m-1;i>=0;i--)
		{
			char ch=sb.charAt(i);
			System.out.print(ch);
			
		}

	}

}
