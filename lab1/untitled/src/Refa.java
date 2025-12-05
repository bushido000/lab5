import java.util.ArrayList;
public class Refa {

    public static void Add(ArrayList<House> array){
        array.add(new House(0, 1, 72, 1, 3, "Mazurova 111a", "duplex", 100));
    }
    public static void Remove(ArrayList<House> array){
        array.remove(3);
    }
    public static void Update(ArrayList<House> array){
        array.set(0,new House(3, 30, 54, 4, 1, "Borisa Carikava 15", "house", 30));
    }
}
//добавил этот класс
ы