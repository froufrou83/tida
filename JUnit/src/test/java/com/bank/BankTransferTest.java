package com.bank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

public class BankTransferTest {
    private BankTransfer transfer;
    private String testFileName;

    @BeforeEach
    public void setUp() {
        transfer = new BankTransfer(
            "Jan",
            "Kowalski",
            1000.50,
            "PL12_3456_7890_1234_5678_9012_3456",
            "PL98_7654_3210_9876_5432_1098_7654"
        );
    }

    @AfterEach
    public void cleanup() {
        if (testFileName != null) {
            File file = new File(testFileName);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    @Test
    public void testConstructor() {
        assertEquals("Jan", transfer.getName());
        assertEquals("Kowalski", transfer.getSurname());
        assertEquals(1000.50, transfer.getAmount(), 0.001);
        assertNotNull(transfer.getTransferDate());
    }

    @Test
    public void testValidAccountNumbers() {
        assertTrue(transfer.doWireTransfer());
    }

    @Test
    public void testInvalidSourceAccount() {
        BankTransfer invalidTransfer = new BankTransfer(
            "Jan", "Kowalski", 100.0,
            "PL123456", 
            "PL98_7654_3210_9876_5432_1098_7654"
        );
        assertFalse(invalidTransfer.doWireTransfer());
    }

    @Test
    public void testInvalidTargetAccount() {
        BankTransfer invalidTransfer = new BankTransfer(
            "Jan", "Kowalski", 100.0,
            "PL12_3456_7890_1234_5678_9012_3456",
            "INVALID"
        );
        assertFalse(invalidTransfer.doWireTransfer());
    }

    @Test
    public void testNegativeAmount() {
        BankTransfer negativeTransfer = new BankTransfer(
            "Jan", "Kowalski", -100.0,
            "PL12_3456_7890_1234_5678_9012_3456",
            "PL98_7654_3210_9876_5432_1098_7654"
        );
        assertFalse(negativeTransfer.doWireTransfer());
    }

    @Test
    public void testZeroAmount() {
        BankTransfer zeroTransfer = new BankTransfer(
            "Jan", "Kowalski", 0.0,
            "PL12_3456_7890_1234_5678_9012_3456",
            "PL98_7654_3210_9876_5432_1098_7654"
        );
        assertFalse(zeroTransfer.doWireTransfer());
    }

    @Test
    public void testToString() {
        String result = transfer.toString();
        assertTrue(result.contains("Jan"));
        assertTrue(result.contains("Kowalski"));
        assertTrue(result.contains("1000.50"));
    }

    @Test
    public void testFileCreationAndReading() {
        assertTrue(transfer.doWireTransfer());
        
        File dir = new File(".");
        File[] files = dir.listFiles((d, name) -> name.startsWith("Kowalski_"));
        assertNotNull(files);
        assertTrue(files.length > 0);
        
        testFileName = files[0].getName();
        String content = BankTransfer.displayFile(testFileName);
        assertTrue(content.contains("Jan"));
        assertTrue(content.contains("Kowalski"));
    }

    @Test
    public void testDisplayNonExistentFile() {
        String result = BankTransfer.displayFile("nonexistent.dat");
        assertTrue(result.contains("Error"));
    }
}
