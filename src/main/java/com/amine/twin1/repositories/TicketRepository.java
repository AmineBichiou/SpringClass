package com.amine.twin1.repositories;

import com.amine.twin1.entities.Category;
import com.amine.twin1.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Query("select sum(t.price) from Ticket t " +
            "where t.category = :category and " +
            "t.sportEvent in (select e from User u join u.sportEvents e where u.name = :name) " +
            "and t.status = false")
    float totalSpent(@Param("name") String name, @Param("category") Category category);
}
