package com.goutamprasad.bookmyshowllld.repositories;

import com.goutamprasad.bookmyshowllld.models.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {
}
