package inherit;

public class CSEBooK extends BooK{
    private String[] readers;	
	public CSEBooK(String[] readers,String isbn, String title) {
		super(isbn, title);
		this.readers=readers;
	}

	public void readBook() {
		for (int i = 0; i < readers.length; i++) {
			//readers = readers[i];
		}
	}
	
}
