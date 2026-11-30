package FileHandling;

import java.io.File;

public class CheckFile {

	public static void main(String[] args) {
		
		File f=new File("C:\\Users\\sures\\OneDrive\\Desktop\\Demo.txt\\demo");
		
		if(f.exists()) {
			System.out.println("File is Present");
		}
		else {
			System.out.println("File is not Present ");
		}

	}

}
