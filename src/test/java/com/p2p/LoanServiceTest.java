package com.p2p;

import com.p2p.domain.*;
import com.p2p.service.LoanService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
public class LoanServiceTest {
    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {

        // =====================================================
// SCENARIO:
// Borrower tidak terverifikasi (KYC = false)
// Ketika borrower mengajukan pinjaman
// Maka sistem harus menolak dengan melempar exception
// =====================================================

// =========================
// Arrange (Initial Condition)
// =========================
// Borrower belum lolos proses KYC
        Borrower borrower = new Borrower(false, 700);

// Service untuk pengajuan loan
        LoanService loanService = new LoanService();

// Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

// =========================
// Act (Action)
// =========================
// Borrower mencoba mengajukan loan
        Executable action = () -> {
            loanService.createLoan(borrower, amount);
        };

// =========================
// Assert (Expected Result)
// =========================
        assertThrows(IllegalStateException.class, action);

    }

    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative(){

        // =====================================================
        // SCENARIO:
        // Borrower terverifikasi (KYC = true)
        // Ketika borrower mengajukan pinjaman dengan jumlah 0 atau negatif
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower sudah lolos proses KYC
        Borrower borrower= new Borrower(true, 700);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // =========================
        // Act (Action)
        // =========================
        // Borrower mencoba mengajukan loan dengan jumlah 0
        BigDecimal zeroAmount = BigDecimal.ZERO;
        Executable zeroAction = () -> loanService.createLoan(borrower, zeroAmount);

        // Borrower mencoba mengajukan loan dengan jumlah negatif
        BigDecimal negativeAmount = BigDecimal.valueOf(-1000);
        Executable negativeAction = () -> loanService.createLoan(borrower, negativeAmount);

        // =========================
        // Assert (Expected Result)
        assertThrows(IllegalArgumentException.class, zeroAction);
        assertThrows(IllegalArgumentException.class, negativeAction);

    }

    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {

        // =====================================================
        // SCENARIO:
        // Borrower terverifikasi (KYC = true) dengan credit score tinggi (>= 600)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menyetujui pinjaman tersebut
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower sudah lolos proses KYC dengan credit score tinggi
        Borrower borrower = new Borrower(true, 700);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act (Action)
        // =========================
        Loan loan = loanService.createLoan(borrower, amount);

        // =========================
        // Assert (Expected Result)
        assertEquals(Loan.Status.APPROVED, loan.getStatus());
    }

    @Test
    void shouldRejectLoanWhenCreditScoreLow() {

        // =====================================================
        // SCENARIO:
        // Borrower terverifikasi (KYC = true) dengan credit score rendah (< 600)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menolak pinjaman tersebut
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower sudah lolos proses KYC dengan credit score rendah
        Borrower borrower = new Borrower(true, 500);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act (Action)
        Loan loan = loanService.createLoan(borrower, amount);

        // =========================
        // Assert (Expected Result)
        assertEquals(Loan.Status.REJECTED, loan.getStatus());
    }
}

