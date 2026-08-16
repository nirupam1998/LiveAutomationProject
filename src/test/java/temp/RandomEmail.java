package temp;

import java.util.Date;

public class RandomEmail {

	public static void main(String[] args) 
	{
		Date date = new Date();
		
		String currentDate = date.toString();
	//	currentDate = currentDate.replaceAll("\\s", "");
	//	currentDate = currentDate.replaceAll(":", "");
		
		System.out.println(currentDate);

	}

}
