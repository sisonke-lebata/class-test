//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Main  extends JFrame {
    private JButton loadButton;
    private JButton saveButton;
    private JTextField textArea;
    private JLabel yearsProcessedLabel;
    public ProductSalesGUI(){
      intializeGUi();
    }
    private void intializeGUi(){
        setTitle("Product Sales Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        createTextarea();
        createButtons();
        CreateYearsLabel();
        pack();
        setSize(500,400);
        setLocationRelativeTo(null);
    }
    private void createTextarea(){
        textArea = new JTextArea(15,40);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createTitelBorder("sales product data"));
        add(scrollPane,BorderLayout.CENTER);
    }
    private void createButtons(){
        JPanel buttonPanel = new JPanel();
        loadButton = new JButton("Load product data");
        saveButton = new JButton("Save product data");
       loadButton.addActionListener(e->loadProductData());
       saveButton.addActionListener(e-> saveProductData());
       buttonPanel.add(loadButton);
       buttonPanel.add(saveButton);
       add(buttonPanel,BorderLayout.SOUTH);
    }
    private void CreateYearsLabel(){
        yearsProcessedLabel = new JLabel("Years processed");
        yearsProcessedLabel.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
        add(yearsProcessedLabel,BorderLayout.NORTH);
    }
    private void loadProductData(){
        String salesdata= " product sales data \n\n" + " microphone speakers mixing desk\n" + "sales for year1 300 150 700\n" + "sales for year2 250 200 600\n";
        textArea.setText(salesdata);
        yearsProcessedLabel.setText("Years processed : 2");

    }
    private void saveProductData(){
        JOptionPane.showMessageDialog(this,"Save functionality will be implemented in q2.2");
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->{
            new ProductSalesGuI().setVisible(true);
        });
        private void saveProductData(){
            String currentText = textArea.getText();
            if(currentText.isEmpty()){
                JOptionPane.showMessageDialog(this"no data to save");
                JOptionPane.WARNING_MESSAGE;
return;
            }


        }
    }
    public class fileHandler{
        public static void savedata(String data){
            try(FileWriter writer= new FileWriter("data.txt")){
                writer.write("data log\n");
                writer.write(data);
                System.out.println("data saved to data.txt");
            }catch (IOException e){
                e.printStackTrace();

            }
            JMenuBar menuBar= new JMenuBar();
            JMenu fileMenu = new JMenu("File");
            JMenuItem exitMenuItem = new JMenuItem("Exit");
            JMenu toolsMenu = new JMenu("Tools");
            JMenuItem loaditem = new JMenuItem("load product");
            JMenuItem saveitem = new JMenuItem("save product");
            JMenuItem cleanitem = new JMenuItem("clean product");
            exitItem.addActionListener(e-> System.exit(0));
            clearItem.addActionListener(e -> textArea.setText(""));
            fileMenu.add(loaditem);
            toolsMenu.add(loaditem);
            toolsMenu.add(saveitem);
            toolsMenu.add(clearitem);
            menuBar.add(fileMenu);
            menuBar.add(toolsMenu);

        }
        private String readFileContent(File file) {
            try{
                StringBuilder sb = new StringBuilder();
                BufferedReader reader= new BufferedReader();
                String line;
                while(line= reader.readLine() != null){
                    sb.append(line);

            }
        }



    }
}