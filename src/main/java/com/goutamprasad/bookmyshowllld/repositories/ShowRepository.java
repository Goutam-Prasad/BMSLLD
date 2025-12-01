package com.goutamprasad.bookmyshowllld.repositories;

import com.goutamprasad.bookmyshowllld.models.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
}
