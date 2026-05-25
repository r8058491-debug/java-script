package com.example.full.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.full.entity.FullEntity;

@Repository
public interface FullRepository extends JpaRepository<FullEntity,Integer>{
}
