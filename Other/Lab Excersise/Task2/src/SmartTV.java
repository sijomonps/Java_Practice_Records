// Smart TV class

class SmartTV implements WiFiEnabled, MusicPlayer, VideoStreaming {

    // Wi-Fi methods
    @Override
    public void connectToWiFi() {
        System.out.println("Smart TV connected to Wi-Fi.");
    }

    @Override
    public void disconnectWiFi() {
        System.out.println("Smart TV disconnected from Wi-Fi.");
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