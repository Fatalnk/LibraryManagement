package Book;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookDTO {
	@NonNull
	private String title;
	@NonNull
	private String author;
	@NonNull
	private String publisher;
	@NonNull
	private double price;
	@NonNull
	private String isbn;
	@NonNull
	private int category_id;
	@NonNull
	private int publication_year;
	@NonNull
	private int book_id;
	@NonNull
	private int total_stock;
	@NonNull
	private int available_stock;

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("책 등록번호: ").append(book_id).append(", 제목: ").append(title).append(", 저자: ").append(author)
				.append(", 출판사: ").append(publisher).append(", 출간년도: ").append(publication_year).append(", ISBN: ")
				.append(isbn).append(", 장르 ID: ").append(category_id).append(", 가격: ").append(price).append("원")
				.append(", 총 재고: ").append(total_stock).append(", 대여 가능 재고: ").append(available_stock);
		return builder.toString();
	}

}
