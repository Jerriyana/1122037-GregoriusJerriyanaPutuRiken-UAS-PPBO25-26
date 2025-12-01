package model;

public class Device {
    private String namaPemilik;
    private OperatingSystem operatingSystem;
    
    public Device(String namaPemilik, OperatingSystem operatingSystem) {
        this.namaPemilik = namaPemilik;
        this.operatingSystem = operatingSystem;
    }
    public String getNamaPemilik() {
        return namaPemilik;
    }
    public void setNamaPemilik(String namaPemilik) {
        this.namaPemilik = namaPemilik;
    }
    public OperatingSystem getOperatingSystem() {
        return operatingSystem;
    }
    public void setOperatingSystem(OperatingSystem operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    
    
}
