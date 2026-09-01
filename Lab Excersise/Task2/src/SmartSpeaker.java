// Smart Speaker class

class SmartSpeaker implements WiFiEnabled, VoiceControlled, MusicPlayer {

    // Wi-Fi methods
    @Override
    public void connectToWiFi() {
        System.out.println("Smart Speaker connected to Wi-Fi.");
    }

    @Override
    public void disconnectWiFi() {
        System.out.println("Smart Speaker disconnected from Wi-Fi.");
    }

    // Voice control methods
    @Override
    public void activateVoice() {
        System.out.println("Voice Assistant Activated.");
    }

    @Override
    public void giveCommand(String command) {
        System.out.println("Command Received: " + command);
    }

    // Music player methods
    @Override
    public void playMusic(String song) {
        System.out.println("Playing Music: " + song);
    }

    @Override
    public void pauseMusic() {
        System.out.println("Music Paused.");
    }

    @Override
    public void stopMusic() {
        System.out.println("Music Stopped.");
    }
}