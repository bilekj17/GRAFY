import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graf {
    private List<Vrchol> vrcholy = new ArrayList<>();
    private List<Hrana> hrany = new ArrayList<>();

    public Vrchol add(String nazev) {
        Vrchol v = new Vrchol(nazev);
        vrcholy.add(v);
        return v;
    }

    public Vrchol vraceniVrcholu(String nazev) {
        for (Vrchol v : vrcholy) {
            if (v.getNazev().equals(nazev)) {
                return v;
            }
        }
        return null;
    }

    public void addH(Vrchol a, Vrchol b) {
        if (a != null && b != null) {
            hrany.add(new Hrana(a, b));
        }else{
            System.err.println("error");
        }
    }

    public void vypisC(){
        for (Hrana hrana : hrany) {
            if (hrana.getA().getNazev().equals("C")){
                System.out.println(hrana.getB().getNazev());
            }
            if (hrana.getB().getNazev().equals("C")){
                System.out.println(hrana.getA().getNazev());
            }
        }
    }
}
