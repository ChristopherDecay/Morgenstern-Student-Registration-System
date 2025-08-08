package morgenstern;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;


public class AddRegistrar extends JFrame {

	static AddRegistrar frame;
	private JPanel contentPane;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddRegistrar frame = new AddRegistrar();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AddRegistrar() {
		initialize();
		Connect();
	}
	
	Connection con;
	PreparedStatement pst;
	ResultSet rs;
	private JLabel lblNewLabel_1;
	private JButton btnExit;
	private JButton btnBack;
	private JTextField txtEmail;
	private JTextField txtPhoneno;
	private JTextField txtAddress;
	private JTextField txtName;
	private JLabel lblRegistrarPassword_2;
	private JTextField txtUname;
	private JPasswordField txtPassword;
	
	
	
	public void Connect()
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con =  DriverManager.getConnection("jdbc:mysql://localhost/morgernstern","root","");
		}
		catch (ClassNotFoundException ex)
		{
			
		}
		catch (SQLException ex)
		{
			
		}
	}
	
	private void initialize() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1281, 769);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblRegistrarPassword = new JLabel("Registrar Username:");
		lblRegistrarPassword.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblRegistrarPassword.setBounds(120, 449, 245, 43);
		contentPane.add(lblRegistrarPassword);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
String name,address, phoneno, email, uname, password;
				
                name= txtName.getText();
                address= txtAddress.getText();
                phoneno= txtPhoneno.getText();
                email= txtEmail.getText();
                uname = txtUname.getText();
				password = txtPassword.getText();
				
				try {
					   pst = con.prepareStatement("insert into registrar(name,address,phoneno,email,uname,passwd)values(?,?,?,?,?,?)");
					   pst.setString(1, name);
					   pst.setString(2, address);
					   pst.setString(3, phoneno);
					   pst.setString(4, email);
					   pst.setString(5, uname);
					   pst.setString(6, password);
					   pst.executeUpdate();
					   JOptionPane.showMessageDialog(null, "Registrar Saved.");
					   //table_load();
					   txtName.setText("");
					   txtAddress.setText("");
					   txtPhoneno.setText("");
					   txtEmail.setText("");
					   txtUname.setText("");
					   txtPassword.setText("");
					   txtName.requestFocus();		   
				
				}
				
				catch (SQLException e1) {
					JOptionPane.showMessageDialog(null,"Database error./n check your connection");
					e1.printStackTrace();
					
				}
					
				
				
				
			}
		});
		btnAdd.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnAdd.setBounds(532, 599, 229, 77);
		contentPane.add(btnAdd);
		
		lblNewLabel_1 = new JLabel("Add New Registrar");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(0, 0, 1257, 77);
		contentPane.add(lblNewLabel_1);
		
		btnExit = new JButton("Exit");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnExit.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnExit.setBounds(953, 599, 229, 77);
		contentPane.add(btnExit);
		
		btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminSuccess.main(new String[]{});
				dispose();
			}
		});
		btnBack.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnBack.setBounds(136, 599, 229, 77);
		contentPane.add(btnBack);
		
		txtEmail = new JTextField();
		txtEmail.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtEmail.setBounds(427, 361, 398, 43);
		contentPane.add(txtEmail);
		txtEmail.setColumns(10);
		
		JLabel lblRegistrarPassword_1 = new JLabel("Email:");
		lblRegistrarPassword_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblRegistrarPassword_1.setBounds(120, 361, 245, 43);
		contentPane.add(lblRegistrarPassword_1);
		
		JLabel lblPhoneNumber = new JLabel("Phone Number:");
		lblPhoneNumber.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPhoneNumber.setBounds(120, 284, 245, 43);
		contentPane.add(lblPhoneNumber);
		
		JLabel lblRegistrar = new JLabel("Address:");
		lblRegistrar.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblRegistrar.setBounds(120, 202, 245, 43);
		contentPane.add(lblRegistrar);
		
		JLabel lblRegistrarName = new JLabel("Name:");
		lblRegistrarName.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblRegistrarName.setBounds(120, 122, 245, 43);
		contentPane.add(lblRegistrarName);
		
		txtPhoneno = new JTextField();
		txtPhoneno.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtPhoneno.setColumns(10);
		txtPhoneno.setBounds(427, 284, 398, 43);
		contentPane.add(txtPhoneno);
		
		txtAddress = new JTextField();
		txtAddress.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtAddress.setColumns(10);
		txtAddress.setBounds(427, 202, 398, 43);
		contentPane.add(txtAddress);
		
		txtName = new JTextField();
		txtName.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtName.setColumns(10);
		txtName.setBounds(427, 122, 398, 43);
		contentPane.add(txtName);
		
		lblRegistrarPassword_2 = new JLabel("Registrar Password:");
		lblRegistrarPassword_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblRegistrarPassword_2.setBounds(120, 526, 245, 43);
		contentPane.add(lblRegistrarPassword_2);
		
		txtUname = new JTextField();
		txtUname.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtUname.setColumns(10);
		txtUname.setBounds(427, 449, 398, 43);
		contentPane.add(txtUname);
		
		txtPassword = new JPasswordField();
		txtPassword.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtPassword.setBounds(431, 526, 394, 43);
		contentPane.add(txtPassword);
		
		

		
	}
}
