package com.dariotintore.tesi;

import org.junit.*;
import static org.junit.Assert.*;


public class BankAccountTest {

    @Test
    public void afterInitialization_sequence_balanceIsAsExpected() {
        BankAccount acc = new BankAccount(100);
        acc.deposit(50);       
        acc.withdraw(20);       
        acc.deposit(70);         
        acc.applyFeePercent(2);  

        assertEquals(196, acc.getBalance());
    }
}
