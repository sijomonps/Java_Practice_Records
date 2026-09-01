// Smart Camera class

class SmartCamera implements WiFiEnabled, VoiceControlled {

    // Wi-Fi methods
    @Override
    public void connectToWiFi() {
        System.out.println("Smart Camera connected to Wi-Fi.");
    }

    @Override
    public void disconnectWiFi() {
        System.out.println("Smart Camera disconnected from Wi-Fi.");
    }

    // Voice methods
    @Override
    public void activateVoice() {
        System.out.println("Voice Control Activated.");
    }

    @Override
    public void giveCommand(String command) {
        System.out.println("Camera Command: " + command);
    }
}