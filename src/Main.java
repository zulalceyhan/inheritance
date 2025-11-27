//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main() {
        Workers w = new Workers("ali","59@gmail.com", 05324602777);
        Akademisyen a = new Akademisyen("hasan", "59@gmail.com", 05324602777, "engineering", "prof", "CENG101");
        Assistant as= new Assistant("hatice", "59@gmail.com", 05324602777, "engineering", "prof", "CENG101","ceng");
        w.giris();
        a.giris();
        as.giris();


  }
}
