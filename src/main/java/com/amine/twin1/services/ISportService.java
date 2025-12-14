package com.amine.twin1.services;

import com.amine.twin1.entities.Category;
import com.amine.twin1.entities.SportEvent;
import com.amine.twin1.entities.SportType;
import com.amine.twin1.entities.User;

import java.util.List;

public interface ISportService {

    User addUser(User u);

    SportEvent addSportEventAndTicket(SportEvent s);

    void assignSportEventToUser(List<SportType> types, Long cin);

    float calculateTotalSpent(String name, Category category);

    void unassignTicketFromSportEvent(List<Category> categories, SportType type);

    void getStatusUpdated();
}
