package state;

public class SergideState implements EserDurumu {

    @Override
    public void durumGoster() {
        System.out.println("Eser şu anda sergilenmektedir.");
    }

    @Override
    public String getDurumAdi() {
        return "SATIŞTA";
    }

    @Override
    public String toString() {
        return getDurumAdi();
    }
}