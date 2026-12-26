package buoi_1;

import java.time.LocalDateTime;
import java.util.Scanner;

public class btvn_2 {
    public static void main(String[] args){
        Account account1 = createAcc();
    }
    public static Account createAcc(){
        Scanner scanner = new Scanner(System.in);
        Account account = new Account();
        System.out.println("");
        System.out.print("Nhập email: ");
        account.email = scanner.nextLine().trim();

        System.out.print("Nhập username: ");
        account.username = scanner.nextLine().trim();

        System.out.print("Nhập họ tên: ");
        account.fullName = scanner.nextLine().trim();
        System.out.print("Dev:1  Test:2  Master:3  PM:4\n");
        System.out.print("Nhập chức vụ: ");
        int tmp = scanner.nextInt();
        switch (tmp){
            case 1:
                account.position = Position.DEV;
                break;
            case 2:
                account.position = Position.TEST;
                break;
            case 3:
                account.position = Position.SCRUM_MASTER;
                break;
            case 4:
                account.position = Position.PM;
                break;
        }
        account.createDate = LocalDateTime.now();
        System.out.println("Đã tạo account:");
        System.out.println("- ID: " + account.id);
        System.out.println("- Email: " + account.email);
        System.out.println("- Username: " + account.username);
        System.out.println("- Họ tên: " + account.fullName);
        System.out.println("- Position: " + account.position.name());
        System.out.println("- Ngày tạo: " + account.createDate);
        return account;
    }
}
