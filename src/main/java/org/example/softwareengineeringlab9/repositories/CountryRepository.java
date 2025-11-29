package org.example.softwareengineeringlab9.repositories;

import jakarta.transaction.Transactional;
import org.example.softwareengineeringlab9.entities.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface CountryRepository extends JpaRepository<Country, Long> {
}
