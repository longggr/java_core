package buoi_1;

import java.time.LocalDateTime;

public class Question {
    int id;
    String content;
    CategoryQuestion category;
    TypeQuestion type;
    Account creator;
    LocalDateTime createDate;

    public Question(int id, String content, CategoryQuestion category, TypeQuestion type,
                    Account creator, LocalDateTime createDate) {
        this.id = id;
        this.content = content;
        this.category = category;
        this.type = type;
        this.creator = creator;
        this.createDate = createDate;
    }
}
