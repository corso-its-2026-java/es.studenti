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

        Studente studente3 = new Studente();

        studente3.setId(3);
        studente3.setNome("Gio");
        studente3.setCorso("Spring boot");
        studenti.add(studente3);
    }
    @Override
    public List<Studente> getAll() {
        return studenti;
    }
}
