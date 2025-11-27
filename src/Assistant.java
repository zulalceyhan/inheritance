public class Assistant extends Akademisyen {
    String yuksekLisans;

    public Assistant(String name, String eposta, int phoneNumber, String department, String responsibility, String lessons, String yuksekLisans) {
        super(name, eposta ,phoneNumber , department,responsibility ,lessons);
        this.yuksekLisans = yuksekLisans;
    }
    public void lablaraGir(){
        System.out.println("Lablara girdi.");
    }
    public void quizleriOku(){
        System.out.println("Quizleri okudu.");
    }
    public String getYuksekLisans(){
        return yuksekLisans;
    }
    public void setYuksekLisans(String yuksekLisans){
        this.yuksekLisans= yuksekLisans;
    }

}
