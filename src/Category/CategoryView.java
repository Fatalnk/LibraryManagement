package Category;

import java.util.List;

public class CategoryView {

	public static void IRequest(String message) {
		System.out.println(message);
	}
	
	static void print(String message) {
		// TODO Auto-generated method stub
		System.out.println(message);
	}
	
	public static void print(CategoryDTO cate) {
		// TODO Auto-generated method stub
		System.out.println(cate);
	}

	public static void print(List<CategoryDTO> catelist) {
		print("장르 정보");
		for(CategoryDTO cate:catelist) {
			print(cate);
		}
		
	}

	
	
}
