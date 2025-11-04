import model.*;
import util.ListSortable;

/**
 * Main application class to demonstrate the thesis management system.
 * This class creates sample students, teachers, advisors, and thesis projects,
 * then displays them in sorted order by thesis name.
 * 
 * @author Nguyen
 * @version 1.0
 * @since 2025-11-04
 */
public class Main {
    /**
     * Main entry point of the application.
     * Creates sample data and demonstrates the sorting functionality.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create students
        Student student1 = new Student("Nguyen Van An", "SV001", "nguyenvanan@gmail.com");
        Student student2 = new Student("Tran Thi Binh", "SV002", "tranthibinh@gmail.com");
        Student student3 = new Student("Le Van Cuong", "SV003", "levancuong@gmail.com");
        Student student4 = new Student("Pham Thi Dung", "SV004", "phamthidung@gmail.com");
        Student student5 = new Student("Hoang Van Em", "SV005", "hoangvanem@gmail.com");

        // Create teachers
        Teacher teacher1 = new Teacher("TS. Nguyen Minh Hieu", "GV001", 
                                      "nguyenminhhieu@university.edu.vn", "Tiến sĩ");
        Teacher teacher2 = new Teacher("PGS.TS. Tran Van Khanh", "GV002", 
                                      "tranvankhanh@university.edu.vn", "Phó Giáo sư");
        Teacher teacher3 = new Teacher("TS. Le Thi Lan", "GV003", 
                                      "lethilan@university.edu.vn", "Tiến sĩ");

        // Create external advisors
        Advisor advisor1 = new Advisor("Ong Pham Manh", "phamamnh@techcorp.com", 
                                      "TechCorp Vietnam");
        Advisor advisor2 = new Advisor("Ba Nguyen Thi Nga", "nguyenthinga@fintech.com", 
                                      "FinTech Solutions");

        // Create thesis projects with different combinations
        KLTN<Student, Teacher> thesis1 = new KLTN<>(student1, teacher1, 
            "Xay dung he thong quan ly thu vien so");
        
        KLTN<Student, Advisor> thesis2 = new KLTN<>(student2, advisor1, 
            "Ung dung AI trong nhan dien khuon mat");
        
        KLTN<Student, Teacher> thesis3 = new KLTN<>(student3, teacher2, 
            "Blockchain va ung dung trong chuoi cung ung");
        
        KLTN<Student, Advisor> thesis4 = new KLTN<>(student4, advisor2, 
            "Phat trien ung dung mobile banking");
        
        KLTN<Student, Teacher> thesis5 = new KLTN<>(student5, teacher3, 
            "Machine Learning trong du doan thi truong chung khoan");

        // Create a sortable list of thesis projects
        ListSortable<KLTN<?, ?>> thesisList = new ListSortable<>();

        // Add thesis projects to the list
        thesisList.add(thesis1);
        thesisList.add(thesis2);
        thesisList.add(thesis3);
        thesisList.add(thesis4);
        thesisList.add(thesis5);

        // Print the sorted list
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║     HỆ THỐNG QUẢN LÝ KHÓA LUẬN TỐT NGHIỆP (KLTN)            ║");
        System.out.println("║                  Trường Đại học ABC                          ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        
        thesisList.print();

        // Display detailed information
        System.out.println("\n" + "=".repeat(65));
        System.out.println("           CHI TIẾT THÔNG TIN CÁC THÀNH VIÊN");
        System.out.println("=".repeat(65) + "\n");
        
        System.out.println("SINH VIÊN:");
        System.out.println("  - " + student1);
        System.out.println("  - " + student2);
        System.out.println("  - " + student3);
        System.out.println("  - " + student4);
        System.out.println("  - " + student5);
        
        System.out.println("\nGIẢNG VIÊN HƯỚNG DẪN:");
        System.out.println("  - " + teacher1);
        System.out.println("  - " + teacher2);
        System.out.println("  - " + teacher3);
        
        System.out.println("\nNGƯỜI HƯỚNG DẪN BÊN NGOÀI:");
        System.out.println("  - " + advisor1);
        System.out.println("  - " + advisor2);
        
        System.out.println("\n" + "=".repeat(65) + "\n");
    }
}
