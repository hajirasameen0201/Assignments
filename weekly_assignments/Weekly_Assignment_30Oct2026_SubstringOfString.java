package weekly_assignments;

public class Weekly_Assignment_30Oct2026_SubstringOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="ABC";
	
		String subString="";

		int n=str.length();
		
		for (int i = 0; i < n; i++)
		{
			for (int j = i + 1; j <= n; j++)
			{
				System.out.println(str.substring(i, j));
			}	
		}	
	}

}
