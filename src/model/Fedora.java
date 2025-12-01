package model;

public class Fedora extends Linux{
    public Fedora(String name, String version) {
        super(name, version);
        setDesktopEnvironmentName("KDE Plasma");        
    }

    @Override
    public String getBootInfo(){
        return "Fedora " + getVersion() + getDesktopEnvironmentName();    
    }
}
