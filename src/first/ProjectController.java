package first;

import java.util.Scanner;

import Book.*;
import Category.CategoryController;
import Category.CategoryService;
import Category.CategoryView;
import Management.ManagementController;
import Member.*;
import Rental.*;
import util.ControllerInter;

public class ProjectController {
	static boolean loginc = false;
	static String loginn = null;
	static int loginId = 0;
	static boolean adminlog = false;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean isStop = false;
		ControllerInter control = null;
		while (!isStop) {
			System.out.println("1. 장르 조회 2. 책 조회(전체)");
			System.out.println("3. 로그인 4. 회원가입");
			if (loginc == true) {
				System.out.println("5. 로그아웃 6. 대여 신청");
			}
			System.out.println("7. 관리자 로그인");
			if (adminlog == true) {
				System.out.println("8. 관리 메뉴");
			}
			if(adminlog == true) {
				System.out.println("9. 관리자 로그아웃");
			}
			System.out.println("99.exit");
			System.out.print("선택>>");
			int job = sc.nextInt();
			switch (job) {
			case 1 -> {
				CategoryView.print(CategoryService.selectAll());
			}
			case 2 -> {
				BookView.print(BookService.selectAll());
			}
			case 3 -> {
				login();
			}
			case 4 -> {
				control = new MemberController();
				control.executer(4);
			}
			case 5 -> {
				if (loginc) {
					loginc = false;
					loginn = null;
					loginId = 0;
				} else {
					System.out.println("접근 거부");
				}
			}
			case 6 -> {
				if (loginc) {
					rental();
				} else {
					System.out.println("접근 거부");
				}
			}
			case 7 -> {
				adminLogin();
			}
			case 8 -> {
				if (adminlog) {
					control = new ManagementController();
				} else {
					System.out.println("접근 거부");
				}
			}
			case 9->{
				if(adminlog) {
					adminlog = false;
				}else {
					System.out.println("접근 거부");
				}
			}
			case 99 -> {
				isStop = true;
				control = null;
			}
			default -> {
				System.out.println("다시 작업선택");
				control = null;
			}

			}
			if (control != null) {
				control.execute(sc);
			}
		}
		sc.close();
		System.out.println("종료");
	}

	private static void rental() {
		Scanner sc = new Scanner(System.in);

		int memberId = loginId;

		BookView.IRequest("대여할 책 제목 >> ");
		String title = sc.next();

		BookDTO book = BookService.selectTitle(title);
		if (book == null) {
			System.out.println("해당 제목의 책이 존재하지 않습니다.");
			return;
		}
		if (book.getAvailable_stock() <= 0) {
			System.out.println("현재 대여 가능한 재고가 없습니다.");
			return;
		}
		int result = RentalService.rentBook(book.getBook_id(), memberId);
		int rent = RentalService.rent(book.getBook_id(), memberId);
		if (result > 0) {
			System.out.println("대여 완료!");
		} else {
			System.out.println("대여 실패");
		}
	}

	private static void login() {
		MemberDTO member = new MemberDTO();
		Scanner sc = new Scanner(System.in);
		MemberView.IRequest("아이디(이름)>>");
		String mname = sc.next();
		MemberView.IRequest("비밀번호>>");
		String pass = sc.next();
		MemberView.IRequest("회원번호>>");
		int mId = sc.nextInt();
		MemberDTO mem = MemberService.login(mname, pass, mId);
		loginc = true;
		loginn = mname;
		loginId = mId;
	}

	private static void adminLogin() {
		Scanner sc = new Scanner(System.in);
		System.out.print("관리자 아이디 입력: ");
		String adminId = sc.next();
		System.out.print("관리자 비밀번호 입력: ");
		String adminPw = sc.next();

		if (adminId.equals("admin") && adminPw.equals("1234")) {
			System.out.println("관리자 로그인 완료");
			adminlog = true;
		} else {
			System.out.println("잘못된 정보");
		}
	}
}
