package model;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

public class Project {
    private String id ;
    private String projectName;
    private Employee[] employees ;


    public Project() {
    }

    public Project(String id, String projectName, Employee[] employees) {
        this.id = id;
        this.projectName = projectName;
        this.employees = employees;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public void inputData(Scanner scanner,Project[] projects,Employee[] employees){
        getIdProject(scanner, projects);
        getProjectName(scanner, projects);
        getArrayEmployee(scanner,employees);
    }

    public void updateProjectName(Scanner scanner , Project[] projects ){
        do {
            System.out.println("Nhập vào tên mới của dự án : ");
            String newProjectName = scanner.nextLine();
            if(newProjectName.equalsIgnoreCase(this.projectName)){
                System.out.println("Tên đã trùng với dự án đang cập nhật");
            }else {
                boolean isExist = false;
                for (Project project : projects) {
                    if(project == null ){
                        break;
                    }
                    if (project.getProjectName().equalsIgnoreCase(newProjectName) ){
                        isExist = true;
                        break;
                    }
                }
                if (!isExist){
                    this.projectName = newProjectName;
                    System.out.println("Cập nhật thành công");
                    break;
                }
                System.out.println("Tên dự án đã tồn tại");
            }

        }while(true);

    }

    private static void getArrayEmployee(Scanner scanner, Employee[] employees) {
        Employee[] listEmployee;
        int numberEmployees ;
        do {
            try {
                System.out.println("Nhập số lượng nhân viên tham gia dự án : ");
                numberEmployees = Integer.parseInt(scanner.nextLine());
                break;
            }catch (NumberFormatException e){
                System.out.println("Vui lòng nhập vào chứ số");
            }

        }while(true);
        listEmployee = new Employee[numberEmployees];
        for(int i = 1 ; i <= numberEmployees ; i++){
            do {
                System.out.println("Nhập id của nhân viên thứ : " + i);
                long id = Long.parseLong(scanner.nextLine());
                boolean isExist = false;
                for (Employee employee : employees) {
                    if (employee.getId() == id) {
                        listEmployee[i - 1] = employee;
                        isExist = true;
                        break;
                    }
                }
                if (isExist){
                    break;
                }else {
                    System.out.println("Id nhân viên không tồn tại");
                }
            }while (true);
        }
    }

    private void getProjectName(Scanner scanner, Project[] projects) {
        do {
            System.out.println("Nhập vào tên project : ");
            this.projectName = scanner.nextLine();
            if(this.projectName.isEmpty()){
                System.out.println("Vui lòng không để trống tên project");
            }else if(checkProjectNameExisted(this.projectName, projects)){
                System.out.println("Project name đã tồn tại ");
            }else {
                break;
            }
        }while(true);
    }

    private void getIdProject(Scanner scanner, Project[] projects) {
        do {
            System.out.println("Nhập vào Id project (Pxxxx) : ");
            this.id = scanner.nextLine();
            if(this.id.matches("^P[a-zA-Z0-9]{4}$")){
                 if(checkIdProjectExisted(this.id, projects)){
                    System.out.println("ID project đã tồn tại");
                }else {
                     break;
                 }

            }else if(this.id.isEmpty()) {
                System.out.println("Vui lòng ko để trống");
            }else {
                System.out.println("Vui lòng nhập đúng định dạng Pxxxx");
            }

        }while(true);
    }

    public boolean checkIdProjectExisted(String id , Project[] projects){
        for(Project project : projects){
            if (project == null){
                break;
            }
            if(project.getId().equalsIgnoreCase(id)){
                return true;
            }
        }
        return false;
    }

    private boolean checkProjectNameExisted(String projectName , Project[] projects){
        for(Project project : projects){
            if(project == null){
                break;
            }
            if (project.projectName.equalsIgnoreCase(projectName)){
                return true ;
            }
        }
        return false;
    }

}
