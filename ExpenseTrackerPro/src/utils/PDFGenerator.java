package utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;

public class PDFGenerator {

    public static void generate(double total) {
        try {
            Document doc = new Document();
            PdfWriter.getInstance(doc, new FileOutputStream("ExpenseReport.pdf"));

            doc.open();
            doc.add(new Paragraph("Smart Expense Report"));
            doc.add(new Paragraph("Total Expense: ₹" + total));
            doc.add(new Paragraph("Tip: Save more, spend wisely!"));

            doc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}