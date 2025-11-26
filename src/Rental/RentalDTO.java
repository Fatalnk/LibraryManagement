package Rental;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RentalDTO {
	@NonNull
	private int book_id;
	@NonNull
	private int member_id;
	@NonNull
	private Date rental_date;
	@NonNull
	private Date due_date;
	@NonNull
	private int rental_id;
	private Date return_date;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("대여 ID: ").append(rental_id).append(", 책 ID: ").append(book_id).append(", 회원 ID: ")
				.append(member_id).append(", 대여일: ").append(rental_date).append(", 마감일: ").append(due_date)
				.append(", 반납일: ").append(return_date == null ? "미반납" : return_date);
		return builder.toString();
	}
}
