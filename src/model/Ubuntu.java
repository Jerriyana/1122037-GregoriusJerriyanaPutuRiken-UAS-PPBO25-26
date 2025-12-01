package model;

public class Ubuntu extends Linux{
    public Ubuntu(String name, String version) {
        super(name, version);        
        setDesktopEnvironmentName("Gnome");       
    }

    @Override
    public String getBootInfo(){
        return getName() + getVersion() + getDesktopEnvironmentName();    
    }
}
