package BufferedReader;

import java.io.*;

public class BufferedReaderEx {

	public static void main(String[] args) throws Exception {
		FileReader fr = new FileReader("D:\\test.txt");
		BufferedReader br = new BufferedReader(fr);

		int i;
		while ((i = br.read()) != -1) {
			System.out.println((char) i);
		}
		br.close();
		fr.close();

	}

}
