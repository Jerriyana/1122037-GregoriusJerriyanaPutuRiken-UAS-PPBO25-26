package model;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DeviceController {
            public static void sortPersonByNama(List<OperatingSystem> list) {
            Collections.sort(list, new Comparator<OperatingSystem>() {
                @Override
                public int compare(OperatingSystem o1, OperatingSystem o2) {
                    return o1.getNama().compareToIgnoreCase(o2.getNama());
                }
            });
        }
}

