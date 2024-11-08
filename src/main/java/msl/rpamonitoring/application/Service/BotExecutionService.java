package msl.rpamonitoring.application.Service;


import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import msl.rpamonitoring.application.Dto.BotExecutionDto;
import msl.rpamonitoring.application.Entity.BotExecution;

import msl.rpamonitoring.application.Entity.User;

import msl.rpamonitoring.application.Repository.BotExecutionRepository;
import msl.rpamonitoring.application.Repository.ProcessRepository;
import msl.rpamonitoring.application.Repository.UserRepository;
import msl.rpamonitoring.application.Entity.Process;

@Service
public class BotExecutionService {
    
    @Autowired
    private BotExecutionRepository botExecutionRepository;
    @Autowired
    private ProcessRepository processRepository;
    @Autowired
    private UserRepository userRepository;

    public BotExecution createBotExecution(BotExecutionDto botExecutionDto){
        Process process= processRepository.findById(botExecutionDto.getProcessId())
        .orElseThrow(()-> new RuntimeException("Process not Found"));

        User user= userRepository.findById(botExecutionDto.getUserId())
        .orElseThrow(()->new RuntimeException("User not found"));

        BotExecution botExecution= new BotExecution();

        botExecution.setStartTime(botExecutionDto.getStartTime());
        botExecution.setEndTime(botExecutionDto.getEndTime());
        botExecution.setNotiicationTime(botExecutionDto.getNotificationTime());

        botExecution.setProcess(process);

        
        botExecution.setAcceptedBy(user);
        botExecution.setRemarks(botExecutionDto.getRemarks());
        botExecution.setStatus(botExecutionDto.getStatus());
        botExecution.setCreatedAt(LocalDateTime.now());


        return botExecutionRepository.save(botExecution);


    }
    
    public List<BotExecution> getAllExecutedBot(){
        return botExecutionRepository.findAll();
    }

}
