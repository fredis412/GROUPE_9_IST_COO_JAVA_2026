Gestion des Abonnés d'une Salle de Sport (Java Swing & UML)

Projet académique réalisé dans le cadre du cours de Conception Orientée Objet et Programmation Java à l'Institut Supérieur de Technologies (IST) — Année académique 2026-2027.
• Groupe : Groupe N° 9
• Membres du groupe :
	• OUATTARA Michael
	• LANKOANDE Yépaabou Frédéric
	• ZOUNGRANA Abdoul Jalil
	• ILBOUDO Elvis Stéphane
	• NIAONE Fahadou
• Encadrant pédagogique : M. B. Tanguy KABORE

1. Présentation du projet

Cette application de bureau développée en Java (Swing) permet d'automatiser la gestion quotidienne d'une salle de sport selon deux profils utilisateurs (Agent d'accueil et Responsable) :
• Gestion des membres : ajout, consultation du statut (actif/inactif) et recherche rapide par nom, prénom ou téléphone.
• Gestion des abonnements et paiements : souscription et renouvellement selon trois formules à tarifs fixes (Mensuelle : 15 000 FCFA, Trimestrielle : 40 000 FCFA, Annuelle : 120 000 FCFA) avec génération automatique des paiements et reçus.
• Alertes d'expiration : détection automatique des abonnements arrivant à échéance dans les 7 prochains jours.
• Planning des séances collectives : gestion des coachs et planification des cours avec contrôle d'absence de chevauchement horaire pour un même coach.
• Inscriptions aux séances : inscription réservée aux membres ayant un abonnement valide, dans la limite stricte de 15 participants maximum par séance, avec consultation de la liste des inscrits.
• Statistiques : suivi des membres actifs, des recettes du mois en cours et des séances les plus demandées.

2. Prérequis, installation et exécution

• Prérequis : Java Development Kit (JDK 11 ou supérieur). Aucune base de données externe n'est requise (les données sont sauvegardées localement dans sallesport_data.dat).

1. Cloner le dépôt GitHub

bash
git clone https://github.com/fredis412/GROUPE_9_IST_COO_JAVA_2026.git
cd GROUPE_9_IST_COO_JAVA_2026
Utilisez le code avec précaution.

2. Lancer l'application depuis un IDE (VS Code, IntelliJ IDEA, NetBeans, Eclipse)

1. Ouvrir le dossier cloné GROUPE_9_IST_COO_JAVA_2026.
2. Exécuter la méthode main de la classe com.ist.sallesport.ui.Main pour ouvrir l'interface graphique.

3. Lancer l'application directement (Compilation et exécution)

bash
javac -encoding UTF-8 -d bin -sourcepath src src/com/ist/sallesport/ui/Main.java
java -cp bin com.ist.sallesport.ui.Main
Utilisez le code avec précaution.

3. Comptes de démonstration préchargés

Au premier lancement, l'application initialise automatiquement un jeu de données de test avec les deux profils suivants :

Profil	Identifiant (login)	Mot de passe	Droits d'accès
Responsable
	responsable	admin	Accès complet (tous les modules, gestion des coachs, planning et statistiques)
Agent d'accueil
	agent	1234	Gestion des membres, abonnements, alertes J-7 et inscriptions aux séances

3. Comptes de démonstration préchargésExporter vers Sheets
