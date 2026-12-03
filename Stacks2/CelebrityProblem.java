package leet.Stacks2;
import java.util.*;

public class CelebrityProblem 
{
	public static int celebrity(int M[][],int n)
	{
    	Stack<Integer> st=new Stack<>();
		for(int i=0;i<n;i++)
		{
			st.push(i);
		}
		while(st.size()>1)
		{
			int v1=st.pop();
			int v2=st.pop();
			
			if(M[v1][v2]==0)
			{
				st.push(v1);
			}
			else
			{
				st.push(v2);
			}
		}
		
		if(st.size()==0)
			return -1;
			
			
		int potential=st.pop();
		for(int j=0;j<n;j++)
		{
		    if(j==potential)
				continue;
			if(M[potential][j]==1)
				return -1;
		}
		
		for(int i=0;i<n;i++)
		{
			if(i==potential)
				continue;
			if(M[i][potential]==0)
				return -1;
		}
		return potential;
	}

	public static void main(String[] args) 
	{
		int mat[][] = {{1, 1, 0},{0, 1, 0},{0, 1, 1}};
		int n=3;
		System.out.println(celebrity(mat,n));
		

	}

}
