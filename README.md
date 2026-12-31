Gestion des Abonnés d'une Salle de Sport (Java Swing)

Application de bureau développée en Java (Swing) dans le cadre du cours de Conception Orientée Objet et Programmation Java à l'Institut Supérieur de Technologies (IST) — Année académique 2026-2027.
• Groupe : Groupe N° 9
• Membres : OUATTARA Michael, LANKOANDE Yépaabou Frédéric, ZOUNGRANA Abdoul Jalil, ILBOUDO Elvis Stéphane, NIAONE Fahadou
• Encadrant pédagogique : M. B. Tanguy KABORE

Démarrage rapide (Installation et exécution)


1. Prérequis

• Java JDK 11 ou supérieur installé sur le poste.
• Aucune base de données externe requise (sauvegarde locale automatique dans sallesport_data.dat).

2. Récupérer le projet

```bash
git clone https://github.com/fredis412/GROUPE_9_IST_COO_JAVA_2026.git
```
```bash
cd GROUPE_9_IST_COO_JAVA_2026
```

3. Lancer l'application

• Option A — Depuis un IDE (VS Code, IntelliJ, Eclipse, NetBeans) :
Ouvrir le dossier GROUPE_9_IST_COO_JAVA_2026 et exécuter la méthode main de la classe com.ist.sallesport.ui.Main.
• Option B — En ligne de commande (Terminal) :
```bash
javac -encoding UTF-8 -d bin -sourcepath src src/com/ist/sallesport/ui/Main.java; java -cp bin com.ist.sallesport.ui.Main
```

Comptes de connexion pour tester

Utilisez l'un des deux comptes préchargés suivants sur l'écran d'authentification :

Profil	
		
```bash
Responsable
	Identifiant: responsable 	Mot de passe:admin	Droits d'accès:Accès complet (tous les modules, coachs, planning et statistiques)
	
	
Agent d'accueil
	Identifiant:agent	Mot de passe:1234	Droits d'accès:Membres, abonnements, alertes J-7 et inscriptions aux séances
```
Comptes de connexion pour testerExporter vers Sheets

Fonctionnalités principales

• Gestion des membres : ajout, recherche rapide et suivi du statut (Actif / Inactif).
• Abonnements & Paiements : formules fixes (Mensuelle : 15 000 FCFA, Trimestrielle : 40 000 FCFA, Annuelle : 120 000 FCFA) avec reçus automatiques.
• Alertes d'expiration : détection automatique des abonnements expirant dans 7 jours ou moins.
• Planning & Inscriptions : gestion des coachs sans conflit horaire et inscription des membres actifs (maximum 15 participants par séance).
• Statistiques : suivi des membres actifs, des recettes du mois et de la séance la plus demandée.
