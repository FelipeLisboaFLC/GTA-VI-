package com.dest1.GTA_VI.repositories;

import com.dest1.GTA_VI.entities.GTAVI;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GTAVIRepository extends JpaRepository<GTAVI, Integer> {


}
