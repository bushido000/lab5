import java.util.Scanner;

public class Computer {
    Scanner sc = new Scanner(System.in);
    private DiskDrive drive;
    private HardDrive hardDrive;
    private RAM ram;
    private boolean handlesettle;
    private boolean set = false;
    private double Benefit;
    Computer(DiskDrive drive, HardDrive hardDrive, RAM ram,  boolean handlesettle) {
        this.drive = drive;
        this.hardDrive = hardDrive;
        this.ram = ram;
        this.handlesettle = handlesettle;
        this.Benefit = hardDrive.getBenefit() + ram.getBenefit();
    }
    public DiskDrive getDrive() {
        return this.drive;
    }
    public HardDrive getHardDrive() {
        return this.hardDrive;
    }
    public RAM getRAM() {
        return this.ram;
    }
    public double getBenefit() {
        return this.Benefit;
    }
    public boolean getHandlesettle() {
        return this.handlesettle;
    }
    public void setHandlesettle(boolean handlesettle) {
        this.handlesettle = handlesettle;
    }
    public void setDiskovod(DiskDrive diskovod) {
        this.drive = diskovod;
    }
    public void setRAM(RAM ram) {
        this.ram = ram;
    }
    public void setHardDrive(HardDrive hardDrive) {
        this.hardDrive = hardDrive;
    }
    public void PutOn(){
        this.set = true;
    }
    public void PutOff(){
        this.set = false;
    }
    public boolean CheckOnVirus(){
        if(hardDrive.getMbvalue() <= 0 || ram.getValue() <= 0){
            return false;
        }
        return true;
    }
    public void DimHardDrive(){
        System.out.println(hardDrive.getMbvalue());
    }
//    public void CompInfo(){
//        System.out.println(hardDrive.getMbvalue());
//        System.out.println(ram.getValue());
//        System.out.println(drive.getDiskovod());
//        System.out.println(handlesettle);
//        System.out.println(set);
//    }
    @Override
    public String toString() {
        return "Computer{" + "drive=" + drive + ", hardDrive=" + hardDrive +  ", ram=" + ram + ", handlesettle=" + handlesettle + ", set=" + set + ", Benefit=" + Benefit + '}';
    }


}
