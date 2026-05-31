package state;

public class SatildiState implements EserDurumu {

    @Override
    public void durumGoster() {
        System.out.println("Bu eser satılmıştır ve artık satışa kapalıdır.");
    }

    @Override
    public String getDurumAdi() {
        return "SATILDI";
    }

    @Override
    public String toString() {
        return getDurumAdi();
    }
}