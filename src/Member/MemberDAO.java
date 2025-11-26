package Member;

import java.lang.reflect.Member;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Category.CategoryDTO;
import util.DBU;

public class MemberDAO {

	public List<MemberDTO> selectAll() {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from member";
		List<MemberDTO> memlist = new ArrayList<MemberDTO>();
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while(rs.next()) {
				MemberDTO mem = makemember(rs);
				memlist.add(mem);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, rs);
		}
		
		return memlist;
	}

	

	public String insert(MemberDTO mem) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "INSERT INTO member (member_name, password, phone, registration_date) values (?,?,?, SYSDATE)";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, mem.getMember_name());
			st.setString(2, mem.getPassword());
			st.setString(3, mem.getPhone());
			int result = st.executeUpdate();
			message = result + "회원 생성";
		} catch(SQLException e) {
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, null);
		}
		return message;
	}

	public MemberDTO selectByName(String mname) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from member where member_name = ?";
		MemberDTO mem = null;
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, mname);
			rs = st.executeQuery();
			while (rs.next()) {
				mem = makemember(rs);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, rs);
		}
		return mem;
	}

	public MemberDTO selectById(int mId) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from member where member_id = ?";
		MemberDTO mem = null;
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setInt(1, mId);
			rs = st.executeQuery();
			while (rs.next()) {
				mem = makemember(rs);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, rs);
		}
		return mem;
	}

	public String delete(String mname, int mId) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "delete from member where member_name = ? and member_id = ?";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, mname);
			st.setInt(2, mId);
			int result = st.executeUpdate();
			message = result + "건 입력";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, null);
		}
		return message;
	}

	public String update(String mname, int mId, String cmname, String cpass, String cphone) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "update member set member_name = ?, password = ?, phone = ? where member_name = ? and member_id = ?";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, cmname);
			st.setString(2, cpass);		
			st.setString(3, cphone);
			st.setString(4, mname);
			st.setInt(5, mId);
			
			int result = st.executeUpdate();
			message = result + "건 입력";
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, null);
		}
		return message;
	}

	public MemberDTO selectNameandId(String mname, int mId) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		MemberDTO mem = null;
		String sql = "select *  from member where member_name = ? and member_id = ?";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, mname);
			st.setInt(2, mId);
			rs = st.executeQuery();
			while (rs.next()) {
				mem = makemember(rs);
			}
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, null);
		}
		return mem;
	}

	public MemberDTO login(String mname, String pass, int mId) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		MemberDTO mem = null;
		String sql = "select *  from member where member_name = ? and password = ? and member_id = ?";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, mname);
			st.setString(2, pass);
			st.setInt(3, mId);
			rs = st.executeQuery();
			if(rs.next()) {
				mem = makemember(rs);
			}
		}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, rs);
		}
		return mem;
	}
	private MemberDTO makemember(ResultSet rs) throws SQLException {
		MemberDTO mem = new MemberDTO();
		mem.setMember_name(rs.getString("member_name"));
		mem.setPassword(rs.getString("password"));
		mem.setPhone(rs.getString("phone"));
		mem.setMember_id(rs.getInt("member_id"));
		mem.setRegistration_date(rs.getDate("registration_date"));
		return mem;
	}
}
