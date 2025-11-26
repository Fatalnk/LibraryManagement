package Rental;

import java.sql.Date;
import java.util.Scanner;

import Member.MemberView;
import util.ControllerInter;

public class RentalController implements ControllerInter {
	Scanner sc;
	RentalService renservice = new RentalService();
	int oneoff = 0;

	public void executer(int oneoff) {
		if (oneoff == 4) {

			this.oneoff = 1;
		}
	}

	public void execute(Scanner sc) {
		boolean isStop = false;
		this.sc = sc;
		ControllerInter control = null;
		if (oneoff != 1) {
			while (!isStop) {
				System.out.println(
						"1.대여 목록 조회 2.대여 조회(회원 이름) 3.대여 조회(회원 번호) 4. 대여 조회(회원 이름과 회원 번호) 5.대여 내역 변경  6.대여 내역 삭제 99.나가기");
				System.out.print("선택>>");
				int job = sc.nextInt();
				switch (job) {
				case 1 -> {
					selectAll();
				}
				case 2 -> {
					selectName();
				}
				case 3 -> {
					selectId();
				}
				case 4 -> {
					selectNameandId();
				}
				case 5 -> {
					update();
				}
				case 6 -> {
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

	private void delete() {
		RentalView.IRequest("삭제할 대여번호>> ");
		int rentalId = sc.nextInt();

		int result = renservice.delete(rentalId);

		if (result > 0) {
			RentalView.print("대여 기록 삭제 완료!");
		} else {
			RentalView.print("삭제 실패(해당 대여 번호 없음)");
		}

	}

	private void update() {
		System.out.print("수정할 대여 번호>> ");
        int rentalId = sc.nextInt();

        System.out.print("새로운 반납 예정일 (YYYY-MM-DD)>> ");
        String dueDateStr = sc.next();
        System.out.print("반납일 (YYYY-MM-DD, 미반납 시 NULL)>> ");
        String returnDateStr = sc.next();

        Date dueDate = Date.valueOf(dueDateStr);
        Date returnDate = null;
        if (!returnDateStr.equalsIgnoreCase("NULL")) {
            returnDate = Date.valueOf("미반납");
        }

        int result = renservice.update(rentalId, dueDate, returnDate);
        if (result > 0) {
            System.out.println("대여 기록 수정 완료!");
        } else {
            System.out.println("수정 실패(해당 대여 번호 없음)");
        }
	}

	private void selectNameandId() {
		MemberView.IRequest("검색할 회원명>>");
		String mname = sc.next();
		MemberView.IRequest("검색할 회원번호>>");
		int mId = sc.nextInt();
		RentalDTO mem = renservice.selectNameandId(mname, mId);
		RentalView.print(mem);

	}

	private void selectId() {
		MemberView.IRequest("검색할 회원번호>>");
		int mId = sc.nextInt();
		RentalDTO ren = renservice.selectId(mId);
		RentalView.print(ren);

	}

	private void selectName() {
		MemberView.IRequest("검색할 회원명>>");
		String mname = sc.next();
		RentalDTO ren = renservice.selectName(mname);
		RentalView.print(ren);
	}

	private void selectAll() {
		RentalView.print(renservice.selectAll());

	}
}
