package com.pfe.challenge.scheduler;

import com.pfe.challenge.Service.implimentation.GagnantService;
import com.pfe.challenge.Service.implimentation.GainAttributionService;
import com.pfe.challenge.Service.implimentation.NotificationService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TacheAutomatique {

@Autowired
    NotificationService notificationService;
    @Autowired
    private GagnantService gagnantService;
    @Autowired
    private GainAttributionService gainAttributionService;
   /** @Transactional
    @Scheduled(fixedRate = 100000)
    public void lancerTacheAutomatique() {
        System.out.println("Tâche automatique exécutée à " + java.time.LocalTime.now());
String ch ;
ch="Challenge_juillet";
        gagnantService.enregistrerGagnants(ch);

        try {
            Thread.sleep(5000); // Attendre 5 secondes (5000 ms)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Pause interrompue");
        }
        System.out.println("Tâche automatique exécutée à 1'");
        long id =8;
        gainAttributionService.attribuerGainsParRole(id);
    }
    @Scheduled(cron = "0 14 13 * * *")//  pour 9h du matin
    public void envoyerEmailsClassement(){
        notificationService.envoyerEmailsClassement();
    }**/

}
