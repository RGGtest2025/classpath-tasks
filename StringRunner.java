package runner;

import task.StringTask; 

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.*; 
  
class StringRunner{

static StringTask obj=new StringTask();

public static String getStr()
{
	Scanner g=new Scanner(System.in);
	return g.nextLine().intern();  
}

public static char getChar()
{
	Scanner g=new Scanner(System.in);
	return g.next().charAt(0);  
}

public static boolean stringCheck(String a, int len)
{
	if(a.length()>=len)
	{
		return true;
	}
	else
	{
		return false;
	}
}


 

public static int list(){
	Scanner g=new Scanner(System.in);
	
	System.out.println("Select a task to run:");
	
	System.out.println("1. Find String Length\n2. Convert String to Character Array\n3. Find the Second Last character in a string\n4. Find the character occurrence count\n5. Find the greatest position of a character");
	
	System.out.println("6. Last Five Characters in a String\n7. First Three Characters in a String\n8. Replace first three characters with \"XYZ\"\n9. Check whether string starts with \"ent\"\n10. Check whether string ends with \"le\"");

	System.out.println("11. String to Lowercase change\n12. String to Uppercase Change\n13. Reverse the String\n14. Multiple Strings\n15. Concatenate multiple Strings\n16. String array enclosing\n17. Merge multiple strings\n18. Case Sensitivity\n19. Case In-sensitivity\n20. Remove starting and ending whitespaces");

	int choice=g.nextInt();
	return choice; 
	
} 

//1. String Length
public static void stringLength() throws IOException{

	BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
	System.out.print("Enter a String to find its length: ");
	String input=reader.readLine();
	input=input.intern();
	System.out.println("\nThe length of the string "+input+" is:"+obj.stringLength(input));

}

//2. String Character Array
public static void stringCharacterarray()
{
	
	System.out.print("Enter a string to convert it into character Array: ");
	String input=getStr();
	char[] result=obj.stringCharacterarray(input);
	System.out.println("\nThe String Character array is:"+Arrays.toString(result));

}

//3. String secondlast character
public static void stringSecondLast()
{
	
	System.out.print("Enter a string to find the second last character: ");
	String input=getStr();
	char secondLast=obj.stringSecondLast(input);
	System.out.println("\nThe second last letter in the string "+input+" is \""+secondLast+"\"");
}

//4. Occurrence of a character
public static void occurrenceNumber()
{
	
	System.out.print("Enter a string to find occurrence of a letter: ");
	String inputString=getStr();
	System.out.print("Enter a letter to find the number of its occurrence in the string: ");
	char inputChar=getChar();
	System.out.print("The character \""+inputChar+"\" occurred "+ obj.occurrenceNumber(inputString,inputChar)+" times in the string "+inputString);
}

//5. Find the greatest position of a character
public static void greatestPosition()
{
	
	System.out.print("Enter a string to find out its character's greatest position: ");
	String inputString=getStr();
	System.out.print("Enter a letter to find its greatest position in the string: ");
	char inputChar=getChar();
	System.out.println("The character's greatest position in the string "+inputString+" is "+ obj.greatestPosition(inputString,inputChar));

} 

//6. Last Five Character
public static void fiveChar(){
	System.out.print("Enter the string to find its last 5 characters: ");
	String input=getStr();
	if(stringCheck(input,5)){
	System.out.println("The last five characters in "+input+" are "+obj.fiveChar(input));
	}
	else
	{
		System.out.println("Need at least 5 characters string to complete the task.Try again!");
		fiveChar();
	}
} 

//7. First three
public static void firstThree(){
	System.out.print("Enter the string to find the first three characters: ");
	String input=getStr();
	if(stringCheck(input,3)){
	System.out.println("The first three characters in "+input+" are "+obj.firstThree(input));
	}
	else
	{
		System.out.println("Need at least 3 characters string to complete the task.Try again!");
		firstThree();
	}
} 

//8. Replace first three
public static void replaceThree(){
	System.out.print("Enter the string to replace the first three characters: ");
	String input=getStr();
	if(stringCheck(input,3)){
	System.out.println("The string "+input+" after replacing first three characters is "+obj.replaceThree(input));
	}
	else
	{
		System.out.println("Need at least 3 characters string to complete the task.Try again!");
		replaceThree();
	}
} 


//9. Starts with ent
public static void startsEnt(){
	System.out.print("Enter a string to check its starting characters: ");
	String input=getStr();

	if(stringCheck(input,3)){
	
	

	if(obj.startsEnt(input))
	{
		System.out.println("The string "+input+" starts with ent");
	}
	else
	{
		System.out.println("The string "+input+" does not start with ent");
	}
	}
	else
	{
		System.out.println("Need at least 3 characters string to complete the task.Try again!");
		startsEnt();
	}
} 


//10. Ends with le
public static void endsLe(){
	System.out.print("Enter a string to check its ending characters: ");
	String input=getStr();

	if(stringCheck(input,2)){
	if(obj.endsLe(input))
	{
		System.out.println("The string "+input+" ends with le");
	}
	else
	{
		System.out.println("The string "+input+" does not end with le");
	}
	}
	else
	{
		System.out.println("Need at least 2 characters string to complete the task.Try again!");
		endsLe();
	}

}

//11. To lowercase 
public static void lowerCase(){
	System.out.print("Enter a String to change to lowercase: ");
	String input=getStr();
	System.out.println("The lowercased version of the string "+input+" is "+obj.lowerCase(input));
}

//12. To Uppercase
public static void upperCase(){
	System.out.print("Enter a String to change to uppercase: ");
	String input=getStr();
	System.out.println("The uppercased version of the string "+input+" is "+obj.upperCase(input));
}

//13. Reverse 
public static void reverseString(){
	System.out.print("Enter a String to reverse: ");
	String input=getStr();
	System.out.println("The reversed version of the string "+input+" is "+obj.reverseString(input));
}

//14. Multiple String 
public static void multipleString(){
	System.out.print("Enter a multiple strings: ");
	String input=getStr();
	System.out.println("The multiple strings are "+input);
}

//15. Concatenate Multiple String 
public static void concatMultiple(){
	System.out.print("Enter multiple Strings to concatenate: ");
	String input=getStr();
	System.out.println("The concatenated version of multiple strings is "+obj.concatMultiple(input));
}

//16. Enclose String
public static void encloseString()
{
	System.out.print("Enter multiple strings to enclose in array: ");
	String input=getStr();
	System.out.println("The enclosed string array is :"+ Arrays.toString(obj.encloseString(input)));
}

//17. Merge String
public static void mergeString(){
	System.out.print("Enter multiple strings to merge with \"-\" : ");
	String input=getStr();
	System.out.println("The merged string is :"+ obj.mergeString(input));

} 

//18. Case Sense
public static void caseSense(){
	System.out.println("Enter strings to check case sensitivity  : ");
	System.out.print("Enter string 1: ");
	String input1=getStr();
	System.out.print("Enter string 2: ");
	String input2=getStr();
	if(obj.caseSense(input1,input2))
	{
		System.out.println("The cases sensitivity  of "+input1+" and "+input2+" is true");
	}
	else
	{
		System.out.println("The cases sensitivity  of "+input1+" and "+input2+" is false");
	}

} 

//19. Case In-Sense
public static void caseInsense(){
	System.out.println("Enter strings to check case in-sensitivity  : ");
	System.out.print("Enter string 1: ");
	String input1=getStr();
	System.out.print("Enter string 2: ");
	String input2=getStr();
	if(!obj.caseInsense(input1,input2))
	{
		System.out.println("The cases insensitivity of "+input1+" and "+input2+" is true");
	}
	else
	{
		System.out.println("The cases insensitivity  of "+input1+" and "+input2+" is false");
	}

} 

//20. Remove Space
public static void removeSpace()
{
	System.out.print("Enter strings to remove spaces : ");
	String input=getStr();
	System.out.print("The whitespace removed \""+input+"\" string is \""+obj.removeSpace(input)+"\"");
} 


public static void main(String[] args) throws IOException
{
int choice=0;
System.out.println("--------------------------------------------------------------------------------------");

while((choice=list())>=1 && choice<=20){
System.out.println("--------------------------------------------------------------------------------------");
	switch(choice){
		case 1:
		System.out.println("### Your Choice is to find the String Length");
		stringLength();
		break;

		case 2:
		System.out.println("### Your Choice is to convert the String to char array");
		stringCharacterarray();
		break;
		
		case 3:
		System.out.println("### Your Choice is to find the second last character of the String");
		stringSecondLast();
		break;

		case 4:
		System.out.println("### Your Choice is to find the number of a character occurrence in the String");
		occurrenceNumber();
		break;
		
		case 5:
		System.out.println("### Your Choice is to find the greatest position of the character in the String");
		greatestPosition();
		break;
		
		case 6:
		System.out.println("### Your Choice is to print the last five characters of the String");
		fiveChar();
		break;

		case 7:
		System.out.println("### Your Choice is to print the first three characters of the String");
		firstThree();
		break;

		case 8:
		System.out.println("### Your Choice is to replace the first three characters in the String");
		replaceThree();
		break;

		case 9:
		System.out.println("### Your Choice is to check whether the String starts with \"ent\"");
		startsEnt();
		break;

		case 10:
		System.out.println("### Your Choice is to check whether the String ends with \"le\"");
		endsLe();
		break;

		case 11:
		System.out.println("### Your Choice is to make the String to lowercase");
		lowerCase();
		break;

		case 12:
		System.out.println("### Your Choice is to make the String to uppercase");
		upperCase();
		break;

		case 13:
		System.out.println("### Your Choice is to reverse the String");
		reverseString();
		break;

		case 14:
		System.out.println("### Your Choice is to accept multiple Strings");
		multipleString();
		break;

		case 15:
		System.out.println("### Your Choice is to conctenate multiple Strings");
		concatMultiple();
		break;
		
		case 16:
		System.out.println("### Your Choice is to enclose multiple Strings into String array");
		encloseString();
		break;

		case 17:
		System.out.println("### Your Choice is to merge multiple Strings with \"-\"");
		mergeString();
		break;
		
		case 18:
		System.out.println("### Your Choice is to check the case sensitivity");
		caseSense();
		break;

		case 19:
		System.out.println("### Your Choice is to check the case in-sensitivity");
		caseInsense();
		break;

		case 20:
		System.out.println("### Your Choice is to remove leading and ending whitespaces");
		removeSpace();
		break;
		
	} 
System.out.println("--------------------------------------------------------------------------------------");

}
System.out.println("Thank you for doing tasks!");
}
} 