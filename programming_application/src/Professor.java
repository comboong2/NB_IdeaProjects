public class Professor {
   private String department;
   private String name;
   private String subject;

   public String getDepartment() {
      return department;
   }

   public String getName() {
      return name;
   }

   public String getSubject() {
      return subject;
   }

   public  void addSubject(String subject){
      this.subject+=subject;
   }

   public Professor(String department, String name, String subject) {
      this.department = department;
      this.name = name;
      this.subject = subject;
   }
}