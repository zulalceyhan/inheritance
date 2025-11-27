import java.net.StandardSocketOptions;

public class Workers {
    String name ;
    protected String eposta;
    int phoneNumber;

    public Workers(String name , String eposta , int phoneNumber){
        this.name = name;
        this.eposta = eposta;
        this.phoneNumber= phoneNumber;
    }


    public void giris() {
        System.out.println(" workers are login !");
    }
    public String getName() {
        return name;
    }
    public void  setName(String name){
        this.name = name;



        }


}
