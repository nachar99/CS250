import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

import org.w3c.dom.css.RGBColor;

public class TopFiveDestinationList {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                TopDestinationListFrame topDestinationListFrame = new TopDestinationListFrame();
                topDestinationListFrame.setTitle("Top 5 Destination List");
                topDestinationListFrame.setVisible(true);
            }
        });
    }
}

class TopDestinationListFrame extends JFrame {
    private DefaultListModel listModel;

    public TopDestinationListFrame() {
        super("Top Five Destination List");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(900, 750);

        listModel = new DefaultListModel();

        // Make updates to your top 5 list below. Import the new image files to
        // resources directory.
        addDestinationNameAndPicture("1. Turin, Italy (The home to the best club in Italy Juventus.)",
                new ImageIcon(getClass().getResource("/resources/Turin.jpg")));
        addDestinationNameAndPicture("2. Munich, Germany (The home to the best club in Germany Bayern Munich.)",
                new ImageIcon(getClass().getResource("/resources/Munich.jpg")));
        addDestinationNameAndPicture("3. Istanbul, Turkiye (The city that connects Asia & Europe.)",
                new ImageIcon(getClass().getResource("/resources/Istanbul.jpg")));
        addDestinationNameAndPicture("4. Barcelona, Spain (The city that hosts spanish giants Barcelona.)",
                new ImageIcon(getClass().getResource("/resources/Barcelona.jpg")));
        addDestinationNameAndPicture("5. Paris, France (Considered to be on of the most desired cities.)",
                new ImageIcon(getClass().getResource("/resources/Paris.jpg")));

        JList list = new JList(listModel);
        JScrollPane scrollPane = new JScrollPane(list);

        TextAndIconListCellRenderer renderer = new TextAndIconListCellRenderer(2);

        list.setCellRenderer(renderer);
        // this code is for the text to be light red.
        list.setSelectionForeground(new Color(185, 50, 91));
        // this code changes the selection background I added this new color.
        list.setSelectionBackground(new Color(14, 218, 216));
        // These two lines of code is to add a label for me.
        JLabel newLabel = new JLabel("Developer: Abdulrahman Al-Nachar");
        newLabel.setFont(new Font(" BOLDITALIC", 22, 22));
        newLabel.setForeground(new Color(18, 179, 191));
        getContentPane().add(newLabel, BorderLayout.NORTH);

        // These codes here add a label on the bottom thanking then for their visit.
        JLabel downLabel = new JLabel("Thanks for Visiting!!! Hope to see you again!!!");
        newLabel.setFont(new Font(" BOLDITALIC", 30, 30));
        newLabel.setForeground(new Color(18, 179, 191));
        getContentPane().add(downLabel, BorderLayout.SOUTH);

        getContentPane().add(scrollPane, BorderLayout.CENTER);
    }

    private void addDestinationNameAndPicture(String text, Icon icon) {
        TextAndIcon tai = new TextAndIcon(text, icon);
        listModel.addElement(tai);
    }
}

class TextAndIcon {
    private String text;
    private Icon icon;

    public TextAndIcon(String text, Icon icon) {
        this.text = text;
        this.icon = icon;
    }

    public String getText() {
        return text;
    }

    public Icon getIcon() {
        return icon;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }
}

class TextAndIconListCellRenderer extends JLabel implements ListCellRenderer {
    private static final Border NO_FOCUS_BORDER = new EmptyBorder(1, 1, 1, 1);

    private Border insideBorder;

    public TextAndIconListCellRenderer() {
        this(0, 0, 0, 0);
    }

    public TextAndIconListCellRenderer(int padding) {
        this(padding, padding, padding, padding);
    }

    public TextAndIconListCellRenderer(int topPadding, int rightPadding, int bottomPadding, int leftPadding) {
        insideBorder = BorderFactory.createEmptyBorder(topPadding, leftPadding, bottomPadding, rightPadding);
        setOpaque(true);
    }

    public Component getListCellRendererComponent(JList list, Object value,
            int index, boolean isSelected, boolean hasFocus) {
        // The object from the combo box model MUST be a TextAndIcon.
        TextAndIcon tai = (TextAndIcon) value;

        // Sets text and icon on 'this' JLabel.
        setText(tai.getText());
        setIcon(tai.getIcon());

        if (isSelected) {
            setBackground(list.getSelectionBackground());
            setForeground(list.getSelectionForeground());
        } else {
            setBackground(list.getBackground());
            setForeground(list.getForeground());
        }

        Border outsideBorder;

        if (hasFocus) {
            outsideBorder = UIManager.getBorder("List.focusCellHighlightBorder");
        } else {
            outsideBorder = NO_FOCUS_BORDER;
        }

        setBorder(BorderFactory.createCompoundBorder(outsideBorder, insideBorder));
        setComponentOrientation(list.getComponentOrientation());
        setEnabled(list.isEnabled());
        setFont(list.getFont());

        return this;
    }

    // The following methods are overridden to be empty for performance
    // reasons. If you want to understand better why, please read:
    //
    // http://java.sun.com/javase/6/docs/api/javax/swing/DefaultListCellRenderer.html#override

    public void validate() {
    }

    public void invalidate() {
    }

    public void repaint() {
    }

    public void revalidate() {
    }

    public void repaint(long tm, int x, int y, int width, int height) {
    }

    public void repaint(Rectangle r) {
    }
}