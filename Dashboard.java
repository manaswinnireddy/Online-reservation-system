package com.railway.gui;

import com.railway.dao.ReservationDAO;
import com.railway.model.Reservation;
import com.railway.util.UserSession;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Dashboard extends JFrame implements ActionListener {
    JButton reserveButton;
    JButton refreshButton;
    JButton cancelButton;
    JButton logoutButton;
    JTable reservationTable;
    DefaultTableModel model;
    public Dashboard() {
        setTitle("Railway Reservation System - Dashboard");
        ImageIcon icon =new ImageIcon("images/train.png");
setIconImage(
        icon.getImage());
        setSize(950, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setBackground(
        new Color(235, 243, 252));
        panel.setLayout(null);
        JLabel titleLabel =new JLabel("Dashboard");
        titleLabel.setForeground(
        new Color(0, 51, 153));
        titleLabel.setFont(new Font("Arial",Font.BOLD,24));
        titleLabel.setBounds(400, 20, 200, 40);
        panel.add(titleLabel);
        reserveButton =new JButton("Reserve Ticket");
        reserveButton.setBounds(80, 90, 180, 45);
        reserveButton.addActionListener(this);
        panel.add(reserveButton);

        JButton cancelButton =new JButton("Cancel Ticket");
cancelButton.setBounds(380, 90, 180, 45);
cancelButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(
            ActionEvent e) {
        new CancelTicketForm(Dashboard.this);
        setVisible(false);
    }
});
panel.add(cancelButton);
        JButton logoutButton =new JButton("Logout");
logoutButton.setBounds(680, 90, 180, 45);
logoutButton.setBackground(new Color(60, 60, 60));
logoutButton.setForeground(Color.WHITE);
logoutButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        int option =JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
                );
        if (option ==JOptionPane.YES_OPTION) {
            dispose();
            new LoginForm();
        }
    }
});
panel.add(logoutButton);
        JLabel recentLabel =new JLabel("Recent Reservations");
        recentLabel.setFont(new Font("Arial",Font.BOLD,18));
        recentLabel.setBounds(380, 170, 350, 40);
        panel.add(recentLabel);
        model = new DefaultTableModel();
        model.setColumnIdentifiers(
        new String[]{
                "PNR Number",
                "Passenger",
                "Age",
                "Train",
                "Journey Date",
                "From",
                "To",
                "Class",
                "Seat"
        });
        reservationTable =new JTable(model);
        reservationTable.setRowHeight(25);
        reservationTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane pane =new JScrollPane(reservationTable);
        pane.setBounds(40, 230, 820, 180);
        panel.add(pane);
        refreshButton =new JButton("Refresh");
        refreshButton.setBounds(390, 440, 140, 40);
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadReservations();
                JOptionPane.showMessageDialog(
                        null,
                        "Dashboard Updated!");
            }
        });
        panel.add(refreshButton);
        add(panel);
        loadReservations();
        setVisible(true);
    }
   public void loadReservations() {
    try {
        DefaultTableModel model =(DefaultTableModel)reservationTable.getModel();
        model.setRowCount(0);
        ReservationDAO dao =new ReservationDAO();
        java.util.List<Reservation> list =dao.getAllReservations();
        for(Reservation r : list) {
            model.addRow(new Object[] {
                    r.getPnrNumber(),
                    r.getPassengerName(),
                    r.getAge(),
                    r.getTrainNumber(),
                    r.getJourneyDate(),
                    r.getSourceStation(),
                    r.getDestinationStation(),
                    r.getClassType(),
                    r.getSeatNumber()
            });
        }
    } catch(Exception e) {
        e.printStackTrace();
    }
}

@Override
public void actionPerformed(
        ActionEvent e) {
    if(e.getSource() ==reserveButton) {
        ReservationForm form =new ReservationForm(this);
        setVisible(false);
    }
    if(e.getSource() ==refreshButton) {
        loadReservations();
    }
    if(e.getSource() ==cancelButton) {
        CancelTicketForm form = new CancelTicketForm(this);
        setVisible(false);
    }
    if(e.getSource() == logoutButton) {
        dispose();
        new LoginForm();
    }
}
}    