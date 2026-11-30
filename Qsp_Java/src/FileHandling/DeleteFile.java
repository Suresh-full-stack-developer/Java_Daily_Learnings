package FileHandling;

import java.io.File;

public class DeleteFile {

	public static void main(String[] args) {

		File f = new File("C:\\Users\\sures\\OneDrive\\Desktop\\Demo.txt\\demo");

		if (f.delete()) {
			System.out.println("File Deleted Successfully");
		} else
			System.out.println("File is not Present");

	}

}
