package msl.rpamonitoring.application.Repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import msl.rpamonitoring.application.Entity.BotSchedule;
import msl.rpamonitoring.application.Entity.Process; 

@Repository
public interface BotScheduleRepository extends JpaRepository<BotSchedule,Long> {
    @Query("SELECT b FROM BotSchedule b WHERE b.isActive = true")
    List<BotSchedule> findAllActive();

    Optional<BotSchedule> findByProcess(Process process);
}
