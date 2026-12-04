package weekly_assignments;

public class Weekly_Assignment_30Oct2026_ReplaceCharInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="banana wqoja";
		str=str.toLowerCase();
		String[]wordsList=str.split("");
		String newString="";
		
			for(int i=0;i<=str.length()-1;i++)
			{
				if(wordsList[i].equalsIgnoreCase("a"))
				{
					wordsList[i]="o";
				}
				newString=newString+wordsList[i];
			}
		System.out.println("The new String after replacing is : "+newString);
	}

}
