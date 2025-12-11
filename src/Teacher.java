public class Teacher {
    private String name;
    private String subject;
    private int experience;

    // Constructor
    public Teacher(String name, String subject, int experience) {
        this.name = name;
        this.subject = subject;
        this.experience = experience;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    // Method
    public void teach() {
        System.out.println(name + " is teaching " + subject + ".");
    }

    @Override
    public String toString() {
        return "Teacher{name='" + name + "', subject='" + subject + "', experience=" + experience + "}";
    }
}
