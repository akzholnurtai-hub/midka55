package com.akzhol.demo2.repository;

import com.akzhol.demo2.entity.NationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NationRepo extends JpaRepository<NationEntity,Long> {
}
