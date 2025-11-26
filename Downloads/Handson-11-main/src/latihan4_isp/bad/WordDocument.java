package latihan4_isp.bad;

public class WordDocument implements Document {

    @Override
    public void read() {
        System.out.println("Membaca file Word");
    }

    @Override
    public void edit(String content) {
        System.out.println("Mengedit file Word dengan: " + content);
    }

    @Override
    public void print() {
        System.out.println("Mencetak file Word");
    }

    @Override
    public void calculate(String formula) {
        System.out.println("Word tidak mendukung kalkulasi");
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("Word tidak dapat di-resize");
    }
}

