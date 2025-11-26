package Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import lombok.NonNull;
import util.DBU;

public class CategoryDAO {
	public List<CategoryDTO> selectAll(){
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from category";
		List<CategoryDTO> catelist = new ArrayList<CategoryDTO>();
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while(rs.next()) {
				CategoryDTO cate = makecategory(rs);
				catelist.add(cate);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, rs);
		}
		
		return catelist;
	}
	public CategoryDTO selectByName(String cname) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "select * from category where category_name = ?";
		CategoryDTO cate = null;
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, cname);
			rs = st.executeQuery();
			while (rs.next()) {
				cate = makecategory(rs);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, rs);
		}
		return cate;
	}
	public String insert(CategoryDTO category) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "insert into category(category_name) values(?)";
		
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, category.getCategory_name());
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

	public String update(String bcname, String acname) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "update category set category_name = ? where category_name = ? ";
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, acname);
			st.setString(2, bcname);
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
	public String delete(String cname) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "delete from category where category_name = ? ";
		
		
		try {
			conn = DBU.connect();
			st = conn.prepareStatement(sql);
			st.setString(1, cname);
			int result = st.executeUpdate();
			message = result + "건 삭제";
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DBU.disconnect(conn, st, null);
		}
		
		
		return message;
	}
	
	private CategoryDTO makecategory(ResultSet rs) throws SQLException {
		CategoryDTO cate = new CategoryDTO();
		cate.setCategory_name(rs.getString("category_name"));
		cate.setCategory_id(rs.getInt("category_id"));
		return cate;
		
	}
}