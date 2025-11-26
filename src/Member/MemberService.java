package Member;

import java.util.List;

public class MemberService {
	static MemberDAO memDAO = new MemberDAO();
	public static List<MemberDTO> selectAll() {
		
		return memDAO.selectAll();
	}
	public static String insertService(MemberDTO mem) {
		
		return memDAO.insert(mem);
	}
	public static MemberDTO selectByName(String mname) {
		
		return memDAO.selectByName(mname);
	}
	public static MemberDTO selectById(int mId) {
		// TODO Auto-generated method stub
		return memDAO.selectById(mId);
	}
	public String delete(String mname, int mId) {
		// TODO Auto-generated method stub
		return memDAO.delete(mname, mId);
	}
	public String update(String mname, int mId, String cmname, String cpass, String cphone) {
		// TODO Auto-generated method stub
		return memDAO.update(mname, mId, cmname, cpass, cphone);
	}
	public MemberDTO selectNameandId(String mname, int mId) {
		// TODO Auto-generated method stub
		return memDAO.selectNameandId(mname, mId);
	}
	public static MemberDTO login(String mname, String pass, int mId) {
		
		return memDAO.login(mname, pass, mId);
	}
	
	
}
