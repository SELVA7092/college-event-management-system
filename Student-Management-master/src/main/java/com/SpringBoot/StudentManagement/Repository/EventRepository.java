package com.SpringBoot.StudentManagement.Repository;

import com.SpringBoot.StudentManagement.Model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long> {


    Optional<Event> findByTitleAndDateAndTime(String title, String date, String time);
}
