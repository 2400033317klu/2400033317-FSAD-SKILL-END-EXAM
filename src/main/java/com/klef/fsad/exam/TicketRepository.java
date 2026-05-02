package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface TicketRepository extends JpaRepository<Ticket, Integer>
{
    // 🔹 HQL Update using positional parameters
    @Transactional
    @Modifying
    @Query("update Ticket set name=?1, status=?2 where id=?3")
    int updateTicket(String name, String status, int id);
}