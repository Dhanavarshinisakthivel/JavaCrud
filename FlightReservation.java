import java.awt.*;
import java.awt.event.*;

public class FlightReservation {
    public static void main(String[] args) {
        Frame frame = new Frame("Flight Reservation System");
        frame.setSize(600, 400);
        frame.setLayout(null);

        Label nameLabel = new Label("Name:");
        nameLabel.setBounds(50, 50, 100, 25);
        frame.add(nameLabel);

        TextField nameField = new TextField();
        nameField.setBounds(150, 50, 150, 25);
        frame.add(nameField);

        Label flightNumberLabel = new Label("Flight No:");
        flightNumberLabel.setBounds(50, 90, 100, 25);
        frame.add(flightNumberLabel);

        TextField flightNumberField = new TextField();
        flightNumberField.setBounds(150, 90, 150, 25);
        frame.add(flightNumberField);

        Label departureLabel = new Label("Departure:");
        departureLabel.setBounds(50, 130, 100, 25);
        frame.add(departureLabel);

        TextField departureField = new TextField();
        departureField.setBounds(150, 130, 150, 25);
        frame.add(departureField);

        Label destinationLabel = new Label("Destination:");
        destinationLabel.setBounds(50, 170, 100, 25);
        frame.add(destinationLabel);

        TextField destinationField = new TextField();
        destinationField.setBounds(150, 170, 150, 25);
        frame.add(destinationField);

        Label dateLabel = new Label("Date:");
        dateLabel.setBounds(50, 210, 100, 25);
        frame.add(dateLabel);

        TextField dateField = new TextField();
        dateField.setBounds(150, 210, 150, 25);
        frame.add(dateField);

        Label passengersLabel = new Label("No. of Passengers:");
        passengersLabel.setBounds(50, 250, 150, 25);
        frame.add(passengersLabel);

        TextField passengersField = new TextField();
        passengersField.setBounds(200, 250, 150, 25);
        frame.add(passengersField);

        Button bookButton = new Button("Book");
        bookButton.setBounds(350, 50, 100, 30);
        frame.add(bookButton);

        Button cancelButton = new Button("Cancel");
        cancelButton.setBounds(350, 90, 100, 30);
        frame.add(cancelButton);

        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMessage("Booking Confirmed", frame);
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMessage("Booking Cancelled", frame);
            }
        });

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0); // Properly exit the program
            }
        });

        frame.setVisible(true);
    }

    private static void showMessage(String message, Frame frame) {
        Dialog dialog = new Dialog(frame, "Message", true);
        dialog.setLayout(new FlowLayout());
        dialog.setSize(200, 100);

        Label label = new Label(message);
        dialog.add(label);

        Button okButton = new Button("OK");
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        dialog.add(okButton);

        dialog.setVisible(true);
    }
}