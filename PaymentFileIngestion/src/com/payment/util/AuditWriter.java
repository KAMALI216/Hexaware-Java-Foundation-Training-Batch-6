package com.payment.util;

import com.payment.model.PaymentFailure;
import java.io.*;

public class AuditWriter implements AutoCloseable {

    private final BufferedWriter writer;

    public AuditWriter(String filePath) throws IOException {

        this.writer = new BufferedWriter(
                new FileWriter(filePath)
        );
    }

    public void writeFailure(PaymentFailure failure)
            throws IOException {

        writer.write(failure.toString());
        writer.newLine();
    }

    @Override
    public void close() throws IOException {

        writer.close();

        System.out.println("AuditWriter closed successfully");
    }
}