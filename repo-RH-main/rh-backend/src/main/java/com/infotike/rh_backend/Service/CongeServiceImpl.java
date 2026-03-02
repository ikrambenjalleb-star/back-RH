
package com.infotike.rh_backend.Service;
import com.infotike.rh_backend.Entity.*;
import com.infotike.rh_backend.Repository.CongeRepository;
import com.infotike.rh_backend.Repository.UserInfoRepository;
import com.infotike.rh_backend.Service.CongeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.time.temporal.ChronoUnit;


@Service
@RequiredArgsConstructor
public class CongeServiceImpl implements CongeService {

    private final CongeRepository congeRepository;
    private final UserInfoRepository userRepository;

    // ── Employé soumet une demande ──
    @Override
    public Conge soumettreDemandeConge(Long userId, Conge conge) {
        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        // Initialise le solde automatiquement si pas encore fait
        initialiserSoldeDepuisEmbauche(userId);

        conge.setUser(user);
        conge.setStatut(StatutConge.EN_ATTENTE);
        conge.setDateDemande(LocalDate.now());
        conge.setCommentaireAdmin(null);
        return congeRepository.save(conge);
    }

    // ── Admin voit toutes les demandes ──
    @Override
    public List<Conge> getAllConges() {
        return congeRepository.findAllWithUser();
    }

    // ── Admin voit seulement EN_ATTENTE ──
    @Override
    public List<Conge> getDemandesEnAttente() {
        return congeRepository.findByStatut(StatutConge.EN_ATTENTE);
    }

    // ── Admin approuve ou refuse ──
    @Override
    public Conge changerStatut(Long id, String statut, String commentaire) {
        Conge conge = congeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Congé introuvable"));

        StatutConge ancienStatut  = conge.getStatut();
        StatutConge nouveauStatut = StatutConge.valueOf(statut);
        conge.setStatut(nouveauStatut);

        if (commentaire != null && !commentaire.isBlank())
            conge.setCommentaireAdmin(commentaire);

        UserInfo user = conge.getUser();
        if (user != null && conge.getNombreJours() != null) {

            if (nouveauStatut == StatutConge.APPROUVE
                    && ancienStatut != StatutConge.APPROUVE) {
                int solde   = user.getSoldeConge()   != null ? user.getSoldeConge()   : 0;
                int utilise = user.getSoldeUtilise() != null ? user.getSoldeUtilise() : 0;
                user.setSoldeConge(Math.max(0, solde - conge.getNombreJours()));
                user.setSoldeUtilise(utilise + conge.getNombreJours());
                userRepository.save(user);
            }

            if (nouveauStatut == StatutConge.REFUSE
                    && ancienStatut == StatutConge.APPROUVE) {
                int solde   = user.getSoldeConge()   != null ? user.getSoldeConge()   : 0;
                int utilise = user.getSoldeUtilise() != null ? user.getSoldeUtilise() : 0;
                user.setSoldeConge(solde + conge.getNombreJours());
                user.setSoldeUtilise(Math.max(0, utilise - conge.getNombreJours()));
                userRepository.save(user);
            }
        }

        return congeRepository.save(conge);
    }

    // ── Admin modifie le solde manuellement ──
    @Override
    public void modifierSolde(Long userId, Integer nouveauSolde) {
        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));
        user.setSoldeConge(nouveauSolde);
        userRepository.save(user);
    }

    // ── Scheduler : +2j chaque anniversaire mensuel d'embauche ──
    @Override
    public void crediterTousLesEmployes() {
        List<UserInfo> employes = userRepository.findAll();
        LocalDate today = LocalDate.now();

        for (UserInfo emp : employes) {
            if (Boolean.FALSE.equals(emp.getActive())) continue;
            if (emp.getDateEmbauche() == null)          continue;

            LocalDate embauche = emp.getDateEmbauche();

            // +2j le jour du mois correspondant à la date d'embauche
            if (today.getDayOfMonth() == embauche.getDayOfMonth()
                    && today.isAfter(embauche)) {
                int solde = emp.getSoldeConge() != null ? emp.getSoldeConge() : 0;
                emp.setSoldeConge(solde + 2);
                System.out.println("✅ +2j pour " + emp.getFirstName()
                        + " (embauché le " + embauche + ")");
            }
        }
        userRepository.saveAll(employes);
    }

    // ── Initialise le solde automatiquement depuis la date d'embauche ──
    @Override
    public void initialiserSoldeDepuisEmbauche(Long userId) {
        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        if (user.getDateEmbauche() == null) return;

        LocalDate embauche   = user.getDateEmbauche();
        LocalDate today      = LocalDate.now();

        // Calcule les mois complets travaillés
        long moisComplets = ChronoUnit.MONTHS.between(embauche, today);

        if (moisComplets <= 0) {
            // Pas encore 1 mois — solde = 0
            if (user.getSoldeConge() == null) {
                user.setSoldeConge(0);
                user.setSoldeUtilise(0);
                userRepository.save(user);
            }
            return;
        }

        int soldeTheorique = (int) moisComplets * 2;

        // Solde acquis théorique = moisComplets * 2
        // Solde restant = théorique - déjà utilisé
        int utilise = user.getSoldeUtilise() != null ? user.getSoldeUtilise() : 0;
        int soldeActuel = soldeTheorique - utilise;

        // Met à jour seulement si le solde théorique a augmenté
        int ancienSolde = user.getSoldeConge() != null ? user.getSoldeConge() : 0;
        if (soldeActuel > ancienSolde || user.getSoldeConge() == null) {
            user.setSoldeConge(Math.max(0, soldeActuel));
            userRepository.save(user);
            System.out.println("✅ Solde recalculé pour " + user.getFirstName()
                    + " : " + soldeTheorique + "j théoriques, "
                    + utilise + "j utilisés → "
                    + soldeActuel + "j restants");
        }
    }

    // ── Initialise tous les employés d'un coup ──
    @Override
    public void initialiserTousLesSoldes() {
        List<UserInfo> employes = userRepository.findAll();
        for (UserInfo emp : employes) {
            if (emp.getDateEmbauche() != null) {
                initialiserSoldeDepuisEmbauche(emp.getId());
            }
        }
        System.out.println("✅ Soldes initialisés pour tous les employés");
    }

    @Override
    public Optional<Conge> getCongeById(Long id) {
        return congeRepository.findById(id);
    }

    @Override
    public List<Conge> getCongesByUserId(Long userId) {
        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        // Recalcule le solde automatiquement à chaque consultation
        initialiserSoldeDepuisEmbauche(userId);

        return congeRepository.findByUser(user);
    }

    @Override
    public void deleteConge(Long id) {
        congeRepository.deleteById(id);
    }
}