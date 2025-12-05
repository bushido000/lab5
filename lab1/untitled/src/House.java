public class House {

    int id;
    int flatNum;
    float square;
    int floor;
    int quantityRoom;
    String street;
    String typeOfBuilding;
    int tempOfOperation;


    House(int hid, int hflatNum, float hsquare, int hfloor, int hquant,
          String hstreet, String htypeBuild, int htemp){
        id = hid;
        flatNum = hflatNum;
        square = hsquare;
        floor = hfloor;
        quantityRoom = hquant;
        street = hstreet;
        typeOfBuilding = htypeBuild;
        tempOfOperation = htemp;


    }
    @Override
    public String toString() {
        return "House{" +
                "id=" + id +
                ", flat_num=" + flatNum +
                ", square=" + square +
                ", floor=" + floor +
                ", quantity_room=" + quantityRoom +
                ", street='" + street + '\'' +
                ", type_of_building='" + typeOfBuilding + '\'' +
                ", temp_of_operation=" + tempOfOperation +
                '}';
    }
}


