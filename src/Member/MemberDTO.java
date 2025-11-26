package Member;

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
public class MemberDTO {
	@NonNull
	private String member_name;
	@NonNull
	private String password;
	@NonNull
	private String phone;
	@NonNull
	private int member_id;
	@NonNull
	private Date registration_date;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("회원 고유번호: ").append(member_id).append(", 이름(ID): ").append(member_name).append(", 비밀번호: ")
				.append(password).append(", 전화번호: ").append(phone).append(", 가입일: ").append(registration_date);
		return builder.toString();
	}

}
