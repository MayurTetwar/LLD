package Problem.Spotify.factories;

import Problem.Spotify.device.BluetoothSpeakerAdapter;
import Problem.Spotify.device.HeadphonesAdapter;
import Problem.Spotify.device.IAudioOutputDevice;
import Problem.Spotify.device.WiredSpeakerAdapter;
import Problem.Spotify.enums.DeviceType;
import Problem.Spotify.external.BluetoothSpeakerAPI;
import Problem.Spotify.external.HeadphonesAPI;
import Problem.Spotify.external.WiredSpeakerAPI;


public class DeviceFactory {
    public static IAudioOutputDevice createDevice(DeviceType deviceType) {
        switch (deviceType) {
            case BLUETOOTH:
                return new BluetoothSpeakerAdapter(new BluetoothSpeakerAPI());
            case WIRED:
                return new WiredSpeakerAdapter(new WiredSpeakerAPI());
            case HEADPHONES:
            default:
                return new HeadphonesAdapter(new HeadphonesAPI());
        }
    }
}