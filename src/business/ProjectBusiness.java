package business;

import model.Employee;
import model.Project;

import java.util.Scanner;

public class ProjectBusiness {
    private static final Project[] projects = new Project[99];
    private static int currentIndex = 0 ;
    private static final Employee[] employees = {
            new Employee(1,"Nguyễn Văn A"),
            new Employee(2 , "Nguyễn Văn B"),
            new Employee(3, "Nguyễn Văn C"),
            new Employee(4,"Nguyễn Văn D"),
            new Employee(5, "Nguyễn Văn E")
    };


    public static void addProject(Scanner scanner) {
        Project newProject = new Project();
        newProject.inputData(scanner,projects,employees);
        projects[currentIndex++] = newProject;
        System.out.println("Thêm mới dự án thành công");
    }

    public static void displayListProject() {
        if(currentIndex == 0){
            System.out.println("Danh saách dự án rỗng");
            return ;
        }
        System.out.println("================Danh sách dự án===============");
        for(int i = 0 ; i < currentIndex ; i++){
            System.out.println(projects[i].toString());
        }
    }

    public static void updateProjectName(Scanner scanner) {
        if(currentIndex == 0){
            System.out.println("Danh sách dự án đang trống");
        }
        System.out.println("Nhập vaào id project muốn cập nhật");
        String id = scanner.nextLine();
        Project project = new Project();
        boolean idExisted = project.checkIdProjectExisted(id ,projects);
        if(idExisted){
            for(Project p : projects){
                if(p.getId().equals(id)){
                    p.updateProjectName(scanner,projects);
                    System.out.println("Cập nhật thành công");
                    break;
                }
            }
        }else {
            System.out.println("Id project không tồn tại");
        }
    }

    public static void deleteProject(Scanner scanner){
        System.out.println("Nhập vào id project muốn xóa : ");
        String id = scanner.nextLine();
        Project project = new Project();
        boolean idExisted = project.checkIdProjectExisted(id ,projects);

        if(idExisted){
            int  index = - 1 ;
            for(int i = 0 ; i < currentIndex ; i++){
                if(projects[i].getId().equals(id)){
                    index = i ;
                    break;
                }
            }
            for(int  i = index ; i < currentIndex -1 ; i++){
                projects[i] = projects[i+1];
            }
            projects[currentIndex-1] = null ;
            currentIndex--;
            System.out.println("Xóa thành công");
        }else {
            System.out.println("Project id ko tồn tại");
        }

    }
}
