package msl.rpamonitoring.application.Service;

import org.springframework.stereotype.Service;

import msl.rpamonitoring.application.Dto.BotDto;



@Service
public class NotificationSenderService {
    public void sendNotification(BotDto botdto) {
       System.out.println("Sending Notification for bot Id:"+botdto.getProcessId() +",ProcessName:"+ botdto.getProcessName()
       +",NotificationTime:"+botdto.getNotificationTime()+",Date:"+botdto.getDate());
    }
}
