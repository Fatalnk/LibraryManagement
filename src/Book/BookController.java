package Book;

import java.util.Scanner;
import Category.CategoryService;
import Category.CategoryView;
import util.ControllerInter;

public class BookController implements ControllerInter {
	Scanner sc;
	BookService bookservice = new BookService();
	int oneoff = 0;

	@Override
	public void execute(Scanner sc) {
		boolean isStop = false;
		this.sc = sc;
		ControllerInter control = null;
		if (oneoff != 1) {
			while (!isStop) {
				System.out.println("1.책 조회 2.책 검색 3.책 추가 4.책 정보 수정 5.책 삭제 99.나가기");
				System.out.println("6.책 재고 증가 7.책 재고 감소");
				System.out.print("선택>>");
				int job = sc.nextInt();
				switch (job) {
				case 1 -> {
					selectAll();
				}
				case 2 -> {
					selectTitle();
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
				case 6 -> {
					addstock();
				}
				case 7 -> {
					removestock();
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
		BookView.print(bookservice.selectAll());
	}

	private void selectTitle() {
		BookView.IRequest("검색할 책 제목>>");
		String title = sc.next();
		BookDTO book = bookservice.selectTitle(title);
		BookView.print(book);
	}

	private void insert() {
		BookDTO book = b_insert();
		bookservice.insert(book);
		BookView.print(book);
	}

	private BookDTO b_insert() {
		BookDTO book = new BookDTO();
		BookView.IRequest("추가할 책 제목>>");
		String title = sc.next();
		BookView.IRequest("추가할 책 저자>>");
		String author = sc.next();
		BookView.IRequest("추가할 책 출판사>>");
		String publisher = sc.next();
		BookView.IRequest("추가할 책 가격>>");
		double price = sc.nextDouble();
		BookView.IRequest("추가할 책 ISBN>>");
		String isbn = sc.next();
		CategoryView.print(CategoryService.selectAll());
		BookView.IRequest("추가할 책 장르 번호>>");
		int cId = sc.nextInt();
		BookView.IRequest("추가할 책 출간년도>>");
		int pdate = sc.nextInt();
		book.setTitle(title);
		book.setAuthor(author);
		book.setPublisher(publisher);
		book.setPrice(price);
		book.setIsbn(isbn);
		book.setCategory_id(cId);
		book.setPublication_year(pdate);
		return book;
	}

	private void update() {
		BookDTO book = b_update();
		int result = bookservice.update(book);

		if (result > 0) {
			BookView.print("수정 완료");
		} else {
			BookView.print("수정 실패");
		}
	}

	private BookDTO b_update() {
		BookDTO book = new BookDTO();
		BookView.IRequest("수정할 책 ID>>");
		int id = sc.nextInt();
		BookView.IRequest("새 제목>>");
		String title = sc.next();
		BookView.IRequest("새 저자>>");
		String author = sc.next();
		BookView.IRequest("새 출판사>>");
		String publisher = sc.next();
		BookView.IRequest("새 가격>>");
		int price = sc.nextInt();
		BookView.IRequest("새 ISBN>>");
		String isbn = sc.next();
		CategoryView.print(CategoryService.selectAll());
		BookView.IRequest("새 장르번호>>");
		int cId = sc.nextInt();
		BookView.IRequest("새 출간년도>>");
		int pdate = sc.nextInt();

		book.setBook_id(id);
		book.setTitle(title);
		book.setAuthor(author);
		book.setPublisher(publisher);
		book.setPrice(price);
		book.setIsbn(isbn);
		book.setCategory_id(cId);
		book.setPublication_year(pdate);

		return book;
	}

	private void delete() {
		BookView.IRequest("삭제할 책 ID>> ");
		int id = sc.nextInt();

		int result = bookservice.delete(id);
		if (result > 0) {
			BookView.print("삭제 완료!");
		} else {
			BookView.print("삭제 실패 또는 해당 ID 없음");
		}
	}

	private void addstock() {
		BookView.IRequest("재고를 추가할 책 ID>> ");
		int id = sc.nextInt();

		BookView.IRequest("추가할 수량>> ");
		int amount = sc.nextInt();

		int result = bookservice.addStock(id, amount);

		if (result > 0)
			BookView.print("재고 추가 완료!");
		else
			BookView.print("재고 추가 실패(책 ID 확인)");
	}

	private void removestock() {
		BookView.IRequest("재고를 줄일 책 ID>> ");
		int id = sc.nextInt();

		BookView.IRequest("줄일 수량>> ");
		int amount = sc.nextInt();

		int result = bookservice.removestock(id, amount);

		if (result > 0) {
			BookView.print("재고 감소 완료");
		} else if (result == -1) {
			BookView.print("재고 부족, 대여중인 책 때문에 감소할 수 없음.");
		} else {
			BookView.print("재고 감소 실패(책 ID 확인)");
		}
	}

	public void executer(int oneoff) {

	}

}
