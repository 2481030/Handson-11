package latihan4_isp.bad;

public class PdfDocument implements Document {
    public PdfDocument(String name) {
        System.out.println("BAD PDF created: " + name);
    }


    @Override
    public void read() {
        System.out.println("Membaca file PDF");
    }

    @Override
    public void edit(String content) {
        System.out.println("Tidak dapat mengedit PDF secara langsung");
    }

    @Override
    public void print() {
        System.out.println("Mencetak file PDF");
    }

    @Override
    public void calculate(String formula) {
        System.out.println("PDF tidak mendukung kalkulasi");
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("PDF tidak dapat di-resize");
    }
}
