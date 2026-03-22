package Project.Project;

import java.util.LinkedHashSet;

public class HelloWorld {

	public static void main(String[] args) {
		
		String x="Biswaranjan";
		String str=x.toLowerCase();
		LinkedHashSet<Character>set=new LinkedHashSet<>();
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			set.add(ch);
		}
		for(Character C: set)
		{
			int count=0;
		   for(int i=0;i<str.length();i++)
		   {
			if(C==str.charAt(i))
			{
				count++;
			}
		   }
			if(count>1)
			{
			System.out.println("duplicate value: "+	C+" "+ "no.of count is: "+count);
		}

	}
		}

}

