package weekly_assignments;

public class Weekly_Assignment_30Oct2026_LongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Java programming is interesting";
		String[]wordsList=str.split(" ");
		String longest="";
		for(String word:wordsList)
		{
			if(word.length()>longest.length())
			{
				longest=word;
			}
		}
		System.out.println("The longest word in the sentence is : " + longest);

	}

}
