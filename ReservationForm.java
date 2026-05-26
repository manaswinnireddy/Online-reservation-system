package com.railway.gui;

import com.railway.dao.ReservationDAO;
import com.railway.dao.TrainDAO;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Font;
import com.railway.util.UserSession;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import com.railway.model.Reservation;
import com.railway.model.Train;
import com.railway.util.UserSession;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ReservationForm extends JFrame implements ActionListener {
        Dashboard dashboard;
    JTextField nameField;
    JTextField ageField;
    JComboBox<String> dayBox;
    JComboBox<String> monthBox;
    JComboBox<String> yearBox;
    JComboBox<String> sourceBox;
    JComboBox<String> destinationBox;
    JComboBox<String> classBox;
    JLabel fareLabel;
    JButton searchButton;
    JButton reserveButton;
    JButton backButton;
    JTable trainTable;
    JTextField journeyDateField;
    DefaultTableModel model;
    List<Train> currentTrains;
    public ReservationForm(Dashboard dashboard) {
    this.dashboard = dashboard;
        setTitle("Ticket Reservation");
       ImageIcon icon =new ImageIcon("images/train.png");
setIconImage(icon.getImage());
        setSize(550, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setBackground(
        new Color(235, 243, 252));
        panel.setLayout(null);
        JLabel title = new JLabel("Reservation Form");
        title.setFont(
        new java.awt.Font("Arial",java.awt.Font.BOLD,24));
        title.setBounds(150, 20, 300, 40);
        panel.add(title);
        JLabel nameLabel =new JLabel("Passenger Name:");
        nameLabel.setBounds(50, 90, 120, 25);
        panel.add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(200, 90, 200, 25);
        panel.add(nameField);
        JLabel ageLabel =new JLabel("Age:");
        ageLabel.setBounds(50, 140, 120, 25);
        panel.add(ageLabel);
        ageField = new JTextField();
        ageField.setBounds(200, 140, 200, 25);
        panel.add(ageField);
JLabel dateLabel =new JLabel("Journey Date:");
dateLabel.setBounds( 50, 190, 120, 25);
panel.add(dateLabel);
String[] days = new String[31];
for(int i=0; i<31; i++){
    days[i] = String.valueOf(i+1);
}
dayBox = new JComboBox<>(days);
dayBox.setBounds( 200, 190, 60, 25);
panel.add(dayBox);
String[] months = {
        "01","02","03","04",
        "05","06","07","08",
        "09","10","11","12"
};
monthBox =new JComboBox<>(months);
monthBox.setBounds(270, 190, 60, 25);
panel.add(monthBox);
String[] years = {
        "2026",
        "2027",
        "2028"
};
yearBox = new JComboBox<>(years);
yearBox.setBounds( 340, 190, 80, 25);
panel.add(yearBox);
        JLabel sourceLabel = new JLabel("Source:");
        sourceLabel.setBounds(50, 240, 120, 25);
        panel.add(sourceLabel);
        String[] stations = {
                "Hyderabad",
                "Bangalore",
                "Chennai",
                "Visakhapatnam",
                "Kolkata"
        };
        sourceBox = new JComboBox<>(stations);
        sourceBox.setBounds(200, 240, 200, 25);
        panel.add(sourceBox);

JLabel destinationLabel = new JLabel("Destination:");
destinationLabel.setBounds(50, 300, 120, 25);
panel.add(destinationLabel);
destinationBox = new JComboBox<>(stations);
destinationBox.setBounds( 200, 300, 200, 25);
panel.add(destinationBox);
        searchButton = new JButton("Search Trains");
        searchButton.setBounds(150, 360, 180, 35);
        searchButton.addActionListener(this);
        panel.add(searchButton);
        model = new DefaultTableModel();
        model.setColumnIdentifiers(
                new String[]{
                        "Train No",
                        "Train Name",
                        "Departure",
                        "Arrival",
                        "Seats Left"
                });
        trainTable = new JTable(model);
        trainTable.getSelectionModel().addListSelectionListener( new ListSelectionListener() {
            @Override
            public void valueChanged( ListSelectionEvent e) {
                updateFare();
            }
        });
        JScrollPane pane = new JScrollPane(trainTable);
        pane.setBounds(50, 430, 430, 120);
        panel.add(pane);
        JLabel classLabel = new JLabel("Class:");
        classLabel.setBounds(50, 590, 120, 25);
        panel.add(classLabel);
        String[] classes = {
                "Sleeper",
                "AC3",
                "AC2",
                "AC1"
        };
        classBox = new JComboBox<>(classes);
        classBox.setBounds(200, 590, 150, 25);
        classBox.addActionListener(this);
        panel.add(classBox);
        fareLabel = new JLabel("Fare: ₹0");
        fareLabel.setFont( new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        fareLabel.setBounds(370, 590, 150, 25);
        panel.add(fareLabel);
        reserveButton = new JButton("Reserve Ticket");
        reserveButton.setBounds(150, 660, 180, 40);
        reserveButton.setBackground(new Color(0, 102, 204));
        reserveButton.setForeground(Color.WHITE);
        reserveButton.setFocusPainted(false);
        reserveButton.addActionListener(this);
        panel.add(reserveButton);
        backButton = new JButton("Back");
        backButton.setBounds(350, 660, 100, 40);
        backButton.setBackground(new Color(60, 60, 60));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dashboard.setVisible(true);
                dispose();
            }
        });
        panel.add(backButton);
        add(panel);
        setVisible(true);
    }
    public void updateFare() {
    int selectedRow = trainTable.getSelectedRow();
    if(selectedRow == -1) {
        fareLabel.setText("Fare: ₹0");
        return;
    }
    String trainNo =
        trainTable.getValueAt(
                selectedRow,
                0).toString();

int baseFare = 400;
if(trainNo.equals("12727")) {
    baseFare = 450;
}
else if(trainNo.equals("12615")) {
    baseFare = 650;
}
else if(trainNo.equals("17210")) {
    baseFare = 500;
}
else if(trainNo.equals("12841")) {
    baseFare = 700;
}
else if(trainNo.equals("12604")) {
    baseFare = 600;
}
else if(trainNo.equals("16032")) {
    baseFare = 550;
}
else if(trainNo.equals("18046")) {
    baseFare = 850;
}
else if(trainNo.equals("12864")) {
    baseFare = 900;
}
else if(trainNo.equals("12028")) {
    baseFare = 1200;
}
else if(trainNo.equals("12608")) {
    baseFare = 650;
}
else if(trainNo.equals("16521")) {
    baseFare = 500;
}
else if(trainNo.equals("18464")) {
    baseFare = 950;
}
else if(trainNo.equals("18568")) {
    baseFare = 1000;
}
else if(trainNo.equals("12840")) {
    baseFare = 800;
}
else if(trainNo.equals("12666")) {
    baseFare = 850;
}
else if(trainNo.equals("12740")) {
    baseFare = 550;
}
else if(trainNo.equals("17015")) {
    baseFare = 600;
}
    String classType = classBox.getSelectedItem().toString();
    int fare = baseFare;
    if(classType.equals("Sleeper")) {
        fare = baseFare;
    }
    else if(classType.equals("AC3")) {
        fare = baseFare + 400;
    }
    else if(classType.equals("AC2")) {
        fare = baseFare + 800;
    }
    else if(classType.equals("AC1")) {
        fare = baseFare + 1500;
    }
    fareLabel.setText("Fare: ₹" + fare);
}
public void generatePDF(Reservation r)
        throws Exception {
    Document document =new Document();
    PdfWriter.getInstance(
            document,
            new FileOutputStream("C:\\Users\\Manaswinni\\Downloads\\Ticket_" +r.getPnrNumber()+ ".pdf"));
    document.open();
    com.itextpdf.text.Font titleFont =new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA,
        20,com.itextpdf.text.Font.BOLD);
    Paragraph title = new Paragraph( "RAILWAY TICKET",titleFont);
    title.setAlignment( Element.ALIGN_CENTER);
    document.add(title);
    document.add( new Paragraph(" "));
    document.add(new Paragraph( "PNR Number : " + r.getPnrNumber()));
    document.add(new Paragraph( "Passenger : " + r.getPassengerName()));
    document.add(new Paragraph( "Train Number : " + r.getTrainNumber()));
    document.add(new Paragraph("Journey : " +r.getSourceStation() + " → " + r.getDestinationStation()));
    document.add(new Paragraph( "Journey Date : " +r.getJourneyDate()));
    document.add(new Paragraph( "Class : " + r.getClassType()));
    document.add(new Paragraph( "Seat : " + r.getSeatNumber()));
    document.add(new Paragraph( fareLabel.getText()));
    document.add( new Paragraph(" "));
    document.add(new Paragraph( "Booking Confirmed ✅"));
    document.close();
    JOptionPane.showMessageDialog(
            this,
            "PDF Ticket Downloaded!");
}

    @Override
