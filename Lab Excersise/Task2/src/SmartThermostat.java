// Smart Thermostat class

class SmartThermostat implements WiFiEnabled, TemperatureMonitor {

    // Wi-Fi methods
    @Override
    public void connectToWiFi() {
        System.out.println("Smart Thermostat connected to Wi-Fi.");
    }

    @Override
    public void disconnectWiFi() {
        System.out.println("Smart Thermostat disconnected from Wi-Fi.");
    }

    // Temperature method
    @Override
    public void showTemperature() {
        System.out.println("Current Temperature: 24°C");
    }
}