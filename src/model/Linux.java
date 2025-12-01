package model;

public class Linux extends OperatingSystem{
    private String desktopEnvironmentName;

    public Linux(String name, String version) {
        super(name, version);
        this.desktopEnvironmentName = desktopEnvironmentName;
    }

    public String getDesktopEnvironmentName() {
        return desktopEnvironmentName;
    }

    public void setDesktopEnvironmentName(String desktopEnvironmentName) {
        this.desktopEnvironmentName = desktopEnvironmentName;
    }

    @Override
    public String getBootInfo(){
        return "Linux " + getVersion(); 
    }
}
