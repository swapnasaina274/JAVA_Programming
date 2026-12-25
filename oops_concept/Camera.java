// First Interface
interface Camera {
    void takePhoto();
    void recordVideo();
}

// Second Interface
interface MusicPlayer {
    void playMusic();
    void stopMusic();
}

// Class implementing multiple interfaces
class SmartPhone implements Camera, MusicPlayer {
    
    @Override
    public void takePhoto() {
        System.out.println("Taking a photo with the smartphone camera.");
    }

    @Override
    public void recordVideo() {
        System.out.println("Recording a 4K video.");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music through the speakers.");
    }

    @Override
    public void stopMusic() {
        System.out.println("Music playback stopped.");
    }
}

// Main class to test the implementation
public class Main {
    public static void main(String[] args) {
        SmartPhone myPhone = new SmartPhone();

        // Using features of Camera
        myPhone.takePhoto();
        myPhone.recordVideo();

        // Using features of MusicPlayer
        myPhone.playMusic();
        myPhone.stopMusic();
    }
}
