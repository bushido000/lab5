public class Tasks {
    public static void filter_on_rooms(House[] array, int hquant) {
        for (House i : array) {
            if (i.quantityRoom == hquant) {
                System.out.println(i);
            }
        }
    }
    public static void filt_on_rooms_floors(House[] array, int hquant,
                                            int floorstart, int floorend){
        for (House i : array){
            if (i.quantityRoom == hquant && i.floor < floorend &&
                    i.floor > floorstart){
                System.out.println(i);
            }
        }
    }
    public static void filt_on_square(House[] array, int square){
        for (House i : array){
            if (i.square > square){
                System.out.println(i);
            }
        }
    }

}

