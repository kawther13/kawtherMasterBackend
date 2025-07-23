package com.pfe.challenge.Controller;

import com.pfe.challenge.Model.Concerner;
import com.pfe.challenge.Service.implimentation.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notification")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class NotificationControllor {
    @Autowired
    private NotificationService notificationService;

    @PostMapping("/send")
    public void sendNotification(@RequestParam Long challengeId,
                                 @RequestParam String titre,
                                 @RequestParam String message) {
        notificationService.notifyUsersOfNewChallenge(challengeId, titre, message);
    }

    @PostMapping("/respond")
    public void respondToNotification(@RequestParam Long notificationId,
                                      @RequestParam String reponse) {
        notificationService.traiterReponse(notificationId, reponse);
    }

}
