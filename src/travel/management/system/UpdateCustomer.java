/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package travel.management.system;


import java.awt.BorderLayout;
import java.awt.*;
import java.awt.EventQueue;

import javax.swing.border.EmptyBorder;

import java.awt.Font;
import java.awt.Image;
import java.sql.*;	
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class UpdateCustomer extends JFrame {
	private JPanel contentPane;
	private JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateCustomer frame = new UpdateCustomer("");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public UpdateCustomer(String email) throws SQLException {
                setBounds(580, 220, 850, 550);
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);
                
                ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("travel/management/system/icons/update.png"));
                Image i3 = i1.getImage().getScaledInstance(200, 400,Image.SCALE_DEFAULT);
                ImageIcon i2 = new ImageIcon(i3);
                JLabel l1 = new JLabel(i2);
                l1.setBounds(500,40,200,400);
                add(l1);
		
		JLabel lblName = new JLabel("UPDATE CUSTOMER DETAILS");
		lblName.setFont(new Font("Yu Mincho", Font.PLAIN, 20));
		lblName.setBounds(118, 11, 300, 53);
		contentPane.add(lblName);
                
                JLabel l3 = new JLabel("email :");
		l3.setBounds(35, 70, 200, 14);
		contentPane.add(l3);
                
                t1 = new JTextField();
		t1.setBounds(271, 70, 150, 20);
		contentPane.add(t1);
		t1.setColumns(10);
		t1.setEditable(false);
                
                JLabel lblId = new JLabel("ID :");
		lblId.setBounds(35, 110, 200, 14);
		contentPane.add(lblId);
                
                t2 = new JTextField();
		t2.setBounds(271, 110, 150, 20);
		contentPane.add(t2);
		t2.setColumns(10);
                
                JLabel l2 = new JLabel("Number :");
		l2.setBounds(35, 150, 200, 14);
		contentPane.add(l2);
                
                t3 = new JTextField();
		t3.setBounds(271, 150, 150, 20);
		contentPane.add(t3);
		t3.setColumns(10);
		
		JLabel lblName_1 = new JLabel("Name :");
		lblName_1.setBounds(35, 190, 200, 14);
		contentPane.add(lblName_1);
		
		t4 = new JTextField();
		t4.setBounds(271, 190, 150, 20);
		contentPane.add(t4);
		t4.setColumns(10);

                
		JLabel lblGender = new JLabel("Gender :");
		lblGender.setBounds(35, 230, 200, 14);
		contentPane.add(lblGender);
                
                t5 = new JTextField();
		t5.setBounds(271, 230, 150, 20);
		contentPane.add(t5);
		t5.setColumns(10);
                
		JLabel lblCountry = new JLabel("Country :");
		lblCountry.setBounds(35, 270, 200, 14);
		contentPane.add(lblCountry);
                
                t6 = new JTextField();
		t6.setBounds(271, 270, 150, 20);
		contentPane.add(t6);
		t6.setColumns(10);
		
		JLabel lblReserveRoomNumber = new JLabel("Permanent Address :");
		lblReserveRoomNumber.setBounds(35, 310, 200, 14);
		contentPane.add(lblReserveRoomNumber);
                
                t7 = new JTextField();
		t7.setBounds(271, 310, 150, 20);
		contentPane.add(t7);
		t7.setColumns(10);
           	
		JLabel lblCheckInStatus = new JLabel("Phone :");
		lblCheckInStatus.setBounds(35, 350, 200, 14);
		contentPane.add(lblCheckInStatus);
                
                t8 = new JTextField();
		t8.setBounds(271, 350, 150, 20);
		contentPane.add(t8);
		t8.setColumns(10);
		
