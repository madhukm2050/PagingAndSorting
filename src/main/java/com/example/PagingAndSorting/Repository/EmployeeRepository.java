package com.example.PagingAndSorting.Repository;


import com.example.PagingAndSorting.Entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends PagingAndSortingRepository<EmployeeEntity, Long> , JpaRepository<EmployeeEntity, Long> {

}
