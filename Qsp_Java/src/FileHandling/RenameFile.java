package FileHandling;

import java.io.File;

public class RenameFile {

	public static void main(String[] args) {


		File oldname = new File("C:\\Users\\sures\\OneDrive\\Desktop\\Demo.txt\\demo");

		File newname = new File("C:\\Users\\sures\\OneDrive\\Desktop\\Demo.txt\\test.txt");

		if (oldname.renameTo(newname)) {
			System.out.println("File Renamed Successfully");
		} else
			System.out.println("File is not Present");
	}

}
