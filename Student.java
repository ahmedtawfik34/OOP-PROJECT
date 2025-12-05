public class Student extends Person
{
    int study_level;
    String Specialization;
    double GPA;

    public Student() {
    }
    public Student(String n,double a, String ad, String nat, int lvl,String special,double gpa){
//        name = n;
//        age =a;
//        nationality = nat;
//        address = ad;
        super(n,a,ad,nat);
        study_level = lvl;
        Specialization = special;
        GPA= gpa;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    public void setSpecialization(String specialization) {
        Specialization = specialization;
    }

    public void setStudy_level(int study_level) {
        this.study_level = study_level;
    }

    public int getStudy_level() {
        return study_level;
    }

    public String getSpecialization() {
        return Specialization;
    }

    public double getGPA() {
        return GPA;
    }
}
