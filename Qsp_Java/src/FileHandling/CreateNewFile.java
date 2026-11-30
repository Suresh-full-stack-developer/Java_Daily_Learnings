package FileHandling;

import java.io.File;
import java.io.IOException;

public class CreateNewFile {
	public static void main(String[] args) throws IOException {
		File f=new File("C:\\Users\\sures\\OneDrive\\Desktop\\Demo.txt\\demo");
		
		if(f.createNewFile()) {
			System.out.println("File is Created");
		}
	}

}
