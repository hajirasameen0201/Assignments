package weekly_assignments;

public class Weekly_Assignment_30Oct2026_VowelsConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str ="Programming";
		int vowCount=0;
		int consCount=0;
		
		str=str.toLowerCase();
		
		for(int i=0;i<=str.length()-1;i++)
		{
			char ch = str.charAt(i);
			if(ch >='a' && ch <='z')
			{
				if(ch =='a' ||ch =='e'||ch =='i'||ch =='o'||ch =='u')
					vowCount++;
				else
					consCount++;
			}
		}
		System.out.println("Number of Vowels = "+vowCount);
		System.out.println("Number of Consonants = "+consCount);
	}
		
}
