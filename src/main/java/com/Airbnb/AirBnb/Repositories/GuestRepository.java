package com.Airbnb.AirBnb.Repositories;

import com.Airbnb.AirBnb.Dto.GuestDTO;
import com.Airbnb.AirBnb.Entities.GuestEntity;
import com.Airbnb.AirBnb.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<GuestEntity, Long> {
    List<GuestDTO> findByUser(UserEntity user);
}