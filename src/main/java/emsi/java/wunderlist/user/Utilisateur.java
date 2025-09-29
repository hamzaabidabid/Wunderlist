package emsi.java.wunderlist.user;

import emsi.java.wunderlist.tache.Tache;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, columnDefinition = "uuid")
    private UUID id_utilisateur;

    @Column(nullable = false)
    private String nom_utilisateur;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String mot_de_passe;

    @Column(nullable = true)
    private String googleId;

    @ManyToOne
    private Tache id_tache;


    public String getNom() {
        return nom_utilisateur;
    }

    public void setNom(String nom_utilisateur) {
        this.nom_utilisateur=nom_utilisateur;
    }
}
