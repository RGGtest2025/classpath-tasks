package task;

public class StringTask{

public int stringLength(String a)
{
	return a.length(); 
} 

public char[] stringCharacterarray(String a)
{
	return a.toCharArray();
}

public char stringSecondLast(String a)
{
	return a.charAt(a.length()-2);
}  

public int occurrenceNumber(String a,char b)
{
	int count=0;
	for(int i=0;i<a.length();i++)
	{
		if(a.charAt(i)==b)
		{
			count++;
		}
	}
	return count;
}  

public int greatestPosition(String a,char b)
{
	return a.lastIndexOf(b)+1;
}

public String fiveChar(String a){
	return a.substring(a.length()-5,a.length());
}

public String firstThree(String a){
	return a.substring(0,3);
} 

public String replaceThree(String a){
	return "XYZ"+a.substring(3);
} 


public boolean startsEnt(String a){
	return a.startsWith("ent");
} 

public boolean endsLe(String a){
	return a.endsWith("le");
} 

public String lowerCase(String a)
{
	return a.toLowerCase();
} 

public String upperCase(String a)
{
	return a.toUpperCase();
} 

public String reverseString(String a)
{
	String newstr="";
	for(int i=a.length()-1;i>=0;i--)
	{
	newstr+=a.charAt(i);
	}
	return newstr;
	
} 

public String concatMultiple(String a){
	String[] arr=a.split(" ");
	String res="";
	for(int i=0;i<arr.length;i++)
	{
		res+=arr[i];
	}	
	return res;
} 

public String[] encloseString(String a)
{	
	String[] arr=a.split(" ");
	return arr;

}

public String mergeString(String a)
{
	return a.replace(' ','-');
} 

public boolean caseSense(String a,String b)
{
	return a.equals(b);
}

public boolean caseInsense(String a,String b)
{
	return a.equals(b);
} 

public String removeSpace(String a)
{
	return a.trim();
}
}