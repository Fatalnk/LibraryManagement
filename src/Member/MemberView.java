package Member;

import java.util.List;

import Rental.RentalDTO;

public class MemberView {

	public static void print(List<MemberDTO> memlist) {
		print("회원 정보");
		for(MemberDTO mem : memlist ) {
			print(mem);
		}
		
	}

	static void print(MemberDTO mem) {
		System.out.println(mem);
		
	}

	public static void print(String message) {
		// TODO Auto-generated method stub
		System.out.println(message);
	}

	public static void IRequest(String message) {
		// TODO Auto-generated method stub
		System.out.println(message);
	}

	public static void print(RentalDTO mem) {
		// TODO Auto-generated method stub
		System.out.println(mem);
	}

}
