package msl.rpamonitoring.application.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import msl.rpamonitoring.application.Entity.Organisation;

public interface OrganisationRepository extends JpaRepository<Organisation,Long> {

}
