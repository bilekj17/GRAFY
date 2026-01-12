import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Graf graf = new Graf();
        Vrchol a = graf.add("A");
        Vrchol b = graf.add("B");
        Vrchol c = graf.add("C");
        Vrchol d = graf.add("D");
        Vrchol e = graf.add("E");

        graf.addH(a, b);
        graf.addH(a, c);
        graf.addH(b, c);
        graf.addH(b, d);
        graf.addH(c, d);
        graf.addH(c, e);
        graf.addH(d, e);

        String vstup = "";

        while (!vstup.equals("0")) {
            System.out.println("Zadej 1 pro přidání nazvu vrcholu");
            System.out.println("Zadej 2 pro přidání hrany");
            System.out.println("zadej 3 pro vypsání sousedů prvku C");
            vstup = in.nextLine();

            switch (vstup) {
                case "1":
                    System.out.println("Zadej název vrcholu");
                    String nazev = in.nextLine();
                    graf.add(nazev);
                    break;
                case "2":
                    System.out.println("Zadej vrchol 1");
                    String hr = in.nextLine();
                    System.out.println("Zadej vrchol 2");
                    String hr2 = in.nextLine();
                    graf.addH(graf.vraceniVrcholu(hr), graf.vraceniVrcholu(hr2));
                    break;
                case "3":
                    graf.vypisC();
                    break;
                default:
                    System.out.println("chabně zadané údaje");
            }
        }
    }
}