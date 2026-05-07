public class zombi extends musuh{
    public zombi(){
        super("zombi killer",150);
    }
    @Override
    public void Serangpemain(){
        System.out.println(this.namaMusuh + "zombi berlali dan menggigit kaki! hp player - 20");
    }

    @Override
    public void Bersuara(){
        System.out.println(this.namaMusuh + "zombi bersuara = peduli apa gw" );
    }
}