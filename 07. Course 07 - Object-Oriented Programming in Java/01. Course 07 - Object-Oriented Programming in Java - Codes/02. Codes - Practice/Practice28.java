class MobileDevice {

    protected String operatingSystem = "Generic OS";

    protected void bootUp() {

        System.out.println("Booting up " + operatingSystem + "...");

    }

}

class Smartphone extends MobileDevice {

    protected String operatingSystem = "Android";

    @Override
    protected void bootUp() {

        System.out.println("Welcome! Booting up " + operatingSystem + "...");

    }

}

class Practice28 {

    public static void main(String[] args) {

        MobileDevice myDevice = new Smartphone();
        myDevice.bootUp();

    }

}