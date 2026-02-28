package msl.rpamonitoring.application.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import msl.rpamonitoring.application.Dto.BotExecutionDto;
import msl.rpamonitoring.application.Dto.BotUpdationExecutionDto;
import msl.rpamonitoring.application.Entity.BotExecution;
import msl.rpamonitoring.application.Service.BotExecutionService;



@RestController
@RequestMapping("/executed-bots")
public class BotExecutionController {
    @Autowired
    private BotExecutionService botExecutionService;

    @PostMapping("/create")
    public ResponseEntity<BotExecution> createUser(@RequestBody BotExecutionDto botExecutionDto){
        BotExecution botExecution = botExecutionService.createBotExecution(botExecutionDto);
        return new ResponseEntity<>(botExecution,HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<BotExecution>> getAllExecutedBot(){
        List<BotExecution> botExecutions = botExecutionService.getAllExecutedBot();
        return new ResponseEntity<>(botExecutions,HttpStatus.OK );
    }

    @PutMapping("/update-status-remarks")
    public ResponseEntity<BotExecution> updateBotExecutionStatusAndRemarks(@RequestBody BotUpdationExecutionDto botUpdationExecutionDto) {
        BotExecution updatedBotExecution = botExecutionService.updateBot(botUpdationExecutionDto);
        return ResponseEntity.ok(updatedBotExecution);
    }

   
}
