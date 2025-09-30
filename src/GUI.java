import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    private JPanel main;
    private JButton button1;
    private JButton button2;
    private JButton button3;
    private JButton button4;
    private JButton button5;
    private JButton button6;
    private JButton button7;
    private JButton button8;
    private JButton button9;
    private final int[] indeksyPrzycisków = new int[9];
    private boolean turn = true;
    public GUI() {

        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button1.setEnabled(false);
                if(turn){
                    button1.setText("X");
                    turn = false;
                } else {
                    button1.setText("O");
                    turn = true;
                }
            }
        });

        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button2.setEnabled(false);
                if(turn){
                    button2.setText("X");
                    turn = false;
                } else {
                    button2.setText("O");
                    turn = true;
                }
            }
        });

        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button3.setEnabled(false);
                if(turn){
                    button3.setText("X");
                    turn = false;
                } else {
                    button3.setText("O");
                    turn = true;
                }
            }
        });

        button4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button4.setEnabled(false);
                if(turn){
                    button4.setText("X");
                    turn = false;
                } else {
                    button4.setText("O");
                    turn = true;
                }
            }
        });

        button5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button5.setEnabled(false);
                if(turn){
                    button5.setText("X");
                    turn = false;
                } else {
                    button5.setText("O");
                    turn = true;
                }
            }
        });

        button6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button6.setEnabled(false);
                if(turn){
                    button6.setText("X");
                    turn = false;
                } else {
                    button6.setText("O");
                    turn = true;
                }
            }
        });

        button7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button7.setEnabled(false);
                if(turn){
                    button7.setText("X");
                    turn = false;
                } else {
                    button7.setText("O");
                    turn = true;
                }
            }
        });

        button8.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button8.setEnabled(false);
                if(turn){
                    button8.setText("X");
                    turn = false;
                } else {
                    button8.setText("O");
                    turn = true;
                }
            }
        });

        button9.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                button9.setEnabled(false);
                if(turn){
                    button9.setText("X");
                    turn = false;
                } else {
                    button9.setText("O");
                    turn = true;
                }
            }
        });
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("GUI");
        frame.setContentPane(new GUI().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setSize(200, 200);
        frame.setVisible(true);
    }


}
