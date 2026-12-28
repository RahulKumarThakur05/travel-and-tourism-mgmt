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
public class BookHotel extends JFrame {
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
					BookHotel frame = new BookHotel("");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public BookHotel(String email) {
		setBounds(420, 220, 1100, 600);
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);
                
                ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("travel/management/system/icons/book.jpg"));
                Image i3 = i1.getImage().getScaledInstance(500, 300,Image.SCALE_DEFAULT);
                ImageIcon i2 = new ImageIcon(i3);
                JLabel la1 = new JLabel(i2);
                la1.setBounds(450,100,700,300);
                add(la1);
		
		JLabel lblName = new JLabel("BOOK HOTEL");
		lblName.setFont(new Font("Yu Mincho", Font.PLAIN, 20));
		lblName.setBounds(118, 11, 300, 53);
		contentPane.add(lblName);
                
                JLabel la2 = new JLabel("email :");
		la2.setBounds(35, 70, 200, 14);
		contentPane.add(la2);
                
                JLabel l1 = new JLabel(email);
		l1.setBounds(271, 70, 200, 14);
		contentPane.add(l1);
                
                JLabel lblId = new JLabel("Select Hotel :");
		lblId.setBounds(35, 110, 200, 14);
		contentPane.add(lblId);
                
                c1 = new Choice();
                try (Connection connection = Conn.open();
                     PreparedStatement statement = connection.prepareStatement("SELECT name FROM hotels");
                     ResultSet result = statement.executeQuery()) {
                    while (result.next()) {
                        c1.add(result.getString("name"));
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(contentPane, "Unable to load hotels.");
                }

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
                
                JLabel la4 = new JLabel("Number of Days");
                la4.setBounds(35, 190, 200, 14);
		contentPane.add(la4);
		
		t2 = new JTextField();
		t2.setText("0");
		t2.setBounds(271, 190, 150, 20);
		contentPane.add(t2);
		t2.setColumns(10);
		
		JLabel la5 = new JLabel("AC / Non-AC");
		la5.setBounds(35, 230, 200, 14);
		contentPane.add(la5);
                
                c2 = new Choice();
                c2.add("AC");
                c2.add("Non-AC");
                c2.setBounds(271, 230, 150, 30);
                add(c2);

                
		JLabel la6 = new JLabel("Food Included :");
		la6.setBounds(35, 270, 200, 14);
		contentPane.add(la6);
                
                c3 = new Choice();
                c3.add("Yes");
                c3.add("No");
                c3.setBounds(271, 270, 150, 30);
                add(c3);
                
		JLabel lbl1 = new JLabel("ID :");
		lbl1.setBounds(35, 310, 200, 14);
		contentPane.add(lbl1);
                
                JLabel l2 = new JLabel();
		l2.setBounds(271, 310, 200, 14);
		contentPane.add(l2);
		
		JLabel lbl2 = new JLabel("Number :");
		lbl2.setBounds(35, 350, 200, 14);
		contentPane.add(lbl2);
                
                JLabel l3 = new JLabel();
		l3.setBounds(271, 350, 200, 14);
		contentPane.add(l3);
           	
		JLabel lbl3 = new JLabel("Phone :");
		lbl3.setBounds(35, 390, 200, 14);
		contentPane.add(lbl3);
                
                JLabel l4 = new JLabel();
		l4.setBounds(271, 390, 200, 14);
		contentPane.add(l4);

		
		JLabel lblDeposite = new JLabel("Total Price :");
		lblDeposite.setBounds(35, 430, 200, 14);
		contentPane.add(lblDeposite);
		
		JLabel l5 = new JLabel();
		l5.setBounds(271, 430, 200, 14);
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
                            try (Connection connection = Conn.open()) {
                                l5.setText("Rs " + quote(connection, c1.getSelectedItem(), t1.getText(),
                                        t2.getText(), "AC".equals(c2.getSelectedItem()), "Yes".equals(c3.getSelectedItem())));
                            } catch (IllegalArgumentException ex) {
                                l5.setText("");
                                JOptionPane.showMessageDialog(contentPane, ex.getMessage());
                            } catch (SQLException ex) {
                                l5.setText("");
                                JOptionPane.showMessageDialog(contentPane, "Unable to check hotel prices.");
                            }
                        }
		});
		b1.setBounds(50, 470, 120, 30);
                b1.setBackground(Color.BLACK);
                b1.setForeground(Color.WHITE);
		contentPane.add(b1);
		

		JButton btnNewButton = new JButton("Book");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            try {
                                if (email.trim().isEmpty() || l2.getText().trim().isEmpty()
                                        || l3.getText().trim().isEmpty() || l4.getText().trim().isEmpty()) {
                                    throw new IllegalArgumentException("Complete your customer profile before booking.");
                                }
                                String hotel = c1.getSelectedItem();
                                String acOption = c2.getSelectedItem();
                                String foodOption = c3.getSelectedItem();
                                int persons = positiveCount(t1.getText());
                                int days = positiveCount(t2.getText());
                                try (Connection connection = Conn.open()) {
                                    String price = "Rs " + quote(connection, hotel, String.valueOf(persons),
                                            String.valueOf(days), "AC".equals(acOption), "Yes".equals(foodOption));
                                    l5.setText(price);
                                    try (PreparedStatement statement = connection.prepareStatement(
                                            "INSERT INTO bookHotel (email, name, persons, days, ac, food, id, number, phone, cost) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {
                                        statement.setString(1, email);
                                        statement.setString(2, hotel);
                                        statement.setString(3, String.valueOf(persons));
                                        statement.setString(4, String.valueOf(days));
                                        statement.setString(5, acOption);
                                        statement.setString(6, foodOption);
                                        statement.setString(7, l2.getText());
                                        statement.setString(8, l3.getText());
                                        statement.setString(9, l4.getText());
                                        statement.setString(10, price);
                                        if (statement.executeUpdate() != 1) {
                                            throw new SQLException("Expected one booking row.");
                                        }
                                    }
                                }
                                JOptionPane.showMessageDialog(contentPane, "Hotel Booked Successfully");
                                setVisible(false);
                            } catch (IllegalArgumentException ex) {
                                l5.setText("");
                                JOptionPane.showMessageDialog(contentPane, ex.getMessage());
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(contentPane, "Unable to book hotel. Please try again.");
                            }

			}
		});
		btnNewButton.setBounds(200, 470, 120, 30);
                btnNewButton.setBackground(Color.BLACK);
                btnNewButton.setForeground(Color.WHITE);
		contentPane.add(btnNewButton);
		
		JButton btnExit = new JButton("Back");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                            setVisible(false);
			}
		}); 
		btnExit.setBounds(350, 470, 120, 30);
                btnExit.setBackground(Color.BLACK);
                btnExit.setForeground(Color.WHITE);
		contentPane.add(btnExit);
                
                getContentPane().setBackground(Color.WHITE);
	}

    static int positiveCount(String raw) {
        try {
            int value = Integer.parseInt(raw.trim());
            if (value > 0) {
                return value;
            }
        } catch (NumberFormatException ignored) {
            // Report the same user-friendly validation error for all invalid input.
        }
        throw new IllegalArgumentException("Enter positive whole numbers for persons and days.");
    }

    static long hotelPrice(long base, long food, long ac, int persons, int days,
                           boolean includeFood, boolean includeAc) {
        if (base < 0 || food < 0 || ac < 0 || persons <= 0 || days <= 0) {
            throw new IllegalArgumentException("Invalid hotel rate or booking quantity.");
        }
        try {
            long daily = Math.addExact(base, includeFood ? food : 0);
            daily = Math.addExact(daily, includeAc ? ac : 0);
            long amount = Math.multiplyExact(Math.multiplyExact(daily, persons), days);
            // The legacy cost column is VARCHAR(20), including the "Rs " prefix.
            if (("Rs " + amount).length() > 20) {
                throw new ArithmeticException("Price does not fit storage.");
            }
            return amount;
        } catch (ArithmeticException ex) {
            throw new IllegalArgumentException("Booking total is too large.");
        }
    }

    static long quote(Connection connection, String hotel, String persons, String days,
                      boolean includeAc, boolean includeFood) throws SQLException {
        if (hotel == null || hotel.trim().isEmpty()) {
            throw new IllegalArgumentException("Select a hotel.");
        }
        int count = positiveCount(persons);
        int nights = positiveCount(days);
        try (PreparedStatement statement = connection.prepareStatement(
                "SELECT cost_per_day, food_charges, ac_charges FROM hotels WHERE name = ?")) {
            statement.setString(1, hotel);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    throw new IllegalArgumentException("Selected hotel is no longer available.");
                }
                try {
                    return hotelPrice(Long.parseLong(result.getString("cost_per_day")),
                            Long.parseLong(result.getString("food_charges")),
                            Long.parseLong(result.getString("ac_charges")), count, nights,
                            includeFood, includeAc);
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("Invalid hotel rate.");
                }
            }
        }
    }
}