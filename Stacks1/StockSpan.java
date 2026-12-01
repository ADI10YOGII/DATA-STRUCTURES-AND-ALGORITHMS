package leet.Stacks;
import java.util.*;

public class StockSpan 
{
	public static ArrayList<Integer> calculatespan(int[] arr,int n)
	{
        ArrayList<Integer> ans=new ArrayList<>();
		Stack<Integer> st=new Stack<>();
		st.push(0);//indices
		ans.add(1);
		
		for(int i=1;i<n;i++)
		{
			while(st.size()>0&&arr[st.peek()]<=arr[i])
			{
				st.pop();
			}
			if(st.size()==0)	
			{
				ans.add(i+1);
			}
			else
			{
				ans.add(i-st.peek());
			
			}
			st.push(i);
		}
		return ans;
	}

	public static void main(String[] args) 
	{
		int[] arr= {100,80,60,70,60,75,85};
		int n=arr.length;
		System.out.println(calculatespan(arr,n));
		
		

	}

}
