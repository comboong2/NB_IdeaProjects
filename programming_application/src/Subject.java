public class Subject {
   private String name;
   private int credit;
   private int semester; //학기
   private String grade; //학년
   private String professor;

   public String getName() {
      return name;
   }

   public int getCredit() {
      return credit;
   }

   public int getSemester() {
      return semester;
   }

   public String getGrade() {
      return grade;
   }

   public String getProfessor() {
      return professor;
   }

   public Subject(String name, int credit, int semester, String grade, String professor) {
      this.name = name;
      this.credit = credit;
      this.semester = semester;
      this.grade = grade;
      this.professor = professor;
   }
}