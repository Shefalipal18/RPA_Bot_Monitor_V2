package msl.rpamonitoring.application.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import msl.rpamonitoring.application.Repository.OrganisationRepository;
import msl.rpamonitoring.application.Repository.ProjectRepository;
import msl.rpamonitoring.application.Repository.UserRepository;

@Service
public class OrganisationService {
    @Autowired
    private OrganisationRepository organisationRepository;

    @Autowired 
    private UserRepository userRepository;

    @Autowired
    private ProjectRepository projectRepository;

    // public Organisation createOrganisation(OrganisationDto organisationdto){

    // }
}
