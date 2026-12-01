package leet.Stacks;

import java.util.Stack;

public class ValidateStackSequences 
{
	public static boolean validate(int[] pushed,int[] popped)
	{
		Stack<Integer> st=new Stack<>();
		int n=pushed.length;
		
		int j=0;
		
		for(int i=0;i<n;i++)
		{
			st.push(pushed[i]);
			while(st.size()>0 && st.peek()==popped[j])
			{
				st.pop();
				j++;
			}
		}
		return st.isEmpty();
		
	}

	public static void main(String[] args) 
	{
		int push[]= {1,2,3,4,5};
		int pop[]= {4,3,5,1,2};
		
		System.out.println(validate(push,pop));
		// TODO Auto-generated method stub

	}

}
