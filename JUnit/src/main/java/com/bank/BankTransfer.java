package com.bank;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankTransfer implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private String surname;
    private double amount;
    private String sourceAccountNumber;
    private String targetAccountNumber;
    private LocalDateTime transferDate;

    public BankTransfer(String name, String surname, double amount, 
                       String sourceNumber, String targetNumber) {
        this.name = name;
        this.surname = surname;
        this.amount = amount;
        this.sourceAccountNumber = sourceNumber;
        this.targetAccountNumber = targetNumber;
        this.transferDate = LocalDateTime.now();
    }

    public boolean doWireTransfer() {
        if (!isValidAccountNumber(sourceAccountNumber) || 
            !isValidAccountNumber(targetAccountNumber)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        return toFile();
    }

    private boolean isValidAccountNumber(String accountNumber) {
        String cleaned = accountNumber.replace("_", "");
        return cleaned.length() == 26 && cleaned.matches("\\d+");
    }

    private boolean toFile() {
        String fileName = createFileName();
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            oos.writeObject(this);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private String createFileName() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String dateStr = transferDate.format(formatter);
        return surname + "_" + dateStr + ".dat";
    }

    public static String displayFile(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(fileName))) {
            BankTransfer transfer = (BankTransfer) ois.readObject();
            return transfer.toString();
        } catch (IOException | ClassNotFoundException e) {
            return "Error reading file: " + e.getMessage();
        }
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
            "Transfer Details:\n" +
            "Name: %s %s\n" +
            "Amount: %.2f\n" +
            "From: %s\n" +
            "To: %s\n" +
            "Date: %s",
            name, surname, amount, sourceAccountNumber, 
            targetAccountNumber, transferDate.format(formatter)
        );
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public double getAmount() { return amount; }
    public String getSourceAccountNumber() { return sourceAccountNumber; }
    public String getTargetAccountNumber() { return targetAccountNumber; }
    public LocalDateTime getTransferDate() { return transferDate; }
}
