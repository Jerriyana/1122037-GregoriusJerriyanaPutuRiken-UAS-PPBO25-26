package view;

import java.util.Scanner;
import controller.OsController;
import java.util.ArrayList;
import model.InvalidOSException;
import model.CLIUtils;
import model.InvalidMenuException;
import java.util.InputMismatchException;

public class DeviceView {
    OsController osController = new OsController();
    Scanner scan = new Scanner(System.in);
    CLIUtils cli = new CLIUtils();

    public DeviceView() {
        menu();
    }

    public void menu() {
        System.out.println(
                "Menu: \n1. Tambah Device\n2. Tampilkan Semua Device\n3. Tampilkan Semua Device Terurut Berdasarkan OS\n0. Keluar");
        int pilihMenu = scan.nextInt();
        try {
            if (pilihMenu < -1 || pilihMenu > 3) {
                throw new InvalidMenuException("Salah Menu: " + pilihMenu);
            }
        } catch (InvalidMenuException e) {
            System.out.println(e.getMessage());
            menu();
        }
        switch (pilihMenu) {
            case 1:
                tambahDevice();
                menu();
                break;
            case 2:
                tampilSemuaOs();
                menu();
                break;
            case 3:
                tampilSemuaOsAscending();
                menu();
                break;
            case 0:
                System.exit(0);
                break;
        }
        menu();
    }

    public void tambahDevice() {
        String nama = "";
        int pilihOs = 0;
        System.out.print("Masukan Nama Pengguna : ");
        nama = scan.next();
        System.out.println("Pilih: \n1. Windows\n2. Ubuntu \n3. Fedora");
        pilihOs = scan.nextInt();
        try {
            if (pilihOs < 1 || pilihOs > 3) {
                throw new InvalidOSException(
                        "Salah pilihan operation System: " + pilihOs + ", ulang dari input nama");
            }
        } catch (InvalidOSException e) {
            System.out.println(e.getMessage());
            tambahDevice();
        }
        System.out.println("Masukan Versi: ");
        String versi = scan.next();
        switch (pilihOs) {
            case 1:
                osController.tambahWindow(nama, versi);
                break;
            case 2:
                osController.tambahUbuntu(nama, versi);
                break;
            case 3:
                osController.tambahFedora(nama, versi);
                break;
        }

        menu();
    }

    public void tampilSemuaOs() {
        cli.printList(osController);
        menu();
    }

    public void tampilSemuaOsAscending() {
        ArrayList<String> listOs = osController.getListKendaraanAscending();
        for (String kendaraan : listOs) {
            System.out.println(listOs);
        }
    }
}
