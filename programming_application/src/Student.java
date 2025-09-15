public class Student {
       private String name;
       private int studentID;
       private int grade;
       private int credit; //학점
       private String advisor; // 지도교수
       private String department; // 학과

       public String getName() {
              return name;
       }

       public int getStudentID() {
              return studentID;
       }

       public int getGrade() {
              return grade;
       }

       public int getCredit() {
              return credit;
       }

       public String getAdvisor() {
              return advisor;
       }

       public String getDepartment() {
              return department;
       }

       public void setCredit(int credit) {
              this.credit = credit;
       }

       public void setAdvisor(String advisor) {
              this.advisor = advisor;
       }

       public void setDepartment(String department) {
              this.department = department;
       }

       public Student(String name, int studentID, int grade, String department) {
              this.name = name;
              this.studentID = studentID;
              this.grade = grade;
              this.department = department;
       }
}