package FileHandling;

import java.io.File;

public class FileCreation {
	public static void main(String[] args) {

		File f = new File("C:\\Users\\sures\\OneDrive\\Desktop\\Demo.txt");
		if(f.mkdir()) {
		System.out.println("File Created");
		}
	}
}
