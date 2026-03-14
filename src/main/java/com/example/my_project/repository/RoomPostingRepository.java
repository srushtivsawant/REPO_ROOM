package com.example.my_project.repository;

import com.example.my_project.entity.RoomPosting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomPostingRepository extends JpaRepository<RoomPosting, Long> {
    // Standard save() method is enough
}
