package com.railway.gui;
import javax.swing.ImageIcon;
import com.railway.dao.ReservationDAO;
import com.railway.model.Reservation;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CancelTicketForm extends JFrame
        implements ActionListener {
    Dashboard dashboard;
    JTextField reservationField;
    JButton cancelButton;
    JButton backButton;
    public CancelTicketForm(Dashboard dashboard) {
        this.dashboard = dashboard;
        setTitle("Cancel Ticket");
        ImageIcon icon =new ImageIcon("images/train.png");
setIconImage(
        icon.getImage());
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setBackground(
        new Color(235, 243, 252));
        panel.setLayout(null);
        JLabel title =new JLabel("Cancel Ticket");
        title.setFont(new Font("Arial",Font.BOLD,24));
        title.setBounds(120, 20, 250, 40);
        panel.add(title);
        JLabel idLabel =new JLabel("PNR Number:");
        idLabel.setBounds(50, 100, 120, 25);
        panel.add(idLabel);
        reservationField =new JTextField();
        reservationField.setBounds(180, 100, 180, 25);
        panel.add(reservationField);
        cancelButton =new JButton("Cancel Ticket");
        cancelButton.setBounds(70, 180, 140, 40);
        cancelButton.setBackground(
        new Color(220, 53, 69));

cancelButton.setForeground(
        Color.WHITE);
        cancelButton.addActionListener(this);
        panel.add(cancelButton);
        backButton =new JButton("Back");
        backButton.setBounds(240, 180, 100, 40);
        backButton.setBackground(
        new Color(60, 60, 60));
        backButton.setForeground(
        Color.WHITE);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(
                    ActionEvent e) {
                dashboard.setVisible(true);
                dispose();
            }
        });
        panel.add(backButton);
        add(panel);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String pnr =reservationField.getText();
            ReservationDAO dao =new ReservationDAO();
            Reservation r =dao.findByPNR(pnr);
if(r == null) {
    JOptionPane.showMessageDialog(this,"PNR Not Found!");
    return;
}
String details ="Passenger : " +r.getPassengerName()+ "\n\nTrain No : " +r.getTrainNumber()+ "\n\nJourney : " +
r.getSourceStation()+ " → " +r.getDestinationStation()+ "\n\nJourney Date : " +r.getJourneyDate()+ "\n\nClass : " +
r.getClassType()+ "\n\nSeat : " +r.getSeatNumber();
int option =JOptionPane.showConfirmDialog(this,details +"\n\nConfirm Cancellation?","Cancel Ticket",
JOptionPane.OK_CANCEL_OPTION);
if(option == JOptionPane.OK_OPTION) {
    boolean status =dao.cancelReservation(pnr);
    if(status) {
        JOptionPane.showMessageDialog(this,"Ticket Cancelled Successfully!");
    } else {
        JOptionPane.showMessageDialog(this,"Cancellation Failed!");
    }
}  
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,"Invalid Reservation ID!");
        }
    }
}