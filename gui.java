public class SimpleGUI extends JFrame {



 

    private JLabel titleLabel;

    private JLabel resultLabel;

    private JTextField nameField;

    private JButton submitButton;





    public SimpleGUI() {

        buildGUI();

    }



 

    private void buildGUI() {

        setTitle("Simple OOP GUI");

        setSize(400, 200);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);



        titleLabel = new JLabel("Enter your name:", SwingConstants.CENTER);

        nameField = new JTextField(15);

        submitButton = new JButton("Submit");

        resultLabel = new JLabel("", SwingConstants.CENTER);



        submitButton.addActionListener(e -> handleClick());



        JPanel inputPanel = new JPanel();

        inputPanel.add(nameField);

        inputPanel.add(submitButton);



        setLayout(new GridLayout(3, 1));

        add(titleLabel);

        add(inputPanel);

        add(resultLabel);



        setVisible(true);

    }





    private void handleClick() {

        String name = nameField.getText().trim();



        if (name.isEmpty()) {

            resultLabel.setText("Please type your name.");

        } else {

            resultLabel.setText("Hello, " + name + "!");

        }

    }




    public static void main(String[] args) {

        SwingUtilities.invokeLater(SimpleGUI::new);
    }
}
