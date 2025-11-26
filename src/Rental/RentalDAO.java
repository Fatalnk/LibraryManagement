package Rental;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Member.MemberDTO;
import lombok.NonNull;
import util.DBU;

public class RentalDAO {

	public List<RentalDTO> selectAll() {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from rental";
		List<RentalDTO> renlist = new ArrayList<RentalDTO>();
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {
				RentalDTO ren = makerental(rs);
				renlist.add(ren);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, rs);
		}
		return renlist;
	}

	private RentalDTO makerental(ResultSet rs) throws SQLException {
		RentalDTO ren = new RentalDTO();
		ren.setBook_id(rs.getInt("book_id"));
		ren.setMember_id(rs.getInt("member_id"));
		ren.setRental_date(rs.getDate("rental_date"));
		ren.setDue_date(rs.getDate("due_date"));
		ren.setRental_id(rs.getInt("rental_id"));
		ren.setReturn_date(rs.getDate("return_date"));
		return ren;
	}

	public RentalDTO selectName(String mname) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from rental join member using(member_id) where member_name = ?";
		RentalDTO ren = null;
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, mname);
			rs = st.executeQuery();
			while (rs.next()) {
				ren = makerental(rs);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, rs);
		}
		return ren;
	}

	public RentalDTO selectId(int mId) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from rental join member using(member_id) where member_id = ?";
		RentalDTO ren = null;
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setInt(1, mId);
			rs = st.executeQuery();
			while (rs.next()) {
				ren = makerental(rs);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, rs);
		}
		return ren;
	}

	public RentalDTO selectNameandId(String mname, int mId) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from rental join member using(member_id) where member_name = ? and member_id = ?";
		RentalDTO ren = null;
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, mname);
			st.setInt(2, mId);
			rs = st.executeQuery();
			while (rs.next()) {
				ren = makerental(rs);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, rs);
		}
		return ren;
	}

	public int update(int rentalId, Date dueDate, Date returnDate) {
        int result = 0;
        String sql = "UPDATE rental SET due_date = ?, return_date = ? WHERE rental_id = ?";
        try (Connection conn = DBU.connect();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setDate(1, dueDate);
            st.setDate(2, returnDate);
            st.setInt(3, rentalId);

            result = st.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

	public int delete(int rentalId) {
		Connection conn = null;
		PreparedStatement st = null;
		int result = 0;

		String sql = "delete from rental where rental_id = ?";

		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setInt(1, rentalId);

			result = st.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, null);
		}

		return result;
	}

	public int rentBook(@NonNull int book_id, int memberId) {
		Connection conn = null;
		PreparedStatement st = null;
		int result = 0;
		String sql = "update book set available_stock = available_stock - 1 where book_id = ?";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setInt(1, book_id);

			result = st.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, null);
		}
		return result;
	}

	public int rent(@NonNull int bookid, int memberId) {
		Connection conn = null;
		PreparedStatement st = null;
		int result = 0;
		String sql = "insert into rental (book_id, member_id, rental_date, due_date, return_date) values (?, ?, SYSDATE, SYSDATE + 7, NULL)";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setInt(1, bookid);
	        st.setInt(2, memberId);

			result = st.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBU.disconnect(conn, st, null);
		}
		return result;
	}
}
