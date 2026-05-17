import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class GradeCalculatorGUI {
    
    private JFrame frame;
    private JPanel mainPanel;
    private JPanel subjectsPanel;
    private ArrayList<JTextField> subjectFields;
    private JLabel resultLabel;
    
    public GradeCalculatorGUI() {
        subjectFields = new ArrayList<>();
        initializeUI();
    }
    
    private void initializeUI() {
        frame = new JFrame("Student Grade Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title
        JLabel titleLabel = new JLabel("📚 STUDENT GRADE CALCULATOR", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 102, 204));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Input Panel
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.setBackground(new Color(240, 248, 255));
        
        // Control Panel for number of subjects
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.setBackground(new Color(240, 248, 255));
        
        JLabel numLabel = new JLabel("Number of Subjects:");
        numLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JComboBox<Integer> subjectCombo = new JComboBox<>();
        for (int i = 1; i <= 10; i++) {
            subjectCombo.addItem(i);
        }
        
        JButton createButton = new JButton("Create Subjects");
        createButton.setBackground(new Color(0, 153, 204));
        createButton.setForeground(Color.WHITE);
        createButton.setFont(new Font("Arial", Font.BOLD, 12));
        
        controlPanel.add(numLabel);
        controlPanel.add(subjectCombo);
        controlPanel.add(createButton);
        
        // Subjects Panel (Dynamic)
        subjectsPanel = new JPanel();
        subjectsPanel.setLayout(new BoxLayout(subjectsPanel, BoxLayout.Y_AXIS));
        subjectsPanel.setBackground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(subjectsPanel);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Subject Marks"));
        scrollPane.setPreferredSize(new Dimension(450, 250));
        
        inputPanel.add(controlPanel, BorderLayout.NORTH);
        inputPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        
        JButton calculateButton = new JButton("CALCULATE GRADE");
        calculateButton.setBackground(new Color(76, 175, 80));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFont(new Font("Arial", Font.BOLD, 14));
        
        JButton resetButton = new JButton("RESET");
        resetButton.setBackground(new Color(255, 87, 34));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        
        buttonPanel.add(calculateButton);
        buttonPanel.add(resetButton);
        
        // Result Panel
        JPanel resultPanel = new JPanel();
        resultPanel.setBackground(new Color(255, 255, 224));
        resultPanel.setBorder(BorderFactory.createTitledBorder("Result"));
        
        resultLabel = new JLabel("Click 'Calculate' to see results", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        resultPanel.add(resultLabel);
        
        mainPanel.add(inputPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.add(resultPanel, BorderLayout.EAST);
        
        frame.add(mainPanel);
        
        // Event Handlers
        createButton.addActionListener(e -> createSubjectFields((Integer) subjectCombo.getSelectedItem()));
        
        calculateButton.addActionListener(e -> calculateGrade());
        
        resetButton.addActionListener(e -> resetFields());
        
        frame.setVisible(true);
    }
    
    private void createSubjectFields(int numSubjects) {
        subjectsPanel.removeAll();
        subjectFields.clear();
        
        for (int i = 0; i < numSubjects; i++) {
            JPanel subjectRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
            subjectRow.setBackground(Color.WHITE);
            
            JLabel label = new JLabel("Subject " + (i + 1) + ":");
            label.setPreferredSize(new Dimension(80, 25));
            
            JTextField textField = new JTextField(10);
            textField.setToolTipText("Enter marks (0-100)");
            
            JLabel maxLabel = new JLabel("/ 100");
            
            subjectRow.add(label);
            subjectRow.add(textField);
            subjectRow.add(maxLabel);
            
            subjectsPanel.add(subjectRow);
            subjectFields.add(textField);
        }
        
        subjectsPanel.revalidate();
        subjectsPanel.repaint();
        resultLabel.setText("Enter marks for " + numSubjects + " subjects");
    }
    
    private void calculateGrade() {
        if (subjectFields.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please create subjects first!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int totalMarks = 0;
        boolean validInput = true;
        
        for (int i = 0; i < subjectFields.size(); i++) {
            try {
                int marks = Integer.parseInt(subjectFields.get(i).getText().trim());
                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(frame, 
                        "Subject " + (i + 1) + " marks must be between 0 and 100!",
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    validInput = false;
                    break;
                }
                totalMarks += marks;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, 
                    "Please enter valid numbers for all subjects!",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
                validInput = false;
                break;
            }
        }
        
        if (validInput) {
            double average = (double) totalMarks / subjectFields.size();
            char grade;
            String gradeMessage;
            
            if (average >= 90) {
                grade = 'A';
                gradeMessage = "🏆 Excellent! Outstanding performance!";
            } else if (average >= 75) {
                grade = 'B';
                gradeMessage = "👍 Good job! Keep it up!";
            } else if (average >= 50) {
                grade = 'C';
                gradeMessage = "📖 Satisfactory. Can improve!";
            } else {
                grade = 'D';
                gradeMessage = "⚠️ Needs improvement. Work harder!";
            }
            
            String result = String.format(
                "<html><div style='text-align: center;'>" +
                "<b>Total Marks:</b> %d / %d<br>" +
                "<b>Average:</b> %.2f%%<br>" +
                "<b>Grade:</b> <span style='color:red; font-size:18px;'>%c</span><br>" +
                "<b>Remark:</b> %s</div></html>",
                totalMarks, subjectFields.size() * 100, average, grade, gradeMessage
            );
            
            resultLabel.setText(result);
        }
    }
    
    private void resetFields() {
        for (JTextField field : subjectFields) {
            field.setText("");
        }
        resultLabel.setText("Fields reset. Enter marks and calculate again.");
        JOptionPane.showMessageDialog(frame, "All fields have been reset!", 
                                    "Reset", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GradeCalculatorGUI());
    }
}