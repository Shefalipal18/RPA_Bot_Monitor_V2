package msl.rpamonitoring.application.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import msl.rpamonitoring.application.Entity.Project;

public interface ProjectRepository extends JpaRepository<Project,Long> {

}
