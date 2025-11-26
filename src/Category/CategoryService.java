package Category;

import java.util.List;


public class CategoryService {
	static CategoryDAO cateDAO = new CategoryDAO();
	public static List<CategoryDTO> selectAll() {
		
		return cateDAO.selectAll();
	}
	
	public static String insertService(CategoryDTO cate) {
		// TODO Auto-generated method stub
		return cateDAO.insert(cate);
	}


	public static String update(String bcname, String acname) {
		
		return cateDAO.update(bcname, acname);
	}

	public static String delete(String cname) {
		// TODO Auto-generated method stub
		return cateDAO.delete(cname);
	}

	public static CategoryDTO selectByName(String cname) {
		
		return cateDAO.selectByName(cname);
	}

	


}
