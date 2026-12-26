package org.example.Service;

import org.example.Dao.GenericDao;
import org.example.Dao.GenericJPADao;
import org.example.Entity.Auteur;
import org.example.Entity.Livre;

import java.util.List;
import java.util.Optional;

public class LivreService {

    private final GenericDao<Livre, Long> livreDao;
    private final GenericDao<Auteur, Long> auteurDao;

    public LivreService() {
        this.livreDao = new GenericJPADao<>(Livre.class);
        this.auteurDao = new GenericJPADao<>(Auteur.class);
    }

    public Livre ajouterLivre(Livre livre) {

        if (livre == null) {
            throw new IllegalArgumentException(
                    "Le livre ne peut pas être null."
            );
        }

        if (livre.getTitre() == null || livre.getTitre().isBlank()) {
            throw new IllegalArgumentException(
                    "Le titre du livre est obligatoire."
            );
        }

        if (livre.getAuteur() == null || livre.getAuteur().getId() == null) {
            throw new IllegalArgumentException(
                    "Un auteur valide est obligatoire."
            );
        }

        Auteur auteur = auteurDao.findById(livre.getAuteur().getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cet auteur n'existe pas."
                ));

        livre.setAuteur(auteur);

        return livreDao.save(livre);
    }

    public Optional<Livre> rechercherLivre(Long id) {
        return livreDao.findById(id);
    }

    public List<Livre> listerLivres() {
        return livreDao.findAll();
    }

    public Livre modifierLivre(Livre livre) {

        if (livre == null || livre.getId() == null) {
            throw new IllegalArgumentException(
                    "Livre ou identifiant invalide."
            );
        }

        return livreDao.update(livre);
    }

    public void supprimerLivre(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Identifiant invalide."
            );
        }

        livreDao.deleteById(id);
    }
}
