package com.pfe.challenge.Controller;

import com.pfe.challenge.Service.implimentation.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class WebSocketNotificationController {

    @Autowired
    private NotificationService notificationService;

    @MessageMapping("/send-invitation")
    public void sendNotificationToAll(Map<String, Object> data) {
        try {
            Long challengeId = Long.parseLong(data.get("challengeId").toString());
            String titre = data.get("titre").toString();
            String message = data.get("message").toString();

            notificationService.notifyUsersOfNewChallenge(challengeId, titre, message);
        } catch (Exception e) {
            System.err.println("❌ Erreur WebSocket : " + e.getMessage());
            throw new RuntimeException("Erreur lors de l'envoi de la notification : " + e.getMessage());
        }
    }

    @MessageMapping("/respond")
    public void respondToNotification(Map<String, Object> data) {
        try {
            Long notificationId = Long.parseLong(data.get("notificationId").toString());
            String reponse = data.get("reponse").toString();

            notificationService.traiterReponse(notificationId, reponse);
        } catch (Exception e) {
            System.err.println("❌ Erreur WebSocket lors de la réponse : " + e.getMessage());
            throw new RuntimeException("Erreur lors de la réponse à la notification : " + e.getMessage());
        }
    }
}


