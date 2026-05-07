public abstract class musuh {
    protected String namaMusuh;
    protected int healthPoint;

    public musuh(String nama,int hp) {
        this.namaMusuh = "monster Dasar";
        this.healthPoint = 100;
    }

    
    // method concrete
    public void terimaDamage(int damage) {
        this.healthPoint -= damage;
        System.out.println(this.namaMusuh + "kena serangan biasa. sisa hp :" + this.healthPoint);
    }
    
    // method abstract
    public abstract void Serangpemain();

    public abstract void Bersuara();

    

}