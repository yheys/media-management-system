public class Photographer extends Member {

    String photoStyle;
    String locationType;

    public Photographer(String name, int id, String department,
                        int experience, String[] skills,
                        String photoStyle, String locationType) {

        super(name, id, department, experience, skills);
        this.photoStyle = photoStyle;
        this.locationType = locationType;
    }

    @Override
    void performTask() {
        System.out.println(name + " is taking professional photos (" + photoStyle + ")");
    }

    public static void roleCategory() {
        System.out.println("Photography Department");
    }
}