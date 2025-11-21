package com.wzgai.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wzgai.Entity.RestaurantTimings;

@Repository
public interface RestaurantTimingsRepository extends JpaRepository<RestaurantTimings, Long> {

}
