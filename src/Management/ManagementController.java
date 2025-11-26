package Management;

import java.util.Scanner;

import Book.BookController;
import Category.CategoryController;
import Category.CategoryService;
import Member.MemberController;
import Rental.RentalController;
import first.ProjectController;
import util.ControllerInter;

public class ManagementController implements ControllerInter {
	Scanner sc;

	@Override
	public void execute(Scanner sc) {
		boolean isStop = false;
		this.sc = sc;
		ControllerInter control = null;
		if (isStop != true) {
			while (!isStop) {
				System.out.println("1. 장르(Category) 관리");
				System.out.println("2. 책(Book) 관리");
				System.out.println("3. 회원(Member) 관리");
				System.out.println("4. 대여(Rental) 관리");
				System.out.println("99. 나가기");
				int job = sc.nextInt();
				switch (job) {
				case 1 -> {
					control = new CategoryController();
				}
				case 2 -> {
					control = new BookController();
				}
				case 3 ->{
					control = new MemberController();
				}
				case 4 ->{
					control = new RentalController();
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

	@Override
	public void executer(int i) {
		// TODO Auto-generated method stub

	}

}
