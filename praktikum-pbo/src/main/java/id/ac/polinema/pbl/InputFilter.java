package id.ac.polinema.pbl;

import java.awt.Toolkit;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class InputFilter extends DocumentFilter {

    private int maxLength;
    private String regexDiizinkan;

    public InputFilter(int maxLength, String regexDiizinkan) {
        this.maxLength = maxLength;
        this.regexDiizinkan = regexDiizinkan;
    }

    // dipanggil saat teks disisipkan (misalnya paste)
    @Override
    public void insertString(FilterBypass fb, int offset, String text,
            AttributeSet attr) throws BadLocationException {
        if (text == null) {
            return;
        }
        if (valid(fb, text, 0)) {
            super.insertString(fb, offset, text, attr);
        } else {
            Toolkit.getDefaultToolkit().beep();
        }
    }

    // dipanggil saat mengetik atau mengganti teks
    @Override
    public void replace(FilterBypass fb, int offset, int length, String text,
            AttributeSet attrs) throws BadLocationException {
        if (text == null) {
            text = "";
        }
        if (valid(fb, text, length)) {
            super.replace(fb, offset, length, text, attrs);
        } else {
            Toolkit.getDefaultToolkit().beep();
        }
    }

    // memeriksa karakter dan panjang teks
    private boolean valid(FilterBypass fb, String text, int panjangDiganti) {
        int panjangBaru = fb.getDocument().getLength() + text.length() - panjangDiganti;
        return text.matches(regexDiizinkan) && panjangBaru <= maxLength;
    }
}