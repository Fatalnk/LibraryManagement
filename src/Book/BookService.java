package Book;

import java.util.List;


public class BookService {

	static BookDAO bookDAO = new BookDAO();
	public static List<BookDTO> selectAll() {
		
		return bookDAO.selectAll();
	}
	public static BookDTO selectTitle(String title) {
		// TODO Auto-generated method stub
		return bookDAO.selectTitle(title);
	}
	
	public BookDTO insert(BookDTO book) {
		return bookDAO.insert(book);
		
	}
	public int update(BookDTO book) {
		return bookDAO.update(book);
	}
	public int delete(int Id) {
	    return bookDAO.delete(Id);
	}
	public int addStock(int bookId, int amount) {
	    return bookDAO.addStock(bookId, amount);
	}
	public int removestock(int bookId, int amount) {
	    return bookDAO.removestock(bookId, amount);
	}

}
