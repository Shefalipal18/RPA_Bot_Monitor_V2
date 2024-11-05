package msl.rpamonitoring.application.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import msl.rpamonitoring.application.Dto.BotDto;

@Service
public class NotificationService {
    @Autowired
    private UpcomingBotService upcomingBotService;
    
    @Autowired
    private NotificationSenderService notificationSenderService;

    private Set<Long> sentNotifications = new HashSet<>();

     @Scheduled(fixedRate = 60000)
    public void sendNotifications() {
        List<BotDto> upcomingBots = upcomingBotService.getUpcomingBots();

        for (BotDto bot : upcomingBots) {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime notificationTime = LocalDateTime.of(bot.getDate(), bot.getNotificationTime());
            // System.out.println(bot);
             if (notificationTime.equals(now) && !sentNotifications.contains(bot.getProcessId())) {
                notificationSenderService.sendNotification(bot);
                sentNotifications.add(bot.getProcessId()); 
            }
        }
    }

}
