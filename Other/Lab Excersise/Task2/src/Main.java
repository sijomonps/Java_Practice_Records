public class Main {

    public static void main(String[] args) {

        // Create objects
        SmartSpeaker speaker = new SmartSpeaker();
        SmartTV tv = new SmartTV();
        SmartThermostat thermostat = new SmartThermostat();
        SmartCamera camera = new SmartCamera();
        SmartCar car = new SmartCar();

        // ---------------- Smart Speaker ----------------
        System.out.println("===== SMART SPEAKER =====");

        speaker.connectToWiFi();
        speaker.activateVoice();
        speaker.giveCommand("Play songs");
        speaker.playMusic("Perfect - Ed Sheeran");
        speaker.pauseMusic();
        speaker.stopMusic();
        speaker.disconnectWiFi();

        // ---------------- Smart TV ----------------
        System.out.println("\n===== SMART TV =====");

        tv.connectToWiFi();
        tv.playMusic("Believer");
        tv.playVideo("Nature Documentary");
        tv.pauseVideo();
        tv.stopVideo();
        tv.disconnectWiFi();

        // ---------------- Smart Thermostat ----------------
        System.out.println("\n===== SMART THERMOSTAT =====");

        thermostat.connectToWiFi();
        thermostat.showTemperature();
        thermostat.disconnectWiFi();

        // ---------------- Smart Camera ----------------
        System.out.println("\n===== SMART CAMERA =====");

        camera.connectToWiFi();
        camera.activateVoice();
        camera.giveCommand("Start Recording");
        camera.disconnectWiFi();

        // ---------------- Smart Car ----------------
        System.out.println("\n===== SMART CAR =====");

        car.connectToWiFi();
        car.activateVoice();
        car.giveCommand("Navigate to College");
        car.playMusic("On My Way");
        car.playVideo("Parking Camera");
        car.pauseVideo();
        car.stopVideo();
        car.disconnectWiFi();
    }
}