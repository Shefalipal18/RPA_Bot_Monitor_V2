package msl.rpamonitoring.application.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import msl.rpamonitoring.application.Entity.Process;

@Repository
public interface ProcessRepository extends JpaRepository<Process,Long> {

}
