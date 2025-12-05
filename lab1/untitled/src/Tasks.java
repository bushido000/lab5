import java.util.ArrayList;


public class Tasks {
    public static ArrayList<House> filter_on_rooms(ArrayList<House> array, int hquant) {
        ArrayList<House> list =  new ArrayList<>();
        for (House i : array) {
            if (i.quantityRoom == hquant) {
                list.add(i);
            }
        }
        return list;// оо вместо тупого вывода создал массив , внес в него все элементы и вернул
    }
    public static ArrayList<House> filt_on_rooms_floors(ArrayList<House> array, int hquant,
                                            int floorstart, int floorend){
        ArrayList<House> list =  new ArrayList<>();
        for (House i : array){
            if (i.quantityRoom == hquant && i.floor < floorend &&
                    i.floor > floorstart){
                list.add(i);
            }

        }
        return list;//тож самое
    }
    public static ArrayList<House> filt_on_square(ArrayList<House> array, int square){
        ArrayList<House> list =  new ArrayList<>();
        for (House i : array){
            if (i.square > square){
                list.add(i);
            }
        }
        return list;//тут тож
    }

}

