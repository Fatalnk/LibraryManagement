package Rental;

import java.sql.Date;
import java.util.List;

import Book.BookDAO;
import lombok.NonNull;

public class RentalService {
	static RentalDAO renDAO = new RentalDAO();
	public static List<RentalDTO> selectAll() {
		return renDAO.selectAll();
	}
	public RentalDTO selectName(String mname) {
		// TODO Auto-generated method stub
		return renDAO.selectName(mname);
	}
	public RentalDTO selectId(int mId) {
		// TODO Auto-generated method stub
		return renDAO.selectId(mId);
	}
	public RentalDTO selectNameandId(String mname, int mId) {
		return renDAO.selectNameandId(mname, mId);
	}
	public int update(int rentalId, Date dueDate2, Date returnDate2) {
        Date dueDate = Date.valueOf("2025-12-31");   
        Date returnDate = Date.valueOf("2025-12-24");  

        return renDAO.update(rentalId, dueDate, returnDate);
    }
	public int delete(int rentalId) {
	    return renDAO.delete(rentalId);
	}
	public static int rentBook(@NonNull int book_id, int memberId) {
		int result = renDAO.rentBook(book_id, memberId);

	    if (result > 0) {
	        BookDAO.removestock(book_id, result);
	    }
	    return result;
	}
	public static int rent(@NonNull int bookid, int memberId) {
		return renDAO.rent(bookid, memberId);
	}
	

}
