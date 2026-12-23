class CellPhone {

    String brand = "AnyBrand";
    String model = "AnyModel";
    final String chargerType = "MicroUSB";
    String softwareVersion = "v1.0"; // New attribute for software version

    // Create a method to update the softwareVersion here
    void updateSoftware(String softwareVersion) {

        this.softwareVersion = softwareVersion;

    }

}

class Practice07 {

    public static void main(String[] args) {

        CellPhone myPhone = new CellPhone();
        // Update `myPhone`s software version using the method you created
        myPhone.updateSoftware("v2.0");
        System.out.println(myPhone.softwareVersion);
    }
}