package latihan4_isp;

import latihan4_isp.good.*;
import java.util.ArrayList;
import java.util.List;

public class ISPPractice {
    public static void main(String[] args) {

        System.out.println("=== BAD PRACTICE: Melanggar ISP ===\n");

        System.out.println("--- Testing PDF Document ---");
        latihan4_isp.bad.Document pdf = new latihan4_isp.bad.PdfDocument("Contract.pdf");
        pdf.read();
        pdf.print();

        System.out.println("\nTrying to edit PDF (not supported):");
        try {
            pdf.edit("New content");
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n--- Testing Image Document ---");
        latihan4_isp.bad.Document image = new latihan4_isp.bad.ImageDocument("Photo.jpg");
        image.read();

        System.out.println("\nTrying to print image (not supported):");
        try {
            image.print();
        } catch (UnsupportedOperationException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n=== GOOD PRACTICE: Mengikuti ISP ===\n");

        // ===== GOOD VERSION TESTING =====

        System.out.println("--- Testing PDF Document ---");
        PdfDocument goodPdf = new PdfDocument("Contract.pdf");
        goodPdf.read();
        goodPdf.print();

        System.out.println("\n--- Testing Word Document ---");
        WordDocument word = new WordDocument("Report.docx");
        word.read();
        word.edit("Updated content for report");
        word.print();

        System.out.println("\n--- Testing Spreadsheet Document ---");
        SpreadsheetDocument spreadsheet = new SpreadsheetDocument("Budget.xlsx");
        spreadsheet.read();
        spreadsheet.edit("A1: 1000");
        spreadsheet.calculate("SUM(A1:A10)");
        spreadsheet.print();

        System.out.println("\n--- Testing Image Document ---");
        ImageDocument goodImage = new ImageDocument("Photo.jpg");
        goodImage.read();
        goodImage.resize(800, 600);

        System.out.println("\n--- Polymorphic Usage ---");
        latihan4_isp.good.Readable r1 = new PdfDocument("Doc1.pdf");
        latihan4_isp.good.Readable r2 = new ImageDocument("Image1.jpg");

        r1.read();
        r2.read();

        // List dokumen yang Bisa dicetak
        List<Printable> printableDocs = new ArrayList<>();
        printableDocs.add(new PdfDocument("Doc.pdf"));
        printableDocs.add(new WordDocument("Report.docx"));
        printableDocs.add(new SpreadsheetDocument("Data.xlsx"));

        System.out.println("\nPrinting all printable documents:");
        for (Printable doc : printableDocs) {
            doc.print();
        }
    }
}
