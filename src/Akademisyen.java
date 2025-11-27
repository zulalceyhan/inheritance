public class Akademisyen  extends Workers {
    String department;
    String responsibility;
    String lessons;

    public Akademisyen(String name ,String eposta, int phoneNumber, String department ,String responsibility,String lessons) {
        super(name,eposta,phoneNumber);
        this.department=department;
        this.responsibility=responsibility;
        this.lessons=lessons;

    }
    public static void derseGir(){
        System.out.println("Derse girildi. ");
    }
    public void giris(){
        System.out.println(this.name + " " + "enter the A door.");
    }





}
