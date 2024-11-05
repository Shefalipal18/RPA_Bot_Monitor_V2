package msl.rpamonitoring.application.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import msl.rpamonitoring.application.Dto.ProcessDto;
import msl.rpamonitoring.application.Service.ProcessService;
import msl.rpamonitoring.application.Entity.Process;

@RestController
@RequestMapping("/process")
public class ProcessController {
    @Autowired
    private ProcessService processService;

     @PostMapping("/add/{userId}")
    public ResponseEntity<Process> addProcess(@PathVariable Long userId,@RequestBody ProcessDto processDtO){
            Process newProcess = processService.addProcess(processDtO, userId);
            return new ResponseEntity<>(newProcess,HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Process>> getAllProcesses() {
        List<Process> processes = processService.getAllProcesses();
        return new ResponseEntity<>(processes, HttpStatus.OK);
    }
}
