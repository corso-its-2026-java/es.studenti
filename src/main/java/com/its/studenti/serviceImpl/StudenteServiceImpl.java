package com.its.studenti.serviceImpl;

import com.its.studenti.entity.Studente;
import com.its.studenti.service.StudenteService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudenteServiceImpl implements StudenteService {

    private List<Studente> studenti = new ArrayList<>();
    public StudenteServiceImpl() {
        Studente studente = new Studente();
        studente.setId(1);
        studente.setNome("Ach");
        studente.setCorso("Spring boot");
        studenti.add(studente);

        Studente studente2 = new Studente();
        studente2.setId(2);
        studente2.setNome("Ale");
        studente2.setCorso("Spring boot");
        studenti.add(studente2);


    }
    @Override
    public List<Studente> getAll() {
        return studenti;
    }

    @Override
    public String create(Studente studente) {

        String msg = "";
        boolean StudenteTrovato = false;
        if (studente != null) {

            for (Studente studenteLista : studenti) {
                if (studente.getId() == studenteLista.getId()) {
                    msg = "Impossibile registrare 2 studenti con lo stesso Id";
                    StudenteTrovato = true;
                    break;
                }
            }


            if (studente.getNome() != null && studente.getCorso() != null && studente.getId() > 0) {
                studenti.add(studente);
                msg = "Studente registrato con successo";
            }



        } else {
            msg = "impossibile registrare studente";
        }
        return msg;
    }
}
