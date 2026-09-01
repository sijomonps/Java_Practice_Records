// New Smart Car class

class SmartCar implements WiFiEnabled, VoiceControlled, MusicPlayer, VideoStreaming {

    // Wi-Fi methods
    @Override
    public void connectToWiFi() {
        System.out.println("Smart Car connected to Wi-Fi.");
    }

    @Override
    public void disconnectWiFi() {
        System.out.println("Smart Car disconnected from Wi-Fi.");
    }

    // Voice methods
    @Override
    public void activateVoice() {
        System.out.println("Car Voice Assistant Activated.");
    }

    @Override
    public void giveCommand(String command) {
        System.out.println("Car Command: " + command);
    }

    // Music methods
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

    // Video methods
    @Override
    public void playVideo(String video) {
        System.out.println("Playing Video: " + video);
    }

    @Override
    public void pauseVideo() {
        System.out.println("Video Paused.");
    }

    @Override
    public void stopVideo() {
        System.out.println("Video Stopped.");
    }
}