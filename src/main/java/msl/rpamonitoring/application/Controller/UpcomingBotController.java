package msl.rpamonitoring.application.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import msl.rpamonitoring.application.Dto.BotDto;
import msl.rpamonitoring.application.Service.UpcomingBotService;

@RestController
@RequestMapping("/upcoming-bots")
public class UpcomingBotController {
    @Autowired
    private UpcomingBotService upComingBotService;

    @GetMapping
    public ResponseEntity<List<BotDto>> getUpcomingBots() {
        List<BotDto> upcomingBots = upComingBotService.getUpcomingBots();
        return new ResponseEntity<>(upcomingBots, HttpStatus.OK);
    }

}
