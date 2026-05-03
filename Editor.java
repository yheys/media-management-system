public class Editor extends Member {

    String editingSoftware;
    String editingType;

    public Editor(String name, int id, String department,
                  int experience, String[] skills,
                  String editingSoftware, String editingType) {

        super(name, id, department, experience, skills);
        this.editingSoftware = editingSoftware;
        this.editingType = editingType;
    }

    @Override
    void performTask() {
        System.out.println(name + " is editing videos using " + editingSoftware);
    }
}