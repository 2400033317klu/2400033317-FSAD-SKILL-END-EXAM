package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ClientDemo implements CommandLineRunner
{
    @Autowired
    private TicketRepository repo;

    @Override
    public void run(String... args) throws Exception 
    {
        // 🔹 INSERT RECORD
        Ticket t = new Ticket();
        t.setId(1);
        t.setName("Bug Fix");
        t.setDate("2026-05-02");
        t.setStatus("Open");

        repo.save(t);
        System.out.println("Record Inserted");

        // 🔹 UPDATE USING HQL
        int rows = repo.updateTicket("Feature Update", "Closed", 1);

        System.out.println("Rows Updated: " + rows);
    }
}