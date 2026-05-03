public class GraphicDesigner extends ContentCreator {

    String designTool;
    String designType;

    public GraphicDesigner(String name, int id, String department,
                           int experience, String[] skills,
                           String contentType, String platform,
                           String designTool, String designType) {

        super(name, id, department, experience, skills, contentType, platform);
        this.designTool = designTool;
        this.designType = designType;
    }

    @Override
    void performTask() {
        System.out.println(name + " is designing " + designType +
                " using " + designTool + " for " + platform);
    }
}