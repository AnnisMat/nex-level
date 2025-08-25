import java.util.Scanner;

public class StudentStatusChecker {

    // ฟังก์ชันสำหรับตรวจสอบสถานะนักศึกษา
    public static String checkStudentStatus(int creditsCompleted, double gpa, int totalCreditsRequired) {
        String status;

        // ตรวจสอบจำนวนหน่วยกิต
        if (creditsCompleted < totalCreditsRequired) {
            status = "นักเรียนยังไม่สามารถจบการศึกษาได้เนื่องจากยังไม่ครบหน่วยกิตที่ต้องการ";
        } else if (gpa < 2.00) {
            // ตรวจสอบ GPA
            status = "นักเรียนไม่ผ่านเกณฑ์ GPA ที่กำหนด";
        } else {
            // กรณีที่ผ่านทั้งหน่วยกิตและ GPA
            status = "นักเรียนสามารถจบการศึกษาได้";
        }

        return status;
    }

    public static void main(String[] args) {
        // สร้าง Scanner สำหรับรับข้อมูลจากผู้ใช้
        Scanner scanner = new Scanner(System.in);

        // รับข้อมูลหน่วยกิตที่นักศึกษาเรียนจบแล้ว
        System.out.print("กรุณากรอกจำนวนหน่วยกิตที่เรียนจบแล้ว: ");
        int creditsCompleted = scanner.nextInt();

        // รับข้อมูล GPA ของนักศึกษา
        System.out.print("กรุณากรอก GPA ของนักศึกษา: ");
        double gpa = scanner.nextDouble();

        // กำหนดจำนวนหน่วยกิตทั้งหมดที่ต้องเรียนจบ
        int totalCreditsRequired = 120; // ตัวอย่างเป็น 120 หน่วยกิต

        // ตรวจสอบสถานะนักศึกษา
        String status = checkStudentStatus(creditsCompleted, gpa, totalCreditsRequired);

        // แสดงผลลัพธ์
        System.out.println(status);

        // ปิด Scanner
        scanner.close();
    }
}
