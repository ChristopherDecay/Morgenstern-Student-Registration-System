package morgenstern;

import java.awt.EventQueue;
import java.sql.*;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

import net.proteanit.sql.DbUtils;

import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class StudentRegistration {
    
	private JFrame frame;
	private JTextField txtFname;
	private JTextField txtMname;
	private JTextField txtLname;
	private JTextField txtNumber;
	private JTextField txtEmail;
	private JTextField txtCourse;
	private JTextField txtSID;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StudentRegistration window = new StudentRegistration();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public StudentRegistration() {
		initialize();
		Connect();
		table_load();
	}
	
	Connection con;
	PreparedStatement pst;
	ResultSet rs;
	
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

	public void table_load()
	{
		try
		{
			pst=con.prepareStatement("select * from student_data"); 
			rs = pst.executeQuery();
			table.setModel(DbUtils.resultSetToTableModel(rs));
			
		}
		
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setFont(new Font("Tahoma", Font.PLAIN, 16));
		frame.setBounds(100, 100, 1283, 781);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Morgenstern School's Student Registration");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(10, 10, 1249, 49);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 40));
		frame.getContentPane().add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder(null, "Student Details", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel.setBounds(33, 58, 590, 436);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1_1 = new JLabel("First Name :");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1.setBounds(69, 48, 112, 33);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Middle Name :");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(69, 110, 138, 33);
		panel.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Last Name :");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_3.setBounds(69, 176, 112, 33);
		panel.add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Phone Number :");
		lblNewLabel_1_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_4.setBounds(69, 242, 159, 33);
		panel.add(lblNewLabel_1_4);
		
		JLabel lblNewLabel_1_5 = new JLabel("Email Address :");
		lblNewLabel_1_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_5.setBounds(69, 306, 138, 33);
		panel.add(lblNewLabel_1_5);
		
		JLabel lblNewLabel_1_6 = new JLabel("Course Chosen :");
		lblNewLabel_1_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_6.setBounds(69, 371, 146, 33);
		panel.add(lblNewLabel_1_6);
		
		txtFname = new JTextField();
		txtFname.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtFname.setColumns(10);
		txtFname.setBounds(249, 41, 297, 40);
		panel.add(txtFname);
		
		txtMname = new JTextField();
		txtMname.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtMname.setColumns(10);
		txtMname.setBounds(249, 103, 297, 40);
		panel.add(txtMname);
		
		txtLname = new JTextField();
		txtLname.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtLname.setColumns(10);
		txtLname.setBounds(249, 169, 297, 40);
		panel.add(txtLname);
		
		txtNumber = new JTextField();
		txtNumber.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtNumber.setColumns(10);
		txtNumber.setBounds(249, 235, 297, 40);
		panel.add(txtNumber);
		
		txtEmail = new JTextField();
		txtEmail.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtEmail.setColumns(10);
		txtEmail.setBounds(249, 299, 297, 40);
		panel.add(txtEmail);
		
		txtCourse = new JTextField();
		txtCourse.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtCourse.setColumns(10);
		txtCourse.setBounds(249, 364, 297, 40);
		panel.add(txtCourse);
		
		JButton btnSave = new JButton("Save");
		btnSave.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				String fname,mname,lname,pnum,email,course;
				
				
				fname = txtFname.getText();
				mname = txtMname.getText();
				lname = txtLname.getText();
				pnum = txtNumber.getText();
				email = txtEmail.getText();
				course = txtCourse.getText();
				
				try {
					   pst = con.prepareStatement("insert into student_data(fname,mname,lname,phoneno,email,course)values(?,?,?,?,?,?)");
					   
					   pst.setString(1, fname);
					   pst.setString(2, mname);
					   pst.setString(3, lname);
					   pst.setString(4, pnum);
					   pst.setString(5, email);
					   pst.setString(6, course);
					   pst.executeUpdate();
					   JOptionPane.showMessageDialog(null, "Record Saved.");
					   table_load();
					   
					   txtFname.setText("");
					   txtMname.setText("");
					   txtLname.setText("");
					   txtNumber.setText("");
					   txtEmail.setText("");
					   txtCourse.setText("");
					   txtFname.requestFocus();		   
				
				}
				
				catch (SQLException e1) {
					
					e1.printStackTrace();
				}
					
				
			}
		});
		btnSave.setBounds(33, 513, 148, 59);
		frame.getContentPane().add(btnSave);
		
		JButton btnExit = new JButton("Exit");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
			}
		});
		btnExit.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnExit.setBounds(244, 513, 148, 59);
		frame.getContentPane().add(btnExit);
		
		JButton btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				   txtFname.setText("");
				   txtMname.setText("");
				   txtLname.setText("");
				   txtNumber.setText("");
				   txtEmail.setText("");
				   txtCourse.setText("");
				   txtFname.requestFocus();		
			}
		});
		btnClear.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnClear.setBounds(451, 513, 148, 59);
		frame.getContentPane().add(btnClear);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "Search Box", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panel_1.setBounds(33, 596, 566, 116);
		frame.getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1_7 = new JLabel("Student ID :");
		lblNewLabel_1_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_7.setBounds(25, 57, 112, 33);
		panel_1.add(lblNewLabel_1_7);
		
		txtSID = new JTextField();
		txtSID.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtSID.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				
				try {
			          
		            String id = txtSID.getText();
		 
		                pst = con.prepareStatement("select ID,fname,mname,lname,phoneno,email,course from student_data where id=?");
		                pst.setString(1, id);
		                ResultSet rs = pst.executeQuery();
		 
		            if(rs.next()==true)
		            {
		              
		                
		                String fname = rs.getString(2);
		                String mname = rs.getString(3);
		                String  lname= rs.getString(4);
		                String phoneno = rs.getString(5);
		                String email  = rs.getString(6);
		                String course = rs.getString(7);
		                
		                
		                txtFname.setText(fname);
		                txtMname.setText(mname);
		                txtLname .setText(lname);
		                txtNumber .setText(phoneno);
		                txtEmail .setText(email);
		                txtCourse .setText(course);
		                
		            }  
		            else
		            {
		            	
		                txtFname.setText("");
		                txtMname.setText("");
		                txtLname .setText("");
		                txtNumber .setText("");
		                txtEmail .setText("");
		                txtCourse .setText("");
		                
		            }
		       
		        }
		catch (SQLException ex) {
		          
		        }
		
			}
		});
		txtSID.setColumns(10);
		txtSID.setBounds(201, 45, 339, 45);
		panel_1.add(txtSID);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(633, 56, 615, 452);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
                String id,fname,mname,lname,pnum,email,course;
				
				id=txtSID.getText();
				fname = txtFname.getText();
				mname = txtMname.getText();
				lname = txtLname.getText();
				pnum = txtNumber.getText();
				email = txtEmail.getText();
				course = txtCourse.getText();
				
				
				try {
					   pst = con.prepareStatement("update student_data set fname=?,mname=?,lname=?,phoneno=?,email=?,course=? where ID=?");
					   
					   pst.setString(1, fname);
					   pst.setString(2, mname);
					   pst.setString(3, lname);
					   pst.setString(4, pnum);
					   pst.setString(5, email);
					   pst.setString(6, course);
					   pst.setString(7, id);
					   pst.executeUpdate();
					   JOptionPane.showMessageDialog(null, "Record updated!");
					   table_load();
					   txtFname.setText("");
					   txtMname.setText("");
					   txtLname.setText("");
					   txtNumber.setText("");
					   txtEmail.setText("");
					   txtCourse.setText("");
					   txtFname.requestFocus();		   
				
				}
				
				catch (SQLException e1) {
					
					e1.printStackTrace();
				}
					
				
			}
		});
				
				
				
				
				
			
		
		btnUpdate.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnUpdate.setBounds(789, 546, 148, 59);
		frame.getContentPane().add(btnUpdate);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int opt= JOptionPane.showConfirmDialog(null,"Are you sure you wish to delete this record?","Delete", JOptionPane.YES_NO_OPTION);
				if(opt==0) {
                String id;
				
				id = txtSID.getText();
				
				
				
				try {
					   pst = con.prepareStatement("delete from student_data  where ID=?");
					   pst.setString(1, id);
					   pst.executeUpdate();
					   JOptionPane.showMessageDialog(null, "Record deleted!");
					   table_load();
					   
					   txtFname.setText("");
					   txtMname.setText("");
					   txtLname.setText("");
					   txtNumber.setText("");
					   txtEmail.setText("");
					   txtCourse.setText("");
					   txtFname.requestFocus();		   
				
				}
				
				catch (SQLException e1) {
					
					e1.printStackTrace();
				}
					
			
			}
			}
		});
		btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnDelete.setBounds(1043, 546, 141, 59);
		frame.getContentPane().add(btnDelete);
		
		JButton btnLogout = new JButton("Logout");
		btnLogout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Home.main(new String[]{});
				frame.dispose();
			}
		});
		btnLogout.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnLogout.setBounds(926, 647, 148, 59);
		frame.getContentPane().add(btnLogout);
	}
}
