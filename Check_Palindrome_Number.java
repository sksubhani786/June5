package June5;

import java.util.Scanner;

public class Check_Palindrome_Number {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number:");
		int num = sc.nextInt();
		int rev = 0;
		int Org_Num=num;
		while(num!=0)
		{
			rev=rev*10+num%10;
			num=num/10;
		}
       System.out.println("Reversed number is:" +rev);
       
       if(Org_Num==rev)
       {
    	  System.out.println("Given Number Is Palindrome"); 
       }
       else
       {
    	   System.out.println("Given Number Is not A  Palindrome");  
       }
	}

}
