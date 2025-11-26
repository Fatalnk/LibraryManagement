package Member;

import java.util.Scanner;

import util.ControllerInter;

public class MemberController implements ControllerInter {
	Scanner sc = new Scanner(System.in);
	MemberService memservice = new MemberService();
	int oneoff = 0;

	public void executer(int oneoff) {
		if (oneoff == 4) {
			register();
			this.oneoff = 1;
		}
	}

	public void execute(Scanner sc) {
		boolean isStop = false;
		this.sc = sc;
		ControllerInter control = null;
		if (oneoff != 1) {
			while (!isStop) {
				System.out.println("1.회원 조회 2.회원 검색(이름) 3.회원 검색(고유 번호) 4.회원 생성 5.회원 정보 수정 6.회원 삭제 99.나가기");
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
					register();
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

	private void selectAll() {
		MemberView.print(memservice.selectAll());

	}

	private void selectName() {
		// TODO Auto-generated method stub
		MemberView.IRequest("검색할 회원명>>");
		String mname = sc.next();
		MemberDTO mem = memservice.selectByName(mname);
		MemberView.print(mem);
	}

	private void selectId() {
		// TODO Auto-generated method stub
		MemberView.IRequest("검색할 회원번호>>");
		int mId = sc.nextInt();
		MemberDTO mem = memservice.selectById(mId);
		MemberView.print(mem);
	}

	private void register() {
		MemberDTO mem = k_insert();
		String message = memservice.insertService(mem);
		MemberView.print(message);
	}

	private MemberDTO k_insert() {
		MemberDTO member = new MemberDTO();
		MemberView.IRequest("이름(아이디)>>");
		String mname = sc.next();
		MemberView.IRequest("비밀번호>>");
		String password = sc.next();
		MemberView.IRequest("연락처>>");
		String phone = sc.next();

		member.setMember_name(mname);
		member.setPassword(password);
		member.setPhone(phone);
		// registration_date와 member_id는 DB에서 자동 생성됨

		return member;
	}

	private void update() {
		MemberView.IRequest("수정할 회원명>>");
		String mname = sc.next();
		MemberView.IRequest("수정할 회원의 번호>>");
		int mId = sc.nextInt();
		selectNameandId(mname, mId);
		MemberView.IRequest("교체할 회원 이름>>");
		String cmname = sc.next();
		MemberView.IRequest("교체할 비밀번호>>");
		String cpass = sc.next();
		MemberView.IRequest("교체할 연락처>>");
		String cphone = sc.next();

		String mem = memservice.update(mname, mId, cmname, cpass, cphone);
		if (mem != null) {
			MemberView.print("변경 후>>" + mem);
		} else {
			System.out.println("변경 실패");
		}

	}

	private void selectNameandId(String mname, int mId) {
		MemberDTO mem = memservice.selectNameandId(mname, mId);
		MemberView.print(mem);
	}

	private void delete() {
		MemberView.IRequest("삭제할 회원 이름>>");
		String mname = sc.next();
		MemberView.IRequest("삭제할 회원 번호");
		int mId = sc.nextInt();
		String mem = memservice.delete(mname, mId);
		MemberView.print(mem);

	}

}
