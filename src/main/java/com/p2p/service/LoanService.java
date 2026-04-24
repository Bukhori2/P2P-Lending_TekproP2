package com.p2p.service;
import com.p2p.domain.*;
import java.math.BigDecimal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoanService {
    private static final Logger logger = LogManager.getLogger(LoanService.class);
    public Loan createLoan(Borrower borrower, BigDecimal amount) {

        logger.info("Creating loan request for borrower");

        // =========================
        // VALIDASI UTAMA (TC-01)
        // =========================
        // Jika borrower belum terverifikasi,
        // maka proses harus dihentikan
        validateBorrower(borrower);
        logger.info("Borrower validated");

        // Jika jumlah pinjaman tidak valid (0 atau negatif),
        // maka proses harus dihentikan
        validateAmount(amount);
        logger.info("Amount validated: {}", amount);

        // Membuat objek loan baru
        Loan loan = new Loan();
        // =========================
        // LOGIC SEDERHANA (sementara)
        // =========================
        // Jika credit score tinggi → APPROVED
        // Jika tidak → REJECTED
        loan.evaluate(borrower);
        logger.info("Loan evaluation completed. Status: {}", loan.getStatus());

        return loan;
    }

    // Private Validation Methods

    private void validateBorrower(Borrower borrower) {
        if (!borrower.canApplyLoan()) {
            logger.warn("Borrower not verified");
            throw new IllegalStateException("Borrower not verified");
        }
    }

    private void validateAmount(BigDecimal amount) {
        if (!Loan.greaterThanZero(amount)) {
            logger.error("Invalid loan amount: {}", amount);
            throw new IllegalArgumentException("Loan amount must be greater than zero");
        }
    }

}
