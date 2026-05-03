public class ContentCreator extends Member {

    String contentType;
    String platform;

    public ContentCreator(String name, int id, String department,
                          int experience, String[] skills,
                          String contentType, String platform) {

        super(name, id, department, experience, skills);
        this.contentType = contentType;
        this.platform = platform;
    }

    @Override
    void performTask() {
        System.out.println(name + " is creating " + contentType +
                " content for " + platform);
    }
}