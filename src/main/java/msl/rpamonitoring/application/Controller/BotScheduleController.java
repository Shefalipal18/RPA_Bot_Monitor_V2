package msl.rpamonitoring.application.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import msl.rpamonitoring.application.Dto.BotScheduleDto;
import msl.rpamonitoring.application.Entity.BotSchedule;
import msl.rpamonitoring.application.Service.BotScheduleService;

@RestController
@RequestMapping("/bot-schedule")
public class BotScheduleController {

    @Autowired
    private BotScheduleService botScheduleService;

    @PostMapping("/add-schedule")
    public ResponseEntity<BotSchedule> addBotSchedule(@RequestBody BotScheduleDto botScheduleDto) {
        BotSchedule newBotSchedule = botScheduleService.createBotSchedule(botScheduleDto);
        return new ResponseEntity<>(newBotSchedule,HttpStatus.CREATED);
    }
}
