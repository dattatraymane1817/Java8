public class Mobile {
    int ram;
    int rom;
    String name;

    public Mobile(int ram,int rom,String name){
        this.name=name;
        this.rom=rom;
        this.name=name;
    }

    @Override
    public String toString(){
        return "Mobile [ram="+ram+"rom="+rom+"name"+name+"]";
    }
}
