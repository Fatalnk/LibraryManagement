package Category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class CategoryDTO {
	@NonNull
	private String category_name;
	@NonNull
	private int category_id;
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("장르명 : ").append(category_name).append(", 장르 번호= ").append(category_id);
		return builder.toString();
	}
	
	
}
