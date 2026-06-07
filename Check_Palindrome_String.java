package June5;

import java.util.Scanner;

public class Check_Palindrome_String {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter A String:");
		String str = sc.next();
		String Org_Str=str;
		String rev="";
		int len=str.length();
		for (int i=len-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
            System.out.println("Reversed String is:"+rev);
            
            if(Org_Str.equals(rev))
            {
         	  System.out.println("Given Number Is Palindrome"); 
            }
            else
            {
         	   System.out.println("Given Number Is not A  Palindrome");  
            }
	}

}