//		JLabel lblDeposite = new JLabel("Email :");
//		lblDeposite.setBounds(35, 390, 200, 14);
//		contentPane.add(lblDeposite);
//		
//		t9 = new JTextField();
//		t9.setBounds(271, 390, 150, 20);
//		contentPane.add(t9);
//		t9.setColumns(10);
//		
		
                boolean loaded = false;
                try (Connection connection = Conn.open()) {
                    String[] details = findCustomer(connection, email);
                    if (details != null) {
                        JTextField[] fields = {t1, t2, t3, t4, t5, t6, t7, t8};
                        for (int i = 0; i < fields.length; i++) {
                            fields[i].setText(details[i]);
                        }
                        loaded = true;
                    } else {
                        JOptionPane.showMessageDialog(this, "No matching customer found.");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Unable to load customer details.",
                            "Database error", JOptionPane.ERROR_MESSAGE);
                }

                JButton btnNewButton = new JButton("Update");
                btnNewButton.setEnabled(loaded);
                btnNewButton.addActionListener(e -> {
                    try (Connection connection = Conn.open()) {
                        int updated = updateCustomer(connection, email, t2.getText(), t3.getText(),
                                t4.getText(), t5.getText(), t6.getText(), t7.getText(), t8.getText());
                        if (updated == 1) {
                            JOptionPane.showMessageDialog(this, "Customer Detail Updated Successfully");
                            setVisible(false);
                        } else {
                            JOptionPane.showMessageDialog(this, "No customer changes were saved.");
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(this, "Unable to update customer details.",
                                "Database error", JOptionPane.ERROR_MESSAGE);
                    }
                });
		btnNewButton.setBounds(100, 430, 120, 30);
                btnNewButton.setBackground(Color.BLACK);
                btnNewButton.setForeground(Color.WHITE);
		contentPane.add(btnNewButton);
		
		JButton btnExit = new JButton("Back");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            setVisible(false);
			}
		}); 
		btnExit.setBounds(260, 430, 120, 30);
                btnExit.setBackground(Color.BLACK);
                btnExit.setForeground(Color.WHITE);
		contentPane.add(btnExit);
                
                getContentPane().setBackground(Color.WHITE);
	}

    /** Returns only the authenticated customer's details; rejects ambiguous duplicate records. */
    static String[] findCustomer(Connection connection, String email) throws SQLException {
        if (email == null || email.isBlank()) {
            return null;
        }
        String sql = "SELECT email, id_type, number, name, gender, country, address, phone "
                + "FROM customer WHERE email = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet rows = statement.executeQuery()) {
                if (!rows.next()) {
                    return null;
                }
                String[] details = new String[8];
                for (int i = 0; i < details.length; i++) {
                    details[i] = rows.getString(i + 1);
                }
                if (rows.next()) {
                    throw new SQLException("Duplicate customer email");
                }
                return details;
            }
        }
    }

    /**
     * Updates only the original customer email, never all customers.
     * The caller supplies a fresh, auto-commit connection (owned by the UI).
     */
    static int updateCustomer(Connection connection, String email, String idType, String number,
            String name, String gender, String country, String address, String phone) throws SQLException {
        if (email == null || email.isBlank()) {
            throw new SQLException("Missing customer email");
        }
        if (!connection.getAutoCommit()) {
            throw new SQLException("Customer update requires a fresh connection");
        }
        String sql = "UPDATE customer SET id_type = ?, number = ?, name = ?, gender = ?, country = ?, "
                + "address = ?, phone = ? WHERE email = ?";
        connection.setAutoCommit(false);
        // The caller closes this connection; don't re-enable auto-commit after a failed rollback.
        try {
            int updated;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                String[] values = {idType, number, name, gender, country, address, phone, email};
                for (int i = 0; i < values.length; i++) {
                    statement.setString(i + 1, values[i]);
                }
                updated = statement.executeUpdate();
            }
            if (updated > 1) {
                throw new SQLException("Duplicate customer email; update rolled back");
            }
            if (updated == 0) {
                connection.rollback();
                return 0;
            }
            connection.commit();
            return updated;
        } catch (SQLException ex) {
            try {
                connection.rollback();
            } catch (SQLException rollbackFailure) {
                ex.addSuppressed(rollbackFailure);
            }
            throw ex;
        }
    }
}