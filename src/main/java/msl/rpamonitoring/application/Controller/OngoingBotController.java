package msl.rpamonitoring.application.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import msl.rpamonitoring.application.Dto.BotDto;
import msl.rpamonitoring.application.Service.OngoingBotService;

@RestController
@RequestMapping("/ongoing-bots")
public class OngoingBotController {
    @Autowired
    private OngoingBotService ongoingBotService;

    @GetMapping
    public ResponseEntity<List<BotDto>> getOngoingBots() {
        List<BotDto> ongoingBots = ongoingBotService.getOngoingBots();
        return new ResponseEntity<>(ongoingBots, HttpStatus.OK);
    }
}
