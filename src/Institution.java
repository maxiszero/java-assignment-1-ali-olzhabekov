public class Institution {
    private String name;
    private String address;
    private int ranking;

    // Constructor
    public Institution(String name, String address, int ranking) {
        this.name = name;
        this.address = address;
        this.ranking = ranking;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getRanking() { return ranking; }
    public void setRanking(int ranking) { this.ranking = ranking; }

    // Method
    public void info() {
        System.out.println(name + " located at " + address + " (ranking: " + ranking + ")");
    }

    @Override
    public String toString() {
        return "Institution{name='" + name + "', address='" + address + "', ranking=" + ranking + "}";
    }
}
