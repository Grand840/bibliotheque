import com.defitech.tp.Livre;
import com.defitech.tp.LivreInexistantException;
import com.defitech.tp.LivreNomDisponibleException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bibliotheque {
    private List<Livre> livres;
    private Map<String, String> emprunts;

    public Bibliotheque() {
        this.livres = new ArrayList<>();
        this.emprunts = new HashMap<>();
    }

    public Bibliotheque(List livres, Map emprunts) {
        this.livres = livres;
        this.emprunts = emprunts;
    }

    public List getLivres() {
        return livres;
    }

    public Map getEmprunts() {
        return emprunts;
    }

    public void setLivres(List livres) {
        this.livres = livres;
    }

    public void setEmprunts(Map emprunts) {
        this.emprunts = emprunts;
    }

    public void ajouterLivre(Livre livre) {
        if (!livres.contains(livre)) {
            livres.add(livre);
        }
        System.out.println("Livre " + livre.getTitre() + " est ajouté avec succès");
    }

    public void supprimerLivre(Livre livre) throws LivreNomDisponibleException {
        if (!livre.getEstEmprunte()) {
            livres.remove(livre);
        }
        else {
            throw new LivreNomDisponibleException("Impossible de supprimer le livre deja emprunté");
        }
    }

    public void emprunterLivre(Livre livre, String emprunteur)throws LivreInexistantException {
        if (livre == null) throw new LivreInexistantException("Impossible d'emprunter ce livre");
        if (livre.estDisponible()){
            livre.emprunter(emprunteur);
            emprunts.put(livre.getISBN(), emprunteur);
        }
        else {
            throw new LivreNonDisponibleException("Impossible d'emprunter un livre insdisponible");
        }
    }

    public void retournerLivre(Livre livre) {
        livre.retourner();
        emprunts.remove(livre.getISBN());
    }

    public void afficherLivresDisponibles() {
        System.out.println("****** Liste des livres disponibles ******");
        for (Livre livre : livres) {
            System.out.println(livre);
        }
    }

    public void afficherLivreEmprunter() {
        System.out.println("****** La liste des livres emprunter ******");
    }
}
