package com.example.LibraryManagement.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.LibraryManagement.entity.Reader;

@Repository
public interface ReaderRepository extends JpaRepository<Reader, Long>{

}
