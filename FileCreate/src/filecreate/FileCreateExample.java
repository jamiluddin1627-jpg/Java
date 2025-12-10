package filecreate;

import java.io.*;

public class FileCreateExample {

	public static void main(String[] args) {
		File f = null;
		String[] paths;
		try {
			f = new File("c:/test");
			paths = f.list();
			for (String path : paths) {
				System.out.println(path);
			}
		} catch (Exception e) {

		}
	}

}
