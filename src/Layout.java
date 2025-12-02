import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Layout extends JFrame {
    private JTextField txtField1;
    private JCheckBox koupenoCheckBox;
    private JRadioButton radioBtn1;
    private JRadioButton radioBtn2;
    private JRadioButton radioBtn3;
    private JButton predchoziBtn;
    private JButton ulozitBtn;
    private JButton dalsiBtn;
    private JPanel panelMain;
    private int indexAktualniDeskovky = 0;
    private final NastaveniDeskovek nastaveniDeskovek;

    public Layout(NastaveniDeskovek nastaveniDeskovek) {
        this.nastaveniDeskovek = nastaveniDeskovek;
        initComponents();
        ukazDeskovku();
        dalsiBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                predchoziBtn.setEnabled(true);
                if (indexAktualniDeskovky < nastaveniDeskovek.getPocetDeskovek() - 1) {
                    indexAktualniDeskovky++;
                    ukazDeskovku();
                }else{
                    dalsiBtn.setEnabled(false);
                }
            }
        });
        predchoziBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dalsiBtn.setEnabled(true);
                if (indexAktualniDeskovky > 0) {
                    indexAktualniDeskovky--;
                    ukazDeskovku();
                }else{
                    predchoziBtn.setEnabled(false);
                }
            }
        });
        ulozitBtn.addActionListener(e -> ulozDeskovku());
    }

    private void initComponents() {
        ButtonGroup group = new ButtonGroup();
        group.add(radioBtn1);
        group.add(radioBtn2);
        group.add(radioBtn3);
        setContentPane(panelMain);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Deskovky");
        pack();
    }

    private void ulozDeskovku() {
        String nazevHry = txtField1.getText();
        boolean zakoupeno = koupenoCheckBox.isSelected();
        int oblibenost = 1;
        if (radioBtn2.isSelected()) {
            oblibenost = 2;
        } else if (radioBtn3.isSelected()) {
            oblibenost = 3;
        }
        Deskovka aktualniDeskovka = nastaveniDeskovek.getDeskovka(indexAktualniDeskovky);
        aktualniDeskovka.setNazevHry(nazevHry);
        aktualniDeskovka.setKoupeno(zakoupeno);
        aktualniDeskovka.setOblibenost(oblibenost);
    }

    private void ukazDeskovku() {
        if (nastaveniDeskovek.getPocetDeskovek() == 0) {
            txtField1.setText("");
            koupenoCheckBox.setSelected(false);
            radioBtn1.setSelected(true);
        }else {
            Deskovka aktualniDeskovka = nastaveniDeskovek.getDeskovka(indexAktualniDeskovky);
            txtField1.setText(aktualniDeskovka.getNazevHry());
            koupenoCheckBox.setSelected(aktualniDeskovka.isKoupeno());
            switch (aktualniDeskovka.getOblibenost()) {
                case 1:
                    radioBtn1.setSelected(true);
                    break;
                case 2:
                    radioBtn2.setSelected(true);
                    break;
                case 3:
                    radioBtn3.setSelected(true);
                    break;
            }
        }
    }
}
