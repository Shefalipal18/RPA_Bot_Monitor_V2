package msl.rpamonitoring.application.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import msl.rpamonitoring.application.Entity.BotExecution;

@Repository
public interface BotExecutionRepository extends JpaRepository<BotExecution,Long> {

}
