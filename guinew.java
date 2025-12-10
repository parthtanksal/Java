import javax.swing.*;
class subform
{
    public subform()
    {
        JFrame f = new JFrame("form");
        JLabel l = new JLabel("Enter your name: ");
        JTextField t = new JTextField();
        JButton b1 = new JButton("submit");
        JButton b2 = new JButton("reset");
        f.add(l);
        f.add(t);
        f.add(b1);
        f.add(b2);
        l.setBounds(60,100,140,20);
        t.setBounds(160,100,200,20);
        b1.setBounds(110,150,100,20);
        b2.setBounds(260,150,100,20);
        f.setSize(500,300);
        f.setLayout(null);
        f.setVisible(true);
    }
}
class guinew
{
    public static void main(String args[])
    {
        subform sf = new subform();
    }
}