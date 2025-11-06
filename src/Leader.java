abstract class Leader {
    private String name;
    private String country;
    private int yearsInPower;


    //Constuctor
    public Leader(String name, String country, int yearsInPower) {
        this.name = name;
        this.country = country;
        this.yearsInPower = yearsInPower;
    }

    //Getters
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getYearsInPower() {
        return yearsInPower;
    }


    abstract String giveSpeech();

    abstract String printDetails();
}
