package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.util.Random;
import java.awt.event.ActionEvent;

public class frmBoje extends JFrame {

	private JPanel contentPane;
	private final Random rand = new Random();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmBoje frame = new frmBoje();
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
	public frmBoje() {
	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 553, 433);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelNorth = new JPanel();
		contentPane.add(panelNorth, BorderLayout.NORTH);
		
		JLabel lblTitle = new JLabel("Forma za bojenje");
		lblTitle.setFont(new Font("Tahoma", Font.PLAIN, 22));
		panelNorth.add(lblTitle);
		
		JPanel panelSouth = new JPanel();
		contentPane.add(panelSouth, BorderLayout.SOUTH);
		
		JButton btnButton = new JButton("Funkcionalnost");
		panelSouth.add(btnButton);
		
		JPanel panelCenter = new JPanel();
		contentPane.add(panelCenter, BorderLayout.CENTER);
		GridBagLayout gbl_panelCenter = new GridBagLayout();
		gbl_panelCenter.columnWidths = new int[]{0, 0, 40, 0, 0, 0};
		gbl_panelCenter.rowHeights = new int[]{0, 0, 20, 0, 20, 0, 20, 0, 0, 0};
		gbl_panelCenter.columnWeights = new double[]{1.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gbl_panelCenter.rowWeights = new double[]{1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		panelCenter.setLayout(gbl_panelCenter);
		
		JLabel lblRed = new JLabel("Crvena");
		lblRed.setBackground(Color.WHITE);
		lblRed.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_lblRed = new GridBagConstraints();
		gbc_lblRed.insets = new Insets(0, 0, 5, 5);
		gbc_lblRed.gridx = 1;
		gbc_lblRed.gridy = 1;
		panelCenter.add(lblRed, gbc_lblRed);
		
		JButton btnRed = new JButton("Crvena");
		btnRed.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelCenter.setBackground(Color.red);
			}
		});
		btnRed.setBackground(Color.WHITE);
		btnRed.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_btnRed = new GridBagConstraints();
		gbc_btnRed.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnRed.insets = new Insets(0, 0, 5, 5);
		gbc_btnRed.gridx = 3;
		gbc_btnRed.gridy = 1;
		panelCenter.add(btnRed, gbc_btnRed);
		
		JLabel lblBlue = new JLabel("Plava");
		lblBlue.setBackground(Color.WHITE);
		lblBlue.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_lblBlue = new GridBagConstraints();
		gbc_lblBlue.insets = new Insets(0, 0, 5, 5);
		gbc_lblBlue.gridx = 1;
		gbc_lblBlue.gridy = 3;
		panelCenter.add(lblBlue, gbc_lblBlue);
		
		JButton btnBlue = new JButton("Plava");
		btnBlue.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelCenter.setBackground(Color.blue);
			}
		});
		btnBlue.setBackground(Color.WHITE);
		btnBlue.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_btnBlue = new GridBagConstraints();
		gbc_btnBlue.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnBlue.insets = new Insets(0, 0, 5, 5);
		gbc_btnBlue.gridx = 3;
		gbc_btnBlue.gridy = 3;
		panelCenter.add(btnBlue, gbc_btnBlue);
		
		JLabel lblYellow = new JLabel("Zuta");
		lblYellow.setBackground(Color.WHITE);
		lblYellow.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_lblYellow = new GridBagConstraints();
		gbc_lblYellow.insets = new Insets(0, 0, 5, 5);
		gbc_lblYellow.gridx = 1;
		gbc_lblYellow.gridy = 5;
		panelCenter.add(lblYellow, gbc_lblYellow);
		
		JButton btnYellow = new JButton("Zuta");
		btnYellow.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelCenter.setBackground(Color.yellow);
			}
			
		});
		btnYellow.setBackground(Color.WHITE);
		btnYellow.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_btnYellow = new GridBagConstraints();
		gbc_btnYellow.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnYellow.insets = new Insets(0, 0, 5, 5);
		gbc_btnYellow.gridx = 3;
		gbc_btnYellow.gridy = 5;
		panelCenter.add(btnYellow, gbc_btnYellow);
		
		JLabel lblRandom = new JLabel("Nasumicna");
		lblRandom.setBackground(Color.WHITE);
		lblRandom.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_lblRandom = new GridBagConstraints();
		gbc_lblRandom.insets = new Insets(0, 0, 5, 5);
		gbc_lblRandom.gridx = 1;
		gbc_lblRandom.gridy = 7;
		panelCenter.add(lblRandom, gbc_lblRandom);
		
		JButton btnRandom = new JButton("Nasumicna");
		btnRandom.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int crvena = rand.nextInt(256);
				int zelena = rand.nextInt(256);
				int plava = rand.nextInt(256);
				Color color = new Color(crvena,zelena, plava);
				panelCenter.setBackground(color);
			}
		
		});
		btnRandom.setBackground(Color.WHITE);
		btnRandom.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 18));
		GridBagConstraints gbc_btnRandom = new GridBagConstraints();
		gbc_btnRandom.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnRandom.insets = new Insets(0, 0, 5, 5);
		gbc_btnRandom.gridx = 3;
		gbc_btnRandom.gridy = 7;
		panelCenter.add(btnRandom, gbc_btnRandom);
	}

}
