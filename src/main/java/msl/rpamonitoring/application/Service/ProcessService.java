package msl.rpamonitoring.application.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import msl.rpamonitoring.application.Dto.ProcessDto;
import msl.rpamonitoring.application.Entity.User;
import msl.rpamonitoring.application.Repository.ProcessRepository;
import msl.rpamonitoring.application.Repository.UserRepository;
import msl.rpamonitoring.application.Entity.Process;
@Service
public class ProcessService {
    @Autowired
    private ProcessRepository processRepository;

    @Autowired
    private UserRepository userRepository;

     public Process addProcess(ProcessDto processDto, Long userId) {

        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        
               Process process = new Process();
               process.setProcessName(processDto.getProcessName());
               process.setCreatedAt(LocalDateTime.now());

               process.setExecutionTime(processDto.getExecutionTime());
               process.setCreatedBy(user);
               process.setActive(processDto.isActive());
               
               return processRepository.save(process);                            
    }

    public List<Process> getAllProcesses() {
        return processRepository.findAll();
    }
}
