public class Student {

    private String rollNo;
    private String name;
    private String branch;

    public Student(String rollNo, String name, String branch) {
        this.rollNo = rollNo;
        this.name = name;
        this.branch = branch;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    @Override
    public String toString() {
        return rollNo + " - " + name + " (" + branch + ")";
    }
}