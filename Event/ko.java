import java.util.Scanner;

public class ko {
    
    // ฟังก์ชันสำหรับตรวจสอบสถานะนักศึกษา
    public static String checkStudentStatus(int creditsCompleted, double gpa, int totalCreditsRequired) {
        
        // ตรวจสอบจำนวนหน่วยกิต
        if (creditsCompleted < totalCreditsRequired) {
            return "นักเรียนยังไม่สามารถจบการศึกษาได้เนื่องจากยังไม่ครบหน่วยกิตที่ต้องการ";
        }

        // ตรวจสอบ GPA
        if (gpa < 2.00) {
            return "นักเรียนไม่ผ่านเกณฑ์ GPA ที่กำหนด";
        }

        return "นักเรียนสามารถจบการศึกษาได้";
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