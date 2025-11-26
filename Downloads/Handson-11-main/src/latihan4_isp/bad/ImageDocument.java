package latihan4_isp.bad;

public class ImageDocument implements Document {
    public ImageDocument(String name) {
        System.out.println("BAD Image created: " + name);
    }


    @Override
    public void read() {
        System.out.println("Melihat gambar");
    }

    @Override
    public void edit(String content) {
        System.out.println("Gambar tidak dapat di-edit teksnya");
    }

    @Override
    public void print() {
        System.out.println("Mencetak gambar");
    }

    @Override
    public void calculate(String formula) {
        System.out.println("Gambar tidak mendukung kalkulasi");
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("Mengubah ukuran gambar menjadi " + width + "x" + height);
    }
}
