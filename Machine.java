package ATM1;

	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	import javax.swing.*;

	public class Machine implements ActionListener {

	    JFrame frame;
	    JPanel panel;
	    JLabel titleLabel, amountLabel;
	    JTextField amountField;
	    JButton checkBtn, depositBtn, withdrawBtn;

	    int balance = 1000;

	    public Machine() {

	        // Frame
	        frame = new JFrame("ATM Machine");
	        frame.setSize(400, 350);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setLocationRelativeTo(null);

	        // Panel
	        panel = new JPanel();
	        panel.setLayout(new GridBagLayout());
	        panel.setBackground(new Color(240, 248, 255));

	        GridBagConstraints gbc = new GridBagConstraints();
	        gbc.insets = new Insets(10, 10, 10, 10);

	        // Title
	        titleLabel = new JLabel("ATM MACHINE");
	        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
	        titleLabel.setForeground(new Color(0, 102, 204));

	        gbc.gridx = 0;
	        gbc.gridy = 0;
	        gbc.gridwidth = 2;
	        panel.add(titleLabel, gbc);

	        // Amount label
	        amountLabel = new JLabel("Enter Amount:");
	        amountLabel.setFont(new Font("Arial", Font.PLAIN, 14));

	        gbc.gridy = 1;
	        gbc.gridwidth = 1;
	        panel.add(amountLabel, gbc);

	        // Text field
	        amountField = new JTextField(10);
	        gbc.gridx = 1;
	        panel.add(amountField, gbc);

	        // Buttons
	        checkBtn = new JButton("Check Balance");
	        depositBtn = new JButton("Deposit");
	        withdrawBtn = new JButton("Withdraw");

	        checkBtn.addActionListener(this);
	        depositBtn.addActionListener(this);
	        withdrawBtn.addActionListener(this);

	        gbc.gridx = 0;
	        gbc.gridy = 2;
	        panel.add(checkBtn, gbc);

	        gbc.gridx = 1;
	        panel.add(depositBtn, gbc);

	        gbc.gridx = 0;
	        gbc.gridy = 3;
	        gbc.gridwidth = 2;
	        panel.add(withdrawBtn, gbc);

	        frame.add(panel);
	        frame.setVisible(true);
	    }

	    public static void main(String[] args) {
	        new Machine();
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {

	        if (e.getSource() == checkBtn) {
	            JOptionPane.showMessageDialog(frame,
	                    "Current Balance: ₹" + balance);
	        }

	        else {
	            String text = amountField.getText().trim();

	            if (text.isEmpty()) {
	                JOptionPane.showMessageDialog(frame,
	                        "Please enter amount");
	                return;
	            }

	            try {
	                int amount = Integer.parseInt(text);

	                if (amount <= 0) {
	                    JOptionPane.showMessageDialog(frame,
	                            "Enter valid amount");
	                    return;
	                }

	                if (e.getSource() == depositBtn) {
	                    balance += amount;
	                    JOptionPane.showMessageDialog(frame,
	                            "Deposit Successful!\nBalance: ₹" + balance);
	                }

	                else if (e.getSource() == withdrawBtn) {
	                    if (amount <= balance) {
	                        balance -= amount;
	                        JOptionPane.showMessageDialog(frame,
	                                "Please collect cash\nBalance: ₹" + balance);
	                    } else {
	                        JOptionPane.showMessageDialog(frame,
	                                "Insufficient Balance!");
	                    }
	                }
	                

	                amountField.setText("");

	            } catch (NumberFormatException ex) {
	                JOptionPane.showMessageDialog(frame,
	                        "Enter numbers only");
	            }
	        }
	    }
	}
