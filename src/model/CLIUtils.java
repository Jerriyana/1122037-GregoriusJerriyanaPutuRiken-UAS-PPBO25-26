package model;

import java.util.List;
import java.util.ArrayList;
import controller.OsController;

public class CLIUtils <T extends Number>{    

    // method untuk get all data
    public void printList(OsController osController){
        ArrayList<String> listOs = osController.getListKendaraan();
        try{
        if(listOs.isEmpty()){
            throw new EmptyListException("List masih kosong");                        
        }
        } catch (EmptyListException e){
            System.out.println(e.getMessage());
            return ;
        }
        System.out.println("--- Printing List ---");        
        for (String os : listOs) {
            System.out.println(os);
        }
    }
}
