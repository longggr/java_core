//package buoi_1;
//
//import java.time.LocalDateTime;
//
//public class Program {
//    public static void main(String[] args) {
//        Department department1 = new Department();
//        department1.id = 1;
//        department1.name = "IT";
//
//        Department department2 = new Department();
//        department2.id = 2;
//        department2.name = "Sale";
//
//        Department department3 = new Department();
//        department3.id = 3;
//        department3.name = "Marketing";
//
//        Position position1 = new Position();
//        position1.id = 1;
//        position1.name = Position.PositionName.DEV;
//
//        Position position2 = new Position();
//        position2.id = 2;
//        position2.name = Position.PositionName.TEST;
//
//        Position position3 = new Position();
//        position3.id = 3;
//        position3.name = Position.PositionName.PM;
//        Account account1 = new Account();
//        account1.id = 1;
//        account1.email = "account1@gmail.com";
//        account1.username = "account1";
//        account1.fullName = "Account One";
//        account1.department = department1;
//        account1.position = position1;
//        account1.createDate = LocalDateTime.now();
//
//        Account account2 = new Account();
//        account2.id = 2;
//        account2.email = "account2@gmail.com";
//        account2.username = "account2";
//        account2.fullName = "Account Two";
//        account2.department = department2;
//        account2.position = position2;
//        account2.createDate = LocalDateTime.now();
//
//        Account account3 = new Account();
//        account3.id = 3;
//        account3.email = "account3@gmail.com";
//        account3.username = "account3";
//        account3.fullName = "Account Three";
//        account3.department = department3;
//        account3.position = position3;
//        account3.createDate = LocalDateTime.now();
//
//        Group group1 = new Group();
//        group1.id = 1;
//        group1.name = "Java Team";
//        group1.creator = account1;
//        group1.createDate = LocalDateTime.now();
//
//        Group group2 = new Group();
//        group2.id = 2;
//        group2.name = "Testing Team";
//        group2.creator = account2;
//        group2.createDate = LocalDateTime.now();
//
//        Group group3 = new Group();
//        group3.id = 3;
//        group3.name = "Marketing Team";
//        group3.creator = account3;
//        group3.createDate = LocalDateTime.now();
//
//        GroupAccount groupAccount1 = new GroupAccount();
//        groupAccount1.group = group1;
//        groupAccount1.account = account1;
//        groupAccount1.joinDate = LocalDateTime.now();
//
//        GroupAccount groupAccount2 = new GroupAccount();
//        groupAccount2.group = group2;
//        groupAccount2.account = account2;
//        groupAccount2.joinDate = LocalDateTime.now();
//
//        GroupAccount groupAccount3 = new GroupAccount();
//        groupAccount3.group = group3;
//        groupAccount3.account = account3;
//        groupAccount3.joinDate = LocalDateTime.now();
//
//        CategoryQuestion category1 = new CategoryQuestion();
//        category1.id = 1;
//        category1.name = "Java";
//
//        CategoryQuestion category2 = new CategoryQuestion();
//        category2.id = 2;
//        category2.name = "SQL";
//
//        CategoryQuestion category3 = new CategoryQuestion();
//        category3.id = 3;
//        category3.name = "Testing";
//
//        TypeQuestion type1 = new TypeQuestion(1, "Essay");
//        TypeQuestion type2 = new TypeQuestion(2, "Multiple Choice");
//        TypeQuestion type3 = new TypeQuestion(3, "Short Answer");
//
//        Question question1 = new Question(1, "Java là gì?", category1, type1, account1, LocalDateTime.now());
//        Question question2 = new Question(2, "SQL dùng để làm gì?", category2, type2, account2, LocalDateTime.now());
//        Question question3 = new Question(3, "Testing bao gồm những loại nào?", category3, type3, account3, LocalDateTime.now());
//
//        Answer answer1 = new Answer();
//        answer1.id = 1;
//        answer1.content = "Java là ngôn ngữ lập trình";
//        answer1.question = question1;
//        answer1.correct = true;
//
//        Answer answer2 = new Answer();
//        answer2.id = 2;
//        answer2.content = "SQL quản lý cơ sở dữ liệu";
//        answer2.question = question2;
//        answer2.correct = true;
//
//        Answer answer3 = new Answer();
//        answer3.id = 3;
//        answer3.content = "Unit Test và Integration Test";
//        answer3.question = question3;
//        answer3.correct = true;
//
//        Exam exam1 = new Exam();
//        exam1.id = 1;
//        exam1.code = "JAVA_001";
//        exam1.title = "Java Exam";
//        exam1.category = category1;
//        exam1.duration = 90;
//        exam1.creator = account1;
//        exam1.createDate = LocalDateTime.now();
//
//        Exam exam2 = new Exam();
//        exam2.id = 2;
//        exam2.code = "SQL_001";
//        exam2.title = "SQL Exam";
//        exam2.category = category2;
//        exam2.duration = 60;
//        exam2.creator = account2;
//        exam2.createDate = LocalDateTime.now();
//
//        Exam exam3 = new Exam();
//        exam3.id = 3;
//        exam3.code = "TEST_001";
//        exam3.title = "Testing Exam";
//        exam3.category = category3;
//        exam3.duration = 45;
//        exam3.creator = account3;
//        exam3.createDate = LocalDateTime.now();
//
//        ExamQuestion examQuestion1 = new ExamQuestion();
//        examQuestion1.exam = exam1;
//        examQuestion1.question = question1;
//
//        ExamQuestion examQuestion2 = new ExamQuestion();
//        examQuestion2.exam = exam2;
//        examQuestion2.question = question2;
//
//        ExamQuestion examQuestion3 = new ExamQuestion();
//        examQuestion3.exam = exam3;
//        examQuestion3.question = question3;
//
//        Account accountA1 = new Account();
//        accountA1.group = new Group[]{group1, group2};
//        accountA1.department = department1;
//        accountA1.position = position1;
//        accountA1.fullName = "Nguyen Van A";
//        accountA1.email = "nguyenvana@example.com";
//        accountA1.username = "nguyenvana";
//// câu 1:
//        if (account1.department == null){
//            System.out.println("Nhân viên này chưa có phòng ban");
//        }
//        else {
//            System.out.println("Phòng ban của nhân viên này là: " + account1.department.name);
//        }
//
//        // câu 2:
//        if(accountA1.group == null){
//            System.out.println("Nhân viên này chưa có group");
//        }
//        else {
//            System.out.println("Group của nhân viên này là: ");
//            for (Group group : accountA1.group) {
//                System.out.println("- " + group.name);
//            }
//        }
//    }
//
//}
