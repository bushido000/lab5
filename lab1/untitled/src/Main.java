import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
            ArrayList<House> array = new ArrayList<>();
            Refa.Add(array);
            Refa.Update(array);
            Refa.Add(array);
            Refa.Update(array);
            Refa.Add(array);
            Refa.Update(array);
            Refa.Add(array);
            Refa.Update(array);
            Refa.Remove(array);
            Refa.Update(array);
            while (true){
                System.out.printf("=============Menu==============\n" +
                        "1. Фильтр домов по комнатам\n" +
                        "2. Фильтр домов по комнатам в указанном интервале этажей\n" +
                        "3. Фильтр домов по минимальной площади\n" +
                        "4. выход\n");
                Scanner in = new Scanner(System.in);
                System.out.println("Выберите пункт");
                int point = in.nextInt();

                switch (point){

                    case 1 ->{
                        System.out.println("Введите количество комнат");
                        int num = in.nextInt();
                        ArrayList<House> list =  Tasks.filter_on_rooms(array, num);
                        System.out.println(list);//тут вместо обычного вызов следовательно все меняется
                    }
                    case 2 ->{
                        System.out.println("Введите количество комнат");
                        int quant = in.nextInt();
                        System.out.println("Введите интервал : нижний и верхний этаж");
                        int start = in.nextInt();
                        int end = in.nextInt();
                        ArrayList<House> list = Tasks.filt_on_rooms_floors(array, quant, start, end);
                        System.out.println(list);// тут тоже
                    }
                    case 3 ->{
                        System.out.println("Введите минимальную площадь");
                        int x = in.nextInt();
                        ArrayList<House> list = Tasks.filt_on_square(array, x);
                        System.out.println(list);//тож  самое

                    }
                    case 4 ->{
                        return;
                    }
                    default -> System.out.println("Вы ввели не то, еще раз");



                }

            }

        }
    }

