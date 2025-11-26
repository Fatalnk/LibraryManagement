package Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.DBU;

public class BookDAO {
	public List<BookDTO> selectAll() {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from book";
		List<BookDTO> booklist = new ArrayList<BookDTO>();
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				BookDTO cate = makebook(rs);
				booklist.add(cate);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, rs);
		}

		return booklist;
	}

	

	public BookDTO selectTitle(String title) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from book where title = ?";
		BookDTO book = null;
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, title);
			rs = st.executeQuery();
			while (rs.next()) {
				book = makebook(rs);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, rs);
		}
		return book;
	}

	public BookDTO insert(BookDTO book) {
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "insert into book(title, author, publisher, price, isbn, category_id, publication_year) values(?,?,?,?,?,?,?)";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, book.getTitle());
			st.setString(2, book.getAuthor());
			st.setString(3, book.getPublisher());
			st.setDouble(4, book.getPrice());
			st.setString(5, book.getIsbn());
			st.setInt(6, book.getCategory_id());
			st.setInt(7, book.getPublication_year());
			st.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, null);
		}
		return book;
	}

	public int update(BookDTO book) {
		Connection conn = null;
		PreparedStatement st = null;
		int result = 0;
		String sql = "update book SET title = ?, author = ?, publisher = ?, price = ?, isbn = ?, category_id = ?, publication_year = ? WHERE book_id = ?";

		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, book.getTitle());
			st.setString(2, book.getAuthor());
			st.setString(3, book.getPublisher());
			st.setDouble(4, book.getPrice());
			st.setString(5, book.getIsbn());
			st.setInt(6, book.getCategory_id());
			st.setInt(7, book.getPublication_year());
			st.setInt(8, book.getBook_id());
			result = st.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, null);
		}

		return result;
	}

	public int delete(int Id) {
		Connection conn = null;
		PreparedStatement st = null;
		int result = 0;

		String sql = "delete from book where book_id = ?";

		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setInt(1, Id);

			result = st.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, null);
		}

		return result;
	}

	public int addStock(int bookId, int amount) {
	    Connection conn = null;
	    PreparedStatement st = null;
	    int result = 0;

	    String sql = "UPDATE book SET total_stock = total_stock + ?, available_stock = available_stock + ? WHERE book_id = ?";

	    try {
	        conn = DBU.connect();
	        st = conn.prepareStatement(sql);
	        st.setInt(1, amount);
	        st.setInt(2, amount);
	        st.setInt(3, bookId);

	        result = st.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBU.disconnect(conn, st, null);
	    }

	    return result;
	}

	public static int removestock(int bookId, int amount) {
	    Connection conn = null;
	    PreparedStatement stCheck = null;
	    PreparedStatement st = null;
	    ResultSet rs = null;
	    int result = 0;

	    try {
	        conn = DBU.connect();

	        String checkSql = "select available_stock from book where book_id = ?";
	        stCheck = conn.prepareStatement(checkSql);
	        stCheck.setInt(1, bookId);
	        rs = stCheck.executeQuery();

	        if (rs.next()) {
	            int available = rs.getInt("available_stock");

	            if (available < amount) {
	                // 재고 부족 → 삭제 불가
	                return -1;
	            }
	        }

	        // 2. 재고 감소
	        String updateSql = "update book set total_stock = total_stock - ?, available_stock = available_stock - ? where book_id = ?";
	        st = conn.prepareStatement(updateSql);

	        st.setInt(1, amount);
	        st.setInt(2, amount);
	        st.setInt(3, bookId);

	        result = st.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBU.disconnect(conn, st, rs);
	        DBU.disconnect(null, stCheck, null);
	    }

	    return result;
	}
	private BookDTO makebook(ResultSet rs) throws SQLException {
		BookDTO book = new BookDTO();
		book.setTitle(rs.getString("title"));
		book.setAuthor(rs.getString("author"));
		book.setPublisher(rs.getString("publisher"));
		book.setPrice(rs.getDouble("price"));
		book.setIsbn(rs.getString("isbn"));
		book.setCategory_id(rs.getInt("category_id"));
		book.setPublication_year(rs.getInt("publication_year"));
		book.setBook_id(rs.getInt("book_id"));
		book.setTotal_stock(rs.getInt("total_stock"));
		book.setAvailable_stock(rs.getInt("available_stock"));
		return book;
	}
}
