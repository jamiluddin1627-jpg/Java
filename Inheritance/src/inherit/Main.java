package inherit;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  String[] readers = {"187564","23086"};
  BooK book = new CSEBooK(readers,"A1235","Theory");
  book.readBook();
  BooK book2 = new BooK("A1234","Programming");
  book2.readBook();
  book2 = book;
  System.out.println(readers);
	}
}

