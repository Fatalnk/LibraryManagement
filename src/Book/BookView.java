package Book;

import java.util.List;


public class BookView {
	public static void IRequest(String message) {
		System.out.println(message);
	}
	
	public static void print(String message) {
		// TODO Auto-generated method stub
		System.out.println(message);
	}
	
	public static void print(BookDTO cate) {
		// TODO Auto-generated method stub
		System.out.println(cate);
	}

	public static void print(List<BookDTO> booklist) {
		print("책 정보");
		for(BookDTO book:booklist) {
			print(book);
		}
		
	}

}
