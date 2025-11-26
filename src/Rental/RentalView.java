package Rental;

import java.util.List;

public class RentalView {

	public static void print(List<RentalDTO> renlist) {
		print("회원 정보");
		for(RentalDTO ren : renlist) {
			print(ren);
		}
	}

	public static void print(String message) {
		System.out.println(message);
		
	}

	static void print(RentalDTO ren) {
		System.out.println(ren);
		
	}
	public static void IRequest(String message) {
		System.out.println(message);
	}
	
}