public void actionPerformed(ActionEvent e) {
    if(e.getSource() == searchButton) {
        model.setRowCount(0);
String source =sourceBox.getSelectedItem().toString();
String destination = destinationBox.getSelectedItem().toString();
if(source.equals(destination)) {
    JOptionPane.showMessageDialog(
            this,
            "Source and Destination cannot be same!");
    return;
}
model.setRowCount(0);
if(source.equals(destination)) {
    JOptionPane.showMessageDialog(
            this,
            "Source and Destination cannot be same!");
    return;
}
if(source.equals("Hyderabad")
        && destination.equals("Bangalore")) {
    model.addRow(new Object[]{
            "12727",
            "Godavari Express",
            "06:00 AM",
            "02:00 PM",
            120
    });
    model.addRow(new Object[]{
            "12615",
            "GT Express",
            "09:00 AM",
            "06:00 PM",
            100
    });
    model.addRow(new Object[]{
            "17210",
            "Bangalore Express",
            "11:00 AM",
            "09:00 PM",
            150
    });
}
else if(source.equals("Hyderabad")
        && destination.equals("Chennai")) {
    model.addRow(new Object[]{
            "12841",
            "Coromandel Express",
            "07:00 AM",
            "05:00 PM",
            80
    });
    model.addRow(new Object[]{
            "12604",
            "Chennai Mail",
            "10:00 AM",
            "08:00 PM",
            95
    });
    model.addRow(new Object[]{
            "16032",
            "Andhra Express",
            "01:00 PM",
            "10:00 PM",
            60
    });
}
else if(source.equals("Hyderabad")
        && destination.equals("Kolkata")) {
    model.addRow(new Object[]{
            "18046",
            "East Coast Express",
            "05:00 AM",
            "11:00 PM",
            60
    });
    model.addRow(new Object[]{
            "12864",
            "Howrah Express",
            "08:00 AM",
            "02:00 AM",
            75
    });
}
else if(source.equals("Bangalore")
        && destination.equals("Chennai")) {
    model.addRow(new Object[]{
            "12028",
            "Shatabdi Express",
            "06:00 AM",
            "11:00 AM",
            85
    });
    model.addRow(new Object[]{
            "12608",
            "Lalbagh Express",
            "09:00 AM",
            "03:00 PM",
            99
    });
    model.addRow(new Object[]{
            "16521",
            "Kaveri Express",
            "01:00 PM",
            "08:00 PM",
            100
    });
}
else if(source.equals("Bangalore")
        && destination.equals("Visakhapatnam")) {
    model.addRow(new Object[]{
            "18464",
            "Prashanti Express",
            "05:30 AM",
            "10:00 PM",
            110
    });
    model.addRow(new Object[]{
            "18568",
            "Vizag Express",
            "09:00 AM",
            "01:00 AM",
            140
    });
}
else if(source.equals("Chennai")
        && destination.equals("Kolkata")) {
    model.addRow(new Object[]{
            "12840",
            "Mail Express",
            "04:00 AM",
            "09:00 PM",
            90
    });
    model.addRow(new Object[]{
            "12666",
            "Howrah Mail",
            "07:00 AM",
            "11:00 PM",
            85
    });
        }
else if(source.equals("Visakhapatnam")
        && destination.equals("Hyderabad")) {
    model.addRow(new Object[]{
            "12740",
            "Simhadri Express",
            "06:00 AM",
            "03:00 PM",
            70
    });
    model.addRow(new Object[]{
            "17015",
            "Visakha Express",
            "10:00 AM",
            "08:00 PM",
            65
    });
}
else {
    model.addRow(new Object[]{
            "12001",
            "Intercity Express",
            "08:00 AM",
            "04:00 PM",
            135
    });
    model.addRow(new Object[]{
            "12699",
            "Superfast Express",
            "11:00 AM",
            "08:00 PM",
            120
    });
}
}
    if(e.getSource() == backButton) {
    dashboard.setVisible(true);
    dispose();
}
    else if(e.getSource() == reserveButton) {
        try {
            String classType =classBox.getSelectedItem().toString();
            String coach = "";
            if(classType.equals("Sleeper")) {
                coach = "S";
            } else if(classType.equals("AC3")) {
                coach = "B";
            } else if(classType.equals("AC2")) {
                coach = "A";
            } else {
                coach = "H";
            }
            int coachNo =(int)(Math.random() * 5) + 1;
            int seatNo =(int)(Math.random() * 72) + 1;
            String seat =coach + coachNo + "-" + seatNo;
            Reservation r = new Reservation();
            r.setUsername(UserSession.username);
            r.setSeatNumber(seat);
            r.setClassType(classType);
            r.setPassengerName(nameField.getText());
            r.setAge(Integer.parseInt(ageField.getText()));
            r.setTrainNumber(model.getValueAt(trainTable.getSelectedRow(),0).toString());
            String date =
                    yearBox.getSelectedItem()
                    + "-"
                    + monthBox.getSelectedItem()
                    + "-"
                    + dayBox.getSelectedItem();
            r.setJourneyDate(java.sql.Date.valueOf(date));
            r.setSourceStation(sourceBox.getSelectedItem().toString());
            r.setDestinationStation(destinationBox.getSelectedItem().toString());
            ReservationDAO dao = new ReservationDAO();
          int day =
        Integer.parseInt(
                dayBox
                .getSelectedItem()
                .toString());

int month =
        Integer.parseInt(
                monthBox
                .getSelectedItem()
                .toString());

int year =
        Integer.parseInt(
                yearBox
                .getSelectedItem()
                .toString());

java.time.LocalDate selectedDate =
        java.time.LocalDate.of(
                year,
                month,
                day);

java.time.LocalDate today =
        java.time.LocalDate.now();

if(selectedDate.isBefore(today)
        || selectedDate.isEqual(today)) {

    JOptionPane.showMessageDialog(
            this,
            "Please select a future date!");

    return;
}
            boolean status = dao.addReservation(r);
            if(status) {
                int selectedRow =
        trainTable.getSelectedRow();
        int seats = Integer.parseInt(
        model.getValueAt(
                selectedRow,
                4).toString());
model.setValueAt(
        seats - 1,
        selectedRow,
        4);
                dashboard.loadReservations();
                String receipt =
                "--------------------------------\n" +
                "      TICKET RECEIPT\n" +
                "--------------------------------\n\n" +
                "PNR Number : " +
                r.getPnrNumber() + "\n\n" +
                "Passenger : " +
                r.getPassengerName() + "\n\n" +
                "Train No : " +
                r.getTrainNumber() + "\n\n" +
                "Journey : " +
                r.getSourceStation()
                + " → " +
                r.getDestinationStation()
                + "\n\n" +
                "Journey Date : " +
                r.getJourneyDate() + "\n\n" +
                "Class : " +
                r.getClassType() + "\n\n" +
                "Seat : " +
                r.getSeatNumber() + "\n\n" +
                fareLabel.getText() + "\n\n" +
                "--------------------------------\n" +
                "Booking Confirmed ✅\n" +
                "--------------------------------";
                JOptionPane.showMessageDialog(
                        this,
                        receipt
                );
                generatePDF(r);
                nameField.setText("");
                ageField.setText("");
                model.setRowCount(0);
                fareLabel.setText("Fare: ₹0");
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Reservation Failed!");
            }
        }
        catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Data!");
        }
    }
    else if(e.getSource() == classBox) {
        updateFare();
    }
}
        }

