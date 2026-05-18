package presentation;

import business.ProjectBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("""
                    =======================MENU==================
                    1. Thêm mới project
                    2. Hiển thị danh sách project
                    3. Xóa project
                    4. Cập nhật tên project
                    5. Thoát
                    Nhập lựa chọn của bạn : 
                    """);
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice){
                case 1 : {
                    ProjectBusiness.addProject(scanner);
                    break;
                }
                case 2 : {
                    ProjectBusiness.displayListProject();
                    break;
                }
                case 3 : {
                    ProjectBusiness.deleteProject(scanner);
                    break;
                }
                case 4 : {
                    ProjectBusiness.updateProjectName(scanner);
                    break;
                }
                case 5 :{
                    System.out.println("Tạm biệt !!!");
                    System.exit(0);
                    break;
                }
                default : {
                    System.out.println("Lựa chọn không đúng! ");
                    break;
                }
            }
        }while(true);
    }
}
