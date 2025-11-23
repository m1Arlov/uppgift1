public class Logikklass {
    private int antalTecken;
    private int antalRader;

    public Logikklass() {
        antalTecken = 0;
        antalRader = 0;
    }

    public void laggTillRad(String rad) {
        antalRader++;
        antalTecken += rad.length();
    }

    public int getAntalTecken() {
        return antalTecken;
    }

    public int getAntalRader() {
        return antalRader;
    }

    public void nollstall() {
        antalTecken = 0;
        antalRader = 0;
    }
}