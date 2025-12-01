package controller;
import model.*;
import java.util.ArrayList;

public class OsController {
    ArrayList <String> listOS = new ArrayList<>();

    // Window
    public void tambahWindow(String name, String versi){        
        Windows window = new Windows(name, versi);
        Device device = new Device(name, window);
        listOS.add(window.getBootInfo());                
    }

    // Ubuntu 
    public void tambahUbuntu(String name, String versi){
        Ubuntu ubuntu = new Ubuntu(name, versi);
        listOS.add(ubuntu.getBootInfo());    
    }

    // Fedora 
    public void tambahFedora(String name, String versi){    
        Fedora fedora = new Fedora(name, versi);
        listOS.add(fedora.getBootInfo());  
    }    
    
    public ArrayList<String> getListKendaraan(){
        return listOS;
    }

    public ArrayList<String> getListKendaraanAscending(){
        return listOS;
    }
}
