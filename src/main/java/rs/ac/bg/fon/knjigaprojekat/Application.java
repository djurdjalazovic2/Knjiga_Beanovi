/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.knjigaprojekat;

;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;
import rs.ac.bg.fon.knjigaprojekat.config.AppConfig;
import rs.ac.bg.fon.knjigaprojekat.domain.Izdavac;
import rs.ac.bg.fon.knjigaprojekat.domain.Pisac;
import rs.ac.bg.fon.knjigaprojekat.dto.KnjigaDto;
import rs.ac.bg.fon.knjigaprojekat.exceptions.BookDoesntExistException;
import rs.ac.bg.fon.knjigaprojekat.exceptions.BookExistsException;
import rs.ac.bg.fon.knjigaprojekat.service.KnjigaService;

/**
 *
 * @author admin
 */
@Component
public class Application {

    private KnjigaService knjigaJpaService;
    private KnjigaService knjigaSpringService;

    @Autowired
    public Application(@Qualifier("jpa-service") KnjigaService knjigaJpaService, @Qualifier("spring-service") KnjigaService knjigaSpringService) {
        this.knjigaJpaService = knjigaJpaService;
        this.knjigaSpringService = knjigaSpringService;
    }

    public static void main(String[] args) {
        ApplicationContext container = new AnnotationConfigApplicationContext(AppConfig.class);
        Application app = container.getBean(Application.class);

        Pisac p1 = new Pisac();
        p1.setPisacId(Long.valueOf(1));
        Pisac p2 = new Pisac();
        p2.setPisacId(Long.valueOf(2));
        Izdavac i1 = new Izdavac();
        i1.setIzdavacId(Long.valueOf(1));
        Izdavac i2 = new Izdavac();
        i2.setIzdavacId(Long.valueOf(2));
        KnjigaDto dtoJpa = new KnjigaDto(Long.valueOf(5),
                "knjiga1",
                Long.valueOf(2024),
                Long.valueOf(323),
                p1, i1);
        KnjigaDto dtoSpring = new KnjigaDto(Long.valueOf(6),
                "knjiga2",
                Long.valueOf(2025),
                Long.valueOf(3232),
                p2, i2);
        KnjigaDto knjigaZaBrisanje = new KnjigaDto();
        knjigaZaBrisanje.setKnjigaId(Long.valueOf(2));

        System.out.println("");
        System.out.println("Uneti: 1-jpa save, 2-jpa delete, 3-spring save, 4- spring delete");
        Scanner sc = new Scanner(System.in);
        int input = Integer.parseInt(sc.next().trim());

        if (input == 1) {
            app.saveJpaKnjiga(dtoJpa);
        }
        if (input == 2) {
            app.deleteJpaKnjiga(knjigaZaBrisanje);
        }
        if (input == 3) {
            app.saveSpringKnjiga(dtoSpring);
        }
        if (input == 4) {
            app.deleteSpringKnjiga(knjigaZaBrisanje);
        }

    }

    private void saveJpaKnjiga(KnjigaDto dtoJpa) {
        try {
            knjigaJpaService.save(dtoJpa);
        } catch (BookExistsException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void deleteJpaKnjiga(KnjigaDto knjigaZaBrisanje) {
        try {
            knjigaJpaService.delete(knjigaZaBrisanje);
        } catch (BookDoesntExistException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void saveSpringKnjiga(KnjigaDto dtoSpring) {
        try {
            knjigaSpringService.save(dtoSpring);
        } catch (BookExistsException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void deleteSpringKnjiga(KnjigaDto knjigaZaBrisanje) {
        try {
            knjigaSpringService.delete(knjigaZaBrisanje);
        } catch (BookDoesntExistException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
