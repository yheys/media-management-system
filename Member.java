import java.util.Arrays;

public class Member {

    protected String name;
    protected int id;
    protected String department;
    protected int experience;
    protected String[] skills;

    public Member(String name, int id, String department, int experience, String[] skills) {
        this.name = name;
        this.id = id;
        this.department = department;
        this.experience = experience;
        this.skills = skills;
    }

    void performTask() {
        System.out.println("Doing general media work...");
    }

    void displayInfo() {
        System.out.println(
                name + " is a member of " + department +
                        " with " + experience + " years of experience. " +
                        "Skills: " + Arrays.toString(skills)
        );
    }

    final void companyPolicy() {
        System.out.println("All staff must work professionally and meet deadlines.");
    }

    public static void roleCategory() {
        System.out.println("General Media Staff");
    }
}