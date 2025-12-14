package com.amine.twin1.services;

import com.amine.twin1.entities.*;
import com.amine.twin1.repositories.SportEventRepository;
import com.amine.twin1.repositories.TicketRepository;
import com.amine.twin1.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class SportService implements ISportService {

    final UserRepository userRepo;
    final SportEventRepository eventRepo;
    final TicketRepository ticketRepo;



    @Override
    public User addUser(User u) {
        return userRepo.save(u);
    }

    // 2) Add SportEvent and its tickets
    @Override
    public SportEvent addSportEventAndTicket(SportEvent s) {
        for (Ticket t : s.getTickets()) {
            t.setSportEvent(s);
        }
        return eventRepo.save(s);

    }

    @Override
    public void assignSportEventToUser(List<SportType> types, Long cin) {
        User u = userRepo.findByCin(cin);
        u.setSportEvents(eventRepo.findByTypeIn(types));
        userRepo.save(u);

    }


    // 4) Total Spent
    @Override
    public float calculateTotalSpent(String name, Category category) {

        return ticketRepo.totalSpent(name, category);
    }

    // 5) Unassign tickets from an event
    @Override
    public void unassignTicketFromSportEvent(List<Category> categories, SportType type) {
        SportEvent e = eventRepo.findByType(type);

        for (Ticket t : e.getTickets()) {
            if (categories.contains(t.getCategory())) {
                t.setStatus(false);
                ticketRepo.save(t);
            }
        }
    }

    // 6) Scheduler update
    @Override
    @Scheduled(fixedRate = 30000)
    public void getStatusUpdated() {
        List<Ticket> tickets = ticketRepo.findAll();
        for (Ticket t : tickets) {
            if (!t.isStatus()) t.setStatus(true);
            ticketRepo.save(t);
        }
    }


}
