public class slime extends musuh{
    public slime(){
        super("slime asam",50);
    }
    @Override
    public void Serangpemain(){
        System.out.println(this.namaMusuh + "slime melompat dan menyiram cairan asam! hp player -15");
    }

    @Override
    public void Bersuara(){
        System.out.println(this.namaMusuh + "slime bersuara = wkwkww " );
    }
}