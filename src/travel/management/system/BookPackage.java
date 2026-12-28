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
public class BookPackage extends JFrame {
	private JPanel contentPane;
        JTextField t1,t2;
        Choice c1,c2,c3;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BookPackage frame = new BookPackage("");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public BookPackage(String email) {
		setBounds(420, 220, 1100, 450);
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);
                
                ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("travel/management/system/icons/bookpackage.jpg"));
                Image i3 = i1.getImage().getScaledInstance(500, 300,Image.SCALE_DEFAULT);
                ImageIcon i2 = new ImageIcon(i3);
                JLabel la1 = new JLabel(i2);
                la1.setBounds(450,50,700,300);
                add(la1);
		
		JLabel lblName = new JLabel("BOOK PACKAGE");
		lblName.setFont(new Font("Yu Mincho", Font.PLAIN, 20));
		lblName.setBounds(118, 11, 300, 53);
		contentPane.add(lblName);
                
                JLabel la2 = new JLabel("Email :");
		la2.setBounds(35, 70, 200, 14);
		contentPane.add(la2);
                
                JLabel l1 = new JLabel(email);
		l1.setBounds(271, 70, 200, 14);
		contentPane.add(l1);
                
                JLabel lblId = new JLabel("Select Package :");
		lblId.setBounds(35, 110, 200, 14);
		contentPane.add(lblId);
                
                c1 = new Choice();
                c1.add("Gold Package");
                c1.add("Silver Package");
                c1.add("Bronze Package");
                c1.setBounds(271, 110, 150, 30);
                add(c1);
                
                JLabel la3 = new JLabel("Total Persons");
		la3.setBounds(35, 150, 200, 14);
		contentPane.add(la3);
                
                t1 = new JTextField();
                t1.setText("0");
		t1.setBounds(271, 150, 150, 20);
		contentPane.add(t1);
		t1.setColumns(10);
                
		JLabel lbl1 = new JLabel("ID :");
		lbl1.setBounds(35, 190, 200, 14);
		contentPane.add(lbl1);
                
                JLabel l2 = new JLabel();
		l2.setBounds(271, 190, 200, 14);
		contentPane.add(l2);
		
		JLabel lbl2 = new JLabel("Number :");
		lbl2.setBounds(35, 230, 200, 14);
		contentPane.add(lbl2);
                
                JLabel l3 = new JLabel();
		l3.setBounds(271, 230, 200, 14);
		contentPane.add(l3);
           	
		JLabel lbl3 = new JLabel("Phone :");
		lbl3.setBounds(35, 270, 200, 14);
		contentPane.add(lbl3);
                
                JLabel l4 = new JLabel();
		l4.setBounds(271, 270, 200, 14);
		contentPane.add(l4);

		
		JLabel lblDeposite = new JLabel("Total Price :");
		lblDeposite.setBounds(35, 310, 200, 14);
		contentPane.add(lblDeposite);
		
		JLabel l5 = new JLabel();
		l5.setBounds(271, 310, 200, 14);
                l5.setForeground(Color.RED);
		contentPane.add(l5);
                
                try (Connection connection = Conn.open();
                     PreparedStatement statement = connection.prepareStatement(
                             "SELECT id_type, number, phone FROM customer WHERE email = ?")) {
                    statement.setString(1, email);
                    try (ResultSet result = statement.executeQuery()) {
                        if (result.next()) {
                            l2.setText(result.getString("id_type"));
                            l3.setText(result.getString("number"));
                            l4.setText(result.getString("phone"));
                        }
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(contentPane, "Unable to load customer details.");
                }

                JButton b1 = new JButton("Check Price");
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            try {
                                l5.setText("Rs " + packagePrice(c1.getSelectedItem(), t1.getText()));
                            } catch (IllegalArgumentException ex) {
                                l5.setText("");
                                JOptionPane.showMessageDialog(contentPane, ex.getMessage());
                            }
                        }
		});
		b1.setBounds(50, 350, 120, 30);
                b1.setBackground(Color.BLACK);
                b1.setForeground(Color.WHITE);
		contentPane.add(b1);
		

		JButton btnNewButton = new JButton("Book");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            try {
                                String packageName = c1.getSelectedItem();
                                String persons = t1.getText().trim();
                                String price = "Rs " + packagePrice(packageName, persons);
                                if (email.trim().isEmpty() || l2.getText().trim().isEmpty()
                                        || l3.getText().trim().isEmpty() || l4.getText().trim().isEmpty()) {
                                    throw new IllegalArgumentException("Complete your customer profile before booking.");
                                }
                                l5.setText(price);
                                try (Connection connection = Conn.open();
                                     PreparedStatement statement = connection.prepareStatement(
                                             "INSERT INTO bookPackage (email, `package`, persons, id, number, phone, price) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
                                    statement.setString(1, email);
                                    statement.setString(2, packageName);
                                    statement.setString(3, String.valueOf(Integer.parseInt(persons)));
                                    statement.setString(4, l2.getText());
                                    statement.setString(5, l3.getText());
                                    statement.setString(6, l4.getText());
                                    statement.setString(7, price);
                                    if (statement.executeUpdate() != 1) {
                                        throw new SQLException("Expected one booking row.");
                                    }
                                }
                                JOptionPane.showMessageDialog(contentPane, "Package Booked Successfully");
                                setVisible(false);
                            } catch (IllegalArgumentException ex) {
                                l5.setText("");
                                JOptionPane.showMessageDialog(contentPane, ex.getMessage());
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(contentPane, "Unable to book package. Please try again.");
                            }

			}
		});
		btnNewButton.setBounds(200, 350, 120, 30);
                btnNewButton.setBackground(Color.BLACK);
                btnNewButton.setForeground(Color.WHITE);
		contentPane.add(btnNewButton);
		
		JButton btnExit = new JButton("Back");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            setVisible(false);
			}
		}); 
		btnExit.setBounds(350, 350, 120, 30);
                btnExit.setBackground(Color.BLACK);
                btnExit.setForeground(Color.WHITE);
		contentPane.add(btnExit);
                
                getContentPane().setBackground(Color.WHITE);
	}

    static long packagePrice(String packageName, String rawPersons) {
        int persons;
        try {
            persons = Integer.parseInt(rawPersons.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Enter a positive whole number of persons.");
        }
        if (persons <= 0) {
            throw new IllegalArgumentException("Enter a positive whole number of persons.");
        }
        long rate;
        switch (packageName) {
            case "Gold Package": rate = 12000; break;
            case "Silver Package": rate = 25000; break;
            case "Bronze Package": rate = 32000; break;
            default: throw new IllegalArgumentException("Select a valid travel package.");
        }
        return rate * persons;
    }
}