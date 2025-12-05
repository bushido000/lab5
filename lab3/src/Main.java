import  java.util.Scanner;
import  java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList <Computer> comps = new ArrayList <>();
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("1.Создать объект компа ");
            System.out.println("2.Вывести компы которые собирались в ручную");
            System.out.println("3.Найти самы выгодный комп");
            System.out.println("4.exit");

            int point = input.nextInt();
            switch (point){
                case 1:
                    comps.add(CreateComp());
                    break;

                case 2:
                    for( int i = 0; i < comps.size(); i++){
                        if(comps.get(i).getHandlesettle()){
                            System.out.println(comps.get(i));
                        }
                    }
                    break;

                case 3:
                    double Benefit = comps.get(0).getBenefit();
                    int n = 0;
                    for (int i  = 1; i < comps.size(); i++){
                        if(comps.get(i).getBenefit() >= Benefit){
                            Benefit = comps.get(i).getBenefit();
                            n = i;

                        }
                    }
                    System.out.println(comps.get(n));
                    break;

                case 4:
                    return;

                default:
                    System.out.println("xvatit");
            }
        }
    }
    public static Computer CreateComp(){
        Scanner input = new Scanner(System.in);
        System.out.println("Введите объём ОЗУ");
        int value = input.nextInt();
        System.out.println("Введите прайс ОЗУ");
        int price = input.nextInt();
        RAM ram = new RAM(value, price );

        System.out.println("Введите объём жесткого диска");
        int hardvalue = input.nextInt();
        System.out.println("Введите прайс жесткого дискка");
        int hardprice = input.nextInt();
        HardDrive hard = new HardDrive(hardvalue, hardprice);

        DiskDrive diskDrive;
        System.out.println("У нас будет дисковод? 0 - нет , 1 - да");
        int bool = input.nextInt();
        if(bool == 0){
            diskDrive = new DiskDrive(false, 0);
        }
        else if(bool == 1){
            System.out.println("Введите прайс за дисковод");
            int pricedisk = input.nextInt();
            diskDrive = new DiskDrive(true, pricedisk);
        }
        else{
            System.out.println("Вы меня расстраиваете:(");
        }
        System.out.println("Ваш комп ручной сборки?");
        boolean bool1 = input.nextBoolean();
        Computer comp = new Computer(diskDrive = null, hard, ram, bool1);
        return comp;
    }
}
