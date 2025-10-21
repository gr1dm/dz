public class car{
    private int id;
    private String marka;
    private String model;
    private int year;
    private String color;
    private double cena;
    private String nomer;
     public car(int id, String marka, String model, int year, String color, double cena, String nomer) {  
        this.id = id;
        this.marka = marka;
        this.model = model;
        this.year = year;
        this.color = color;
        this.cena = cena;
        this.nomer = nomer;
    }
    public int getId() { return id; }
    public void setId(int id ) { this.id = id; }
    public String getMarka() { return marka; }
    public void setMarka(String marka ) { this.marka = marka; }
    public String getModel() { return model; }
    public void setModel(String model ) { this.model = model; }
    public int getyear() { return year; }
    public void setyear(int year ) { this.year = year; }
    public String getcolor() { return color; }
    public void setcolor(String color ) { this.color = color; }
    public double getCena() { return cena; }
    public void setCena(double cena ) { this.cena = cena; }
    public String getNomer() { return nomer; }
    public void setNomer(String nomer ) { this.nomer = nomer; }
}
