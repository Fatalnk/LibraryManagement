package Category;

import java.util.Scanner;
import util.ControllerInter;

public class CategoryController implements ControllerInter {
	Scanner sc;
	CategoryService cateservice = new CategoryService();
	int oneoff = 0;

	

	@Override
	public void execute(Scanner sc) {
		boolean isStop = false;
		this.sc = sc;
		ControllerInter control = null;
		if (oneoff != 1) {
			while (!isStop) {
				System.out.println("1.장르 조회 2.장르 검색(존재 여부 확인용) 3.장르 추가 4.장르명 수정 5.장르 삭제 99.나가기");
				System.out.print("선택>>");
				int job = sc.nextInt();
				switch (job) {
				case 1 -> {
					selectAll();
				}
				case 2 -> {
					selectByName();
				}
				case 3 -> {
					insert();
				}
				case 4 -> {
					update();
				}
				case 5 -> {
					delete();
				}
				case 99 -> {
					isStop = true;
					control = null;
				}
				default -> {
					System.out.println("잘못된 선택");
					control = null;
				}
				}
				if (control != null) {
					control.execute(sc);
				}
			}
		}
	}

	private void selectAll() {
		// TODO Auto-generated method stub
		CategoryView.print(cateservice.selectAll());
	}

	private void selectByName() {
		CategoryView.IRequest("검색할 장르명>>");
		String cname = sc.next();
		CategoryDTO cate = cateservice.selectByName(cname);
		CategoryView.print(cate);

	}

	private void insert() {
		CategoryDTO category = k_insert();
		String message = cateservice.insertService(category);
		CategoryView.print(message);
	}

	private CategoryDTO k_insert() {
		CategoryDTO category = new CategoryDTO();
		CategoryView.IRequest("장르명 입력>>");
		String cname = sc.next();
		category.setCategory_name(cname);
		return category;
	}

	private void update() {
		CategoryView.IRequest("수정할 장르명>>");
		String bcname = sc.next();
		CategoryView.IRequest("변경할 장르명>>");
		String acname = sc.next();
		String cate = cateservice.update(bcname, acname);
		if (cate != null) {
			CategoryView.print("변경 후>>" + cate);
		} else {
			System.out.println("변경 실패");
		}

	}

	private void delete() {
		CategoryView.IRequest("삭제할 장르명>>");
		String cname = sc.next();
		String cate = cateservice.delete(cname);
		CategoryView.print(cate);
	}
	public void executer(int oneoff) {
	}
}
