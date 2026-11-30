package tag01.uebungen;

public class Hacker {
    /*
 * ==========================================================
 * HACKER & CYBERSECURITY (30 Minuten)
 * ==========================================================
 *
 * Willkommen bei Cyber Shadow!
 *
 * Du bist Mitglied einer geheimen Cybersecurity-Einheit,
 * die digitale Systeme vor Cyberangriffen schützt.
 *
 * Deine Organisation untersucht Sicherheitslücken,
 * analysiert verdächtige Aktivitäten und überwacht
 * die Sicherheit ihrer eigenen Computersysteme.
 *
 * Deine Aufgabe als Java-Entwickler besteht darin,
 * die ersten Programme für eine professionelle
 * Cybersecurity-Konsole zu erstellen.
 *
 * LERNZIELE:
 *
 * - Selbstständig Java-Dateien erstellen
 * - System.out.println() anwenden
 * - System.out.print() anwenden
 * - Leerzeilen erzeugen
 * - Texte übersichtlich formatieren
 * - Eigene Rahmen und Menüs gestalten
 * - Tabellen in der Konsole darstellen
 * - Fortschrittsbalken aus Textzeichen erstellen
 * - Eine Hacker-Konsole optisch gestalten
 *
 * WICHTIG:
 *
 * Verwende noch keine Variablen, Scanner, Schleifen
 * oder Bedingungen. Diese kommen in späteren Kapiteln.
 *
 * Arbeite ausschließlich mit einfachen Textausgaben.
 * Sämtliche Zahlen und Werte werden vorerst nur
 * als Text ausgegeben und nicht berechnet.
 *
 * Alle Systeme, Benutzer, IP-Adressen, Missionen und
 * Sicherheitsmeldungen dienen ausschließlich einer
 * fiktiven Simulation.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 1: HackerAusweis.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Die Cybersecurity-Organisation Cyber Shadow benötigt
 * digitale Ausweise für ihre Sicherheitsmitarbeiter.
 *
 * Erstelle einen persönlichen digitalen Ausweis
 * für einen selbst erfundenen Hacker.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Agentennummer
 * - Vorname und Nachname
 * - Hackername
 * - Alter
 * - Organisation
 * - Abteilung
 * - Beruf
 * - Spezialisierung
 * - Erfahrungsstufe
 * - Besondere Fähigkeiten
 * - Sicherheitsfreigabe
 * - Zugangsberechtigungen
 * - Aktuelle Mission
 * - Aktueller Status
 *
 * Beispielausgabe:
 *
 * ================================================
 *                 CYBER SHADOW
 *             DIGITALER AGENTENAUSWEIS
 * ================================================
 *
 * Agentennummer: CS-001
 * Name: Alex Morgan
 * Hackername: Shadow
 * Alter: 28 Jahre
 * Organisation: Cyber Shadow
 * Abteilung: Cyber Defense
 * Beruf: IT-Sicherheitsexperte
 * Spezialisierung: Netzwerksicherheit
 * Erfahrungsstufe: Fortgeschritten
 *
 * [FAEHIGKEITEN]
 *
 * - Java-Programmierung
 * - Netzwerkanalyse
 * - Kryptografie
 * - Fehleranalyse
 * - Digitale Forensik
 *
 * [SICHERHEITSFREIGABE]
 *
 * Sicherheitsstufe: Level 3
 * Testlabor: Zugriff erlaubt
 * Systemüberwachung: Zugriff erlaubt
 * Forschungsdatenbank: Zugriff erlaubt
 * Administration: Zugriff verweigert
 *
 * [AGENTENSTATUS]
 *
 * Erfahrungspunkte: 750 XP
 * Abgeschlossene Missionen: 12
 * Aktuelle Mission: Operation Firewall
 *
 * ================================================
 * Status: Einsatzbereit
 * Identität: Verifiziert
 * ================================================
 *
 * Zusatzaufgabe:
 *
 * Erstelle einen zweiten Ausweis für einen
 * anderen Cybersecurity-Spezialisten.
 *
 * Mögliche Hackernamen:
 *
 * - Ghost
 * - Shadow
 * - Cipher
 * - Phantom
 * - Zero
 * - Raven
 * - Binary
 * - Neon
 * - Glitch
 *
 * Mögliche Spezialisierungen:
 *
 * - Ethical Hacking
 * - Softwareentwicklung
 * - Digitale Forensik
 * - Netzwerksicherheit
 * - Kryptografie
 * - Systemadministration
 * - Sicherheitsanalyse
 *
 * Trenne beide Ausweise durch zwei Leerzeilen.
 * Verwende unterschiedliche Sicherheitsfreigaben.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 2: SystemAkte.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Die Organisation betreibt mehrere Computersysteme
 * innerhalb eines eigenen Sicherheits-Testlabors.
 *
 * Jedes System benötigt eine digitale Systemakte,
 * in der alle wichtigen Informationen stehen.
 *
 * Erstelle eine Systemakte für einen virtuellen Server.
 *
 * Folgende Informationen sollen enthalten sein:
 *
 * - Systemnummer
 * - Computername
 * - Systemtyp
 * - Betriebssystem
 * - IP-Adresse
 * - Prozessor
 * - Arbeitsspeicher
 * - Festplattenspeicher
 * - Standort
 * - Netzwerkstatus
 * - Firewall-Status
 * - Verschlüsselungsstatus
 * - Letzte Sicherheitsprüfung
 * - Aktueller Sicherheitsstatus
 *
 * Beispielausgabe:
 *
 * +----------------------------------------------+
 *                SYSTEM-DATENBANK
 * +----------------------------------------------+
 *
 * Systemnummer: SYS-001
 * Computername: SHADOW-SERVER-01
 * Systemtyp: Virtueller Testserver
 * Betriebssystem: Linux
 * IP-Adresse: 192.0.2.10
 * Standort: Virtuelles Sicherheitslabor
 *
 * [HARDWARE]
 *
 * Prozessor: 8 Kerne
 * Arbeitsspeicher: 32 GB
 * Festplattenspeicher: 1000 GB
 * Freier Speicher: 750 GB
 *
 * [NETZWERK]
 *
 * Verbindung: Aktiv
 * Netzwerktyp: Isoliertes Testnetzwerk
 * Verbindungsgeschwindigkeit: 1000 Mbit/s
 * Netzwerkstatus: Stabil
 *
 * [SICHERHEIT]
 *
 * Firewall: Aktiv
 * Verschlüsselung: Aktiv
 * Zugriffsschutz: Aktiv
 * Sicherheitsupdates: Aktuell
 * Datensicherung: Vorhanden
 * Letzte Sicherheitsprüfung: 30.11.2026
 *
 * [SYSTEMAUSLASTUNG]
 *
 * CPU:       [###-------]  30%
 * RAM:       [#####-----]  50%
 * Speicher:  [##--------]  25%
 *
 * +----------------------------------------------+
 * Sicherheitsstatus: Geschützt
 * Systemstatus: Betriebsbereit
 * +----------------------------------------------+
 *
 * Zusatzaufgabe:
 *
 * Erstelle eine zweite Systemakte.
 *
 * Mögliche Systeme:
 *
 * - Datenbankserver
 * - Webserver
 * - Backup-Server
 * - Forschungscomputer
 * - Virtuelle Maschine
 * - Entwicklungscomputer
 * - Sicherheitsserver
 *
 * Verwende unterschiedliche Hardwareinformationen
 * und selbst gestaltete Fortschrittsbalken.
 *
 * Die Fortschrittsbalken werden von Hand erstellt.
 * Es findet keine echte Systemanalyse statt.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 3: HackerInventar.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Ein Cybersecurity-Spezialist benötigt verschiedene
 * Programme, Geräte und digitale Werkzeuge.
 *
 * Erstelle ein Programm, das seine gesamte
 * technische Ausrüstung übersichtlich darstellt.
 *
 * Unterteile das Inventar in folgende Kategorien:
 *
 * - Hardware
 * - Betriebssysteme
 * - Entwicklungswerkzeuge
 * - Sicherheitswerkzeuge
 * - Speichermedien
 * - Kommunikationsgeräte
 * - Digitale Ressourcen
 *
 * Jede Kategorie soll mindestens zwei Einträge enthalten.
 * Zwischen den Kategorien soll eine Leerzeile stehen.
 *
 * Beispielausgabe:
 *
 * ================================================
 *                HACKER-INVENTAR
 * ================================================
 *
 * Besitzer: Shadow
 * Sicherheitsstufe: Level 3
 *
 * [HARDWARE]
 *
 * - 1x Hochleistungs-Laptop
 * - 2x Externer Monitor
 * - 1x Mechanische Tastatur
 *
 * [BETRIEBSSYSTEME]
 *
 * - Linux
 * - Windows
 * - Virtuelles Testsystem
 *
 * [ENTWICKLUNGSWERKZEUGE]
 *
 * - Java Development Kit
 * - IntelliJ IDEA
 * - Visual Studio Code
 * - Git
 *
 * [SICHERHEITSWERKZEUGE]
 *
 * - Netzwerkmonitor
 * - Logdatei-Analyseprogramm
 * - Verschlüsselungssoftware
 * - Integritätsprüfer
 *
 * [SPEICHERMEDIEN]
 *
 * - 2x USB-Stick
 * - 1x Externe SSD
 * - 1x Verschlüsseltes Backup-Laufwerk
 *
 * [KOMMUNIKATIONSGERAETE]
 *
 * - 1x Smartphone
 * - 1x Headset
 * - 1x Sicherheits-Token
 *
 * [DIGITALE RESSOURCEN]
 *
 * - 5x Technisches Handbuch
 * - 3x Sicherheitsbericht
 * - 2x Virtuelle Testmaschine
 *
 * ------------------------------------------------
 *
 * Verfügbare Credits: 1500
 * Inventarplätze: 18/30
 * Softwarelizenzen: 8
 *
 * ================================================
 * Inventarstatus: Einsatzbereit
 * ================================================
 *
 * Zusatzaufgabe:
 *
 * Ergänze eine Übersicht über die aktuellen
 * technischen Fähigkeiten des Hackers.
 *
 * Beispiel:
 *
 * [TECHNISCHE FAEHIGKEITEN]
 *
 * Programmierung:    [######----] 60%
 * Netzwerke:         [########--] 80%
 * Kryptografie:      [####------] 40%
 * Systemanalyse:     [#######---] 70%
 * Digitale Forensik: [#####-----] 50%
 *
 * Verwende mindestens zweimal System.out.print(),
 * um mehrere Textausgaben in derselben Zeile
 * darzustellen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 4: SicherheitsAnalyse.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Im virtuellen Testlabor soll eine simulierte
 * Sicherheitsprüfung durchgeführt werden.
 *
 * Erstelle ein Programm, das die Ergebnisse
 * dieser Sicherheitsprüfung ausgibt.
 *
 * Folgende Informationen sollen enthalten sein:
 *
 * - Prüfungsnummer
 * - Name des geprüften Systems
 * - IP-Adresse
 * - Verantwortlicher Sicherheitsmitarbeiter
 * - Autorisierungsstatus
 * - Mindestens sechs Sicherheitsprüfungen
 * - Gefundene Auffälligkeiten
 * - Empfohlene Schutzmaßnahmen
 * - Sicherheitsbewertung
 * - Abschlussstatus
 *
 * Beispielausgabe:
 *
 * ================================================
 *              CYBER SHADOW SECURITY
 *                 SYSTEMANALYSE
 * ================================================
 *
 * Prüfungsnummer: CHECK-001
 * Zielsystem: SHADOW-SERVER-01
 * IP-Adresse: 192.0.2.10
 * Analyst: Shadow
 * Autorisierung: Genehmigt
 * Umgebung: Virtuelles Testlabor
 *
 * Initialisiere Sicherheitsprüfung ...
 *
 * [01] Systeminformationen prüfen
 * Status: ERFOLGREICH
 *
 * [02] Firewall-Konfiguration prüfen
 * Status: ERFOLGREICH
 *
 * [03] Sicherheitsupdates kontrollieren
 * Status: WARNUNG
 * Hinweis: Ein Update ist verfügbar.
 *
 * [04] Verschlüsselungsstatus prüfen
 * Status: ERFOLGREICH
 *
 * [05] Datensicherung kontrollieren
 * Status: ERFOLGREICH
 *
 * [06] Benutzerberechtigungen prüfen
 * Status: WARNUNG
 * Hinweis: Berechtigungen überprüfen.
 *
 * ------------------------------------------------
 *
 * [ANALYSEFORTSCHRITT]
 *
 * [####################] 100%
 *
 * [ERGEBNIS]
 *
 * Durchgeführte Prüfungen: 6
 * Erfolgreiche Prüfungen: 4
 * Warnungen: 2
 * Kritische Meldungen: 0
 *
 * [EMPFOHLENE MASSNAHMEN]
 *
 * - Verfügbare Sicherheitsupdates installieren
 * - Benutzerberechtigungen kontrollieren
 * - Regelmäßige Datensicherungen durchführen
 *
 * ================================================
 * Sicherheitsbewertung: Gut
 * Analyse abgeschlossen.
 * ================================================
 *
 * Zusatzaufgabe:
 *
 * Ergänze ein simuliertes Ereignisprotokoll
 * mit mindestens fünf Meldungen.
 *
 * Beispiel:
 *
 * [08:00:01] INFO  - System gestartet
 * [08:00:02] INFO  - Firewall aktiv
 * [08:00:03] OK    - Verbindung hergestellt
 * [08:00:04] WARN  - Update verfügbar
 * [08:00:05] OK    - Prüfung abgeschlossen
 *
 * Erfinde weitere passende Meldungen.
 *
 * WICHTIG:
 *
 * Es werden keine echten Sicherheitsprüfungen
 * durchgeführt. Alle Ergebnisse sind statische
 * Textausgaben innerhalb deiner Simulation.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 5: HackerStartbildschirm.java (7 Minuten)
 * ----------------------------------------------------------
 *
 * Du entwickelst deinen eigenen textbasierten
 * Hacker- und Cybersecurity-Simulator.
 *
 * Erstelle einen kreativen Startbildschirm,
 * der wie eine professionelle Hacker-Konsole aussieht.
 *
 * Dein Startbildschirm muss enthalten:
 *
 * - Einen großen Programmtitel
 * - Einen selbst gestalteten Rahmen
 * - Einen passenden Untertitel
 * - Eine kleine ASCII-Zeichnung
 * - Einen simulierten Systemstart
 * - Einen kurzen Begrüßungstext
 * - Mindestens zehn Menüpunkte
 * - Eine Versionsnummer
 * - Einen Entwicklernamen
 * - Mindestens vier Leerzeilen
 * - Einen Hinweis zur Programmbedienung
 *
 * Beispielausgabe:
 *
 * ################################################
 * #                                              #
 * #                 CYBER SHADOW                 #
 * #             THE DIGITAL FRONTIER             #
 * #                                              #
 * ################################################
 *
 *               ________________
 *              |                |
 *              |   0101010101   |
 *              |   CYBER LAB    |
 *              |   1010101010   |
 *              |________________|
 *                   |      |
 *                ==============
 *
 * INITIALISIERE SYSTEM ...
 *
 * [OK] Java-Umgebung geladen
 * [OK] Sicherheitsmodule geladen
 * [OK] Benutzerprofil geladen
 * [OK] Virtuelles Testlabor verbunden
 * [OK] Firewall aktiviert
 * [OK] Verschlüsselung aktiviert
 *
 * Systemstart:
 *
 * [####################] 100%
 *
 * Zugriff gewährt.
 *
 * Willkommen zurück, Agent Shadow!
 *
 * Die digitale Welt benötigt deinen Schutz.
 * Neue Sicherheitsmissionen warten auf dich.
 *
 * ----------------- HAUPTMENUE -------------------
 *
 * [01] Neue Mission starten
 * [02] Spielstand laden
 * [03] Hackerprofil erstellen
 * [04] Technisches Inventar anzeigen
 * [05] Systemdatenbank öffnen
 * [06] Virtuelles Testlabor betreten
 * [07] Sicherheitsanalyse anzeigen
 * [08] Ereignisprotokolle öffnen
 * [09] Cybersecurity-Akademie öffnen
 * [10] Einstellungen
 * [00] Programm beenden
 *
 * ------------------------------------------------
 *
 * Bitte wähle einen Menüpunkt aus.
 *
 * [AKTUELLER AGENTENSTATUS]
 *
 * Hackername: Shadow
 * Level: 1
 * Erfahrung: 0/100 XP
 * Credits: 500
 * Abgeschlossene Missionen: 0
 * Geschützte Systeme: 0
 *
 * ------------------------------------------------
 *
 * Netzwerk: Virtuelles Testlabor
 * Verbindung: Aktiv
 * Sicherheitsstatus: Geschützt
 * Systemmodus: Simulation
 * Version: 1.0.0
 * Entwickler: Dein Name
 *
 * ################################################
 *
 * WICHTIG:
 *
 * Das Menü muss noch nicht funktionieren.
 * Auch der Systemstart wird nur als Text dargestellt.
 *
 * Es geht ausschließlich um die optische Darstellung
 * in der Java-Konsole.
 *
 * Zusatzaufgabe:
 *
 * Erstelle eine weitere ASCII-Zeichnung.
 *
 * Mögliche Motive:
 *
 * - Computer
 * - Server
 * - Schloss
 * - Schutzschild
 * - Roboter
 * - Mikrochip
 * - Hacker-Symbol
 * - Binärcode
 *
 * Beispiel für ein Sicherheitsschloss:
 *
 *                  _______
 *                 /       \
 *                |         |
 *             +---------------+
 *             |               |
 *             |       O       |
 *             |       |       |
 *             |               |
 *             +---------------+
 *
 * Tipp:
 *
 * Wenn du einen Backslash in einem Java-Text ausgeben
 * möchtest, musst du ihn doppelt schreiben: \\
 *
 * Beispiel:
 *
 * System.out.println("    /-------\\");
 * System.out.println("   |         |");
 * System.out.println("   +---------+");
 *
 *
 * ----------------------------------------------------------
 * ABSCHLUSS UND SELBSTKONTROLLE (3 Minuten)
 * ----------------------------------------------------------
 *
 * Überprüfe alle deine Programme:
 *
 * [ ] Stimmen die Dateinamen mit den Klassennamen überein?
 * [ ] Besitzt jede Klasse eine main-Methode?
 * [ ] Sind alle Anführungszeichen geschlossen?
 * [ ] Enden alle Ausgabeanweisungen mit einem Semikolon?
 * [ ] Sind alle geschweiften Klammern geschlossen?
 * [ ] Werden die Leerzeilen korrekt ausgegeben?
 * [ ] Sind die Rahmen ordentlich ausgerichtet?
 * [ ] Habe ich System.out.println() verwendet?
 * [ ] Habe ich System.out.print() verwendet?
 * [ ] Sind meine Fortschrittsbalken ordentlich?
 * [ ] Sind meine ASCII-Zeichnungen korrekt?
 * [ ] Lassen sich alle Programme fehlerfrei starten?
 * [ ] Habe ich auf Variablen verzichtet?
 * [ ] Habe ich eigene kreative Ideen eingebaut?
 *
 *
 * ==========================================================
 * BONUS FUER SCHNELLE ENTWICKLER (freiwillig)
 * ==========================================================
 *
 * ----------------------------------------------------------
 * BONUS 1: HackerCharakterAuswahl.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Charakterauswahl für deinen
 * Cybersecurity-Simulator.
 *
 * Der Spieler soll zwischen mindestens vier
 * verschiedenen Spezialisten wählen können.
 *
 * Mögliche Charakterklassen:
 *
 * - Ethical Hacker
 * - Softwareentwickler
 * - Kryptografie-Experte
 * - Netzwerkadministrator
 * - Sicherheitsanalyst
 * - Digitaler Forensiker
 * - Hardware-Spezialist
 * - Cybersecurity-Forscher
 *
 * Jeder Charakter soll folgende Eigenschaften besitzen:
 *
 * - Name
 * - Hackername
 * - Charakterklasse
 * - Intelligenz
 * - Programmierkenntnisse
 * - Netzwerkkenntnisse
 * - Analysefähigkeit
 * - Konzentration
 * - Kryptografiekenntnisse
 * - Spezialfähigkeit
 * - Startausrüstung
 * - Startguthaben
 *
 * Beispielausgabe:
 *
 * ================================================
 *           CHARAKTER 01 - ETHICAL HACKER
 * ================================================
 *
 * Name: Alex Morgan
 * Hackername: Shadow
 * Klasse: Ethical Hacker
 *
 * Intelligenz:           90/100
 * Programmierung:        80/100
 * Netzwerke:             95/100
 * Analysefähigkeit:      85/100
 * Konzentration:         75/100
 * Kryptografie:          60/100
 *
 * Spezialfähigkeit: Sicherheitsanalyse
 *
 * [STARTAUSRUESTUNG]
 *
 * - 1x Laptop
 * - 1x Virtuelles Testsystem
 * - 1x Netzwerkmonitor
 * - 1x Sicherheitshandbuch
 *
 * Startguthaben: 500 Credits
 *
 * ================================================
 *
 * Erstelle für jeden Charakter einen eigenen Rahmen.
 * Die Spielwerte darfst du selbst erfinden.
 *
 *
 * ----------------------------------------------------------
 * BONUS 2: CyberShop.java
 * ----------------------------------------------------------
 *
 * Im Cybersecurity-Hauptquartier befindet sich
 * ein Händler für technische Ausrüstung.
 *
 * Erstelle ein übersichtliches Händler-Menü.
 *
 * Dein Programm soll folgende Inhalte ausgeben:
 *
 * - Name des Geschäfts
 * - Name des Händlers
 * - Verfügbare Währung
 * - Mindestens zehn verschiedene Produkte
 * - Preise
 * - Verfügbare Stückzahlen
 * - Sonderangebote
 * - Aktuelles Guthaben des Spielers
 *
 * Beispielausgabe:
 *
 * ==================================================
 *                 CYBER TECH STORE
 * ==================================================
 *
 * Händler: Mr. Binary
 * Währung: Credits
 *
 * ID   GEGENSTAND          PREIS       BESTAND
 * --------------------------------------------------
 * 01   USB-Stick             50 CR        20
 * 02   Headset               80 CR        10
 * 03   Tastatur             120 CR         8
 * 04   Arbeitsspeicher      250 CR         5
 * 05   SSD                  350 CR         4
 * 06   Monitor              400 CR         6
 * 07   Laptop              1500 CR         2
 * 08   Sicherheits-Token    150 CR         8
 * 09   Backup-Laufwerk      300 CR         5
 * 10   Testserver          2500 CR         1
 * --------------------------------------------------
 *
 * SONDERANGEBOT:
 * Externe SSD für nur 280 Credits!
 *
 * Dein Guthaben: 1500 Credits
 *
 * [1] Hardware kaufen
 * [2] Hardware verkaufen
 * [3] Sonderangebote anzeigen
 * [0] Shop verlassen
 *
 * ==================================================
 *
 * Achte besonders darauf, dass die Spalten
 * möglichst ordentlich untereinanderstehen.
 *
 * Alle Preise und Bestände werden nur als Text
 * ausgegeben und noch nicht berechnet.
 *
 *
 * ----------------------------------------------------------
 * BONUS 3: CyberMissionen.java
 * ----------------------------------------------------------
 *
 * Die Cybersecurity-Organisation benötigt ein
 * digitales Missionssystem für ihre Agenten.
 *
 * Erstelle eine Übersicht mit mindestens fünf
 * verschiedenen Sicherheitsmissionen.
 *
 * Jede Mission soll folgende Angaben besitzen:
 *
 * - Missionsnummer
 * - Codename
 * - Auftraggeber
 * - Beschreibung
 * - Zielsystem
 * - Autorisierung
 * - Schwierigkeitsgrad
 * - Benötigte Fähigkeiten
 * - Belohnung
 * - Erfahrungspunkte
 * - Missionsstatus
 *
 * Beispielausgabe:
 *
 * ================================================
 *              CYBER MISSIONSZENTRALE
 * ================================================
 *
 * [MISSION 001]
 *
 * Codename: Operation Firewall
 * Auftraggeber: Cyber Shadow
 * Beschreibung: Firewall-Einstellungen überprüfen.
 * Zielsystem: Virtueller Testserver 01
 * Autorisierung: Genehmigt
 * Schwierigkeit: Einfach
 * Fähigkeit: Netzwerksicherheit
 * Belohnung: 100 Credits
 * Erfahrungspunkte: 150 XP
 * Status: Verfügbar
 *
 * ------------------------------------------------
 *
 * [MISSION 002]
 *
 * Codename: Operation Ghost
 * Auftraggeber: Cyber Defense
 * Beschreibung: Verdächtige Testprotokolle analysieren.
 * Zielsystem: Virtuelle Forschungsstation
 * Autorisierung: Genehmigt
 * Schwierigkeit: Mittel
 * Fähigkeit: Digitale Forensik
 * Belohnung: 250 Credits
 * Erfahrungspunkte: 400 XP
 * Status: Verfügbar
 *
 * ------------------------------------------------
 *
 * Weitere mögliche Missionen:
 *
 * - Operation Backup
 *   Eine beschädigte Testdatensicherung untersuchen.
 *
 * - Operation Cipher
 *   Ein fiktives Verschlüsselungsrätsel lösen.
 *
 * - Operation Guardian
 *   Die Sicherheit eines Testsystems verbessern.
 *
 * - Operation Update
 *   Veraltete Software im Testlabor dokumentieren.
 *
 * - Operation Recovery
 *   Simulierte verlorene Dateien wiederherstellen.
 *
 * - Operation Sentinel
 *   Auffälligkeiten in Testprotokollen erkennen.
 *
 * Erfinde eigene Missionen und passende Belohnungen.
 *
 *
 * ----------------------------------------------------------
 * BONUS 4: HackerStatusAnzeige.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Statusanzeige, wie man sie aus
 * verschiedenen Hacker-Simulatoren kennt.
 *
 * Stelle die Werte mithilfe von Textzeichen
 * als Fortschrittsbalken dar.
 *
 * Beispielausgabe:
 *
 * ================================================
 *                  AGENTENSTATUS
 * ================================================
 *
 * Hackername: Shadow
 * Charakterklasse: Ethical Hacker
 * Level: 8
 * Erfahrung: 750/1000 XP
 *
 * Energie:         [########--]  80%
 * Konzentration:   [#########-]  90%
 * Programmierung:  [######----]  60%
 * Netzwerke:       [########--]  80%
 * Kryptografie:    [####------]  40%
 * Systemanalyse:   [#######---]  70%
 * Erfahrung:       [#######---]  75%
 *
 * ------------------------------------------------
 *
 * [TECHNISCHE AUSRUESTUNG]
 *
 * Computer: Shadow Workstation
 * Prozessor: 8 Kerne
 * Arbeitsspeicher: 32 GB
 * Speicher: 1000 GB
 *
 * [SPIELFORTSCHRITT]
 *
 * Credits: 2500
 * Abgeschlossene Missionen: 15
 * Geschützte Systeme: 8
 * Analysierte Protokolle: 24
 * Gelöste Rätsel: 12
 * Freigeschaltete Fähigkeiten: 6
 * Spielzeit: 09:45:30
 *
 * ================================================
 * Sicherheitsfreigabe: Level 3
 * Status: Einsatzbereit
 * ================================================
 *
 * Die Fortschrittsbalken werden vollständig
 * von Hand mit Textzeichen erstellt.
 *
 *
 * ----------------------------------------------------------
 * BONUS 5: NetzwerkKarte.java
 * ----------------------------------------------------------
 *
 * Die Cybersecurity-Organisation benötigt eine
 * Übersicht über ihr virtuelles Testnetzwerk.
 *
 * Erstelle eine Netzwerkkarte ausschließlich
 * mit Textzeichen.
 *
 * Die Karte soll mindestens acht Geräte enthalten.
 *
 * Mögliche Geräte:
 *
 * - Router
 * - Firewall
 * - Netzwerk-Switch
 * - Datenbankserver
 * - Webserver
 * - Backup-Server
 * - Administrator-PC
 * - Entwickler-PC
 * - Sicherheitsserver
 * - Testcomputer
 *
 * Beispielausgabe:
 *
 * ==================================================
 *              VIRTUELLES CYBER-LABOR
 * ==================================================
 *
 *                [TESTNETZWERK]
 *                       |
 *                   [ROUTER]
 *                       |
 *                  [FIREWALL]
 *                       |
 *                   [SWITCH]
 *                       |
 *         +-------------+-------------+
 *         |             |             |
 *    [WEBSERVER]   [DATENBANK]    [BACKUP]
 *         |                           |
 *    [TEST-PC 1]                 [TEST-PC 2]
 *         |
 *    [ADMIN-PC]
 *
 * --------------------------------------------------
 *
 * [SYSTEMADRESSEN]
 *
 * Router:         192.0.2.1
 * Firewall:       192.0.2.2
 * Webserver:      192.0.2.10
 * Datenbank:      192.0.2.20
 * Backup-Server:  192.0.2.30
 * Test-PC 1:      192.0.2.40
 * Test-PC 2:      192.0.2.41
 * Admin-PC:       192.0.2.50
 *
 * LEGENDE:
 *
 * [NAME] = Virtuelles Netzwerkgerät
 *   |    = Netzwerkverbindung
 *   +    = Verzweigung
 *
 * Netzwerkstatus: Stabil
 * Umgebung: Autorisiertes Testlabor
 *
 * ==================================================
 *
 * Zusatzaufgabe:
 *
 * Ergänze deine Netzwerkkarte um weitere Geräte
 * und einen separaten Forschungsbereich.
 *
 * Alle dargestellten IP-Adressen sind Beispieladressen
 * aus einem für Dokumentation reservierten Adressbereich.
 *
 * Es werden keine echten Netzwerkverbindungen aufgebaut.
 *
 *
 * ----------------------------------------------------------
 * BONUS 6: SicherheitsProtokoll.java
 * ----------------------------------------------------------
 *
 * Die Sicherheitszentrale dokumentiert alle
 * wichtigen Ereignisse in einem digitalen Protokoll.
 *
 * Erstelle ein Ereignisprotokoll mit mindestens
 * zwölf unterschiedlichen Systemmeldungen.
 *
 * Jede Meldung soll folgende Angaben enthalten:
 *
 * - Uhrzeit
 * - Meldungstyp
 * - Betroffenes System
 * - Beschreibung
 *
 * Mögliche Meldungstypen:
 *
 * INFO  = Allgemeine Information
 * OK    = Erfolgreicher Vorgang
 * WARN  = Warnung
 * ERROR = Fehler
 *
 * Beispielausgabe:
 *
 * ========================================================
 *                  SECURITY EVENT LOG
 * ========================================================
 *
 * Datum: 30.11.2026
 * Analyst: Shadow
 *
 * ZEIT       TYP    MELDUNG
 * --------------------------------------------------------
 * 08:00:01   INFO   System gestartet
 * 08:00:02   OK     Firewall aktiviert
 * 08:00:03   OK     Testnetzwerk verbunden
 * 08:00:04   INFO   Benutzer angemeldet
 * 08:00:05   OK     Identität bestätigt
 * 08:00:06   INFO   Sicherheitsprüfung gestartet
 * 08:00:07   WARN   Softwareupdate verfügbar
 * 08:00:08   OK     Datensicherung vorhanden
 * 08:00:09   ERROR  Testdienst nicht erreichbar
 * 08:00:10   INFO   Fehlerbericht erstellt
 * 08:00:11   OK     Testdienst wieder verfügbar
 * 08:00:12   OK     Sicherheitsprüfung abgeschlossen
 * --------------------------------------------------------
 *
 * [ZUSAMMENFASSUNG]
 *
 * Informationsmeldungen: 4
 * Erfolgsmeldungen: 6
 * Warnungen: 1
 * Fehlermeldungen: 1
 *
 * ========================================================
 * Protokollstatus: Abgeschlossen
 * ========================================================
 *
 * Erfinde mindestens fünf weitere Systemmeldungen.
 *
 * Achte besonders auf eine ordentliche Ausrichtung
 * der einzelnen Tabellenspalten.
 *
 *
 * ----------------------------------------------------------
 * BONUS 7: CyberRaetsel.java
 * ----------------------------------------------------------
 *
 * Die Cybersecurity-Akademie trainiert ihre Agenten
 * mit verschiedenen technischen Wissensrätseln.
 *
 * Erstelle ein digitales Quiz mit mindestens
 * fünf unterschiedlichen Fragen.
 *
 * Jede Frage soll folgende Angaben enthalten:
 *
 * - Fragenummer
 * - Kategorie
 * - Schwierigkeitsgrad
 * - Fragestellung
 * - Vier mögliche Antworten
 * - Einen Hinweis
 * - Belohnung
 *
 * Beispielausgabe:
 *
 * ================================================
 *              CYBERSECURITY AKADEMIE
 * ================================================
 *
 * [FRAGE 001]
 *
 * Kategorie: Computersicherheit
 * Schwierigkeit: Einfach
 *
 * Welche Aufgabe hat eine Firewall?
 *
 * [A] Bilder bearbeiten
 * [B] Netzwerkverkehr kontrollieren
 * [C] Musik abspielen
 * [D] Den Arbeitsspeicher vergrößern
 *
 * Hinweis: Sie schützt Netzwerkverbindungen.
 *
 * Belohnung: 50 XP
 *
 * ------------------------------------------------
 *
 * [FRAGE 002]
 *
 * Kategorie: Programmierung
 * Schwierigkeit: Einfach
 *
 * Welche Anweisung gibt in Java Text aus
 * und beginnt anschließend eine neue Zeile?
 *
 * [A] System.out.println()
 * [B] System.out.print()
 * [C] System.in
 * [D] public class
 *
 * Hinweis: Du hast diesen Befehl bereits gelernt.
 *
 * Belohnung: 50 XP
 *
 * ------------------------------------------------
 *
 * [FRAGE 003]
 *
 * Kategorie: Zahlensysteme
 * Schwierigkeit: Mittel
 *
 * Welche beiden Ziffern verwendet das Binärsystem?
 *
 * [A] 1 und 2
 * [B] 0 und 9
 * [C] 0 und 1
 * [D] 2 und 8
 *
 * Hinweis: Ein Bit besitzt zwei mögliche Zustände.
 *
 * Belohnung: 100 XP
 *
 * ================================================
 *
 * Erfinde mindestens zwei weitere Fragen.
 *
 * Mögliche Kategorien:
 *
 * - Java
 * - Hardware
 * - Betriebssysteme
 * - Netzwerke
 * - Kryptografie
 * - Datenschutz
 * - Passwortsicherheit
 * - Datensicherung
 *
 * Die Antworten müssen noch nicht überprüft werden.
 * Es geht ausschließlich um die Textdarstellung.
 *
 *
 * ----------------------------------------------------------
 * BONUS 8: CyberTerminal.java
 * ----------------------------------------------------------
 *
 * Erstelle ein simuliertes Computerterminal,
 * das wie eine interaktive Kommandozeile aussieht.
 *
 * Das Terminal soll mindestens acht selbst erfundene
 * Befehle und deren simulierte Ergebnisse darstellen.
 *
 * Beispielausgabe:
 *
 * ==================================================
 *                CYBER SHADOW TERMINAL
 * ==================================================
 *
 * CyberOS Version 1.0.0
 * Copyright Cyber Shadow Simulation
 *
 * Initialisiere Terminal ...
 *
 * [OK] Benutzerprofil geladen
 * [OK] Virtuelles Testlabor verbunden
 * [OK] Sicherheitsfreigabe bestätigt
 *
 * shadow@cyberlab:~$ help
 *
 * VERFUEGBARE SIMULATIONSBEFEHLE:
 *
 * help       - Hilfe anzeigen
 * status     - Systemstatus anzeigen
 * profile    - Benutzerprofil anzeigen
 * inventory  - Inventar anzeigen
 * missions   - Missionen anzeigen
 * logs       - Ereignisprotokoll anzeigen
 * security   - Sicherheitsstatus anzeigen
 * exit       - Terminal beenden
 *
 * shadow@cyberlab:~$ status
 *
 * System: CyberOS
 * CPU-Auslastung: 25%
 * RAM-Auslastung: 40%
 * Netzwerk: Verbunden
 * Firewall: Aktiv
 *
 * shadow@cyberlab:~$ profile
 *
 * Benutzer: Shadow
 * Sicherheitsstufe: Level 3
 * Status: Autorisiert
 *
 * shadow@cyberlab:~$ security
 *
 * [OK] Firewall aktiv
 * [OK] Verschlüsselung aktiv
 * [OK] Datensicherung vorhanden
 *
 * shadow@cyberlab:~$ exit
 *
 * Sitzung wird beendet ...
 * Auf Wiedersehen, Agent Shadow!
 *
 * ==================================================
 *
 * WICHTIG:
 *
 * Alle Befehle und Ergebnisse werden ausschließlich
 * mit System.out.println() ausgegeben.
 *
 * Es werden keine echten Terminalbefehle ausgeführt.
 * Der Benutzer kann noch keine Befehle eingeben.
 *
 *
 * ----------------------------------------------------------
 * BONUS 9: HackerFaehigkeiten.java
 * ----------------------------------------------------------
 *
 * Erstelle einen Fähigkeitenbaum für deinen
 * Cybersecurity-Simulator.
 *
 * Der Spieler soll später verschiedene Fähigkeiten
 * freischalten und verbessern können.
 *
 * Erstelle mindestens vier Fähigkeitsbereiche
 * mit jeweils drei unterschiedlichen Stufen.
 *
 * Beispielausgabe:
 *
 * ================================================
 *                 SKILL TREE
 * ================================================
 *
 * Verfügbare Fähigkeitspunkte: 5
 *
 * [PROGRAMMIERUNG]
 *
 * [X] Level 1 - Java Grundlagen
 *       |
 * [ ] Level 2 - Objektorientierte Programmierung
 *       |
 * [ ] Level 3 - Softwarearchitektur
 *
 * [NETZWERKSICHERHEIT]
 *
 * [X] Level 1 - Netzwerkgrundlagen
 *       |
 * [ ] Level 2 - Netzwerküberwachung
 *       |
 * [ ] Level 3 - Sicherheitsarchitektur
 *
 * [KRYPTOGRAFIE]
 *
 * [X] Level 1 - Zahlensysteme
 *       |
 * [ ] Level 2 - Verschlüsselungsgrundlagen
 *       |
 * [ ] Level 3 - Sichere Datenübertragung
 *
 * [DIGITALE FORENSIK]
 *
 * [X] Level 1 - Logdateien verstehen
 *       |
 * [ ] Level 2 - Ereignisse analysieren
 *       |
 * [ ] Level 3 - Sicherheitsberichte erstellen
 *
 * ------------------------------------------------
 *
 * LEGENDE:
 *
 * [X] = Fähigkeit freigeschaltet
 * [ ] = Fähigkeit gesperrt
 *
 * Freigeschaltete Fähigkeiten: 4/12
 *
 * ================================================
 *
 * Zusatzaufgabe:
 *
 * Erfinde zwei weitere Fähigkeitsbereiche.
 * Ergänze benötigte Erfahrungspunkte und Level.
 *
 * Die Fähigkeiten müssen noch nicht tatsächlich
 * freigeschaltet werden können.
 *
 *
 * ----------------------------------------------------------
 * BONUS 10: CyberBootSequenz.java
 * ----------------------------------------------------------
 *
 * Erstelle eine besonders kreative Startsequenz
 * für dein eigenes virtuelles Betriebssystem.
 *
 * Das Programm soll wie der Start eines geheimen
 * Hochleistungscomputers aussehen.
 *
 * Beispielausgabe:
 *
 * ################################################
 * #                                              #
 * #                   CYBER OS                   #
 * #                VERSION 1.0.0                 #
 * #                                              #
 * ################################################
 *
 * 01000011 01011001 01000010 01000101 01010010
 *
 * SYSTEM INITIALIZATION
 *
 * [BOOT] Lade Systemkern .................... OK
 * [BOOT] Prüfe Arbeitsspeicher .............. OK
 * [BOOT] Initialisiere Speicher ............. OK
 * [BOOT] Lade Netzwerkmodule ............... OK
 * [BOOT] Starte Sicherheitsmodule .......... OK
 * [BOOT] Aktiviere Firewall ................. OK
 * [BOOT] Prüfe Systemintegrität ............. OK
 * [BOOT] Lade Benutzerprofil ................ OK
 * [BOOT] Verbinde virtuelles Testlabor ...... OK
 * [BOOT] Starte Benutzeroberfläche .......... OK
 *
 * ------------------------------------------------
 *
 * Ladefortschritt:
 *
 * [##------------------]  10%
 * [####----------------]  20%
 * [######--------------]  30%
 * [########------------]  40%
 * [##########----------]  50%
 * [############--------]  60%
 * [##############------]  70%
 * [################----]  80%
 * [##################--]  90%
 * [####################] 100%
 *
 * ------------------------------------------------
 *
 * SYSTEM READY
 *
 * ACCESS GRANTED
 *
 * Benutzer: Shadow
 * Sicherheitsfreigabe: Level 3
 * Systemintegrität: 100%
 *
 * Willkommen in CyberOS.
 *
 * ################################################
 *
 * Erfinde mindestens fünf weitere Bootmeldungen.
 *
 * Die Fortschrittsbalken werden von Hand erstellt.
 * Es sind keine Schleifen, Wartezeiten oder
 * tatsächlichen Systemprüfungen notwendig.
 *
 *
 * ==========================================================
 *                   ENDE DER UEBUNGEN
 * ==========================================================
 *
 * Herzlichen Glückwunsch, Agent!
 *
 * Du hast die ersten Bestandteile deines eigenen
 * Hacker- und Cybersecurity-Simulators entwickelt.
 *
 * Im nächsten Kapitel lernst du Variablen kennen.
 *
 * Damit kannst du später folgende Werte speichern:
 *
 * - Hackernamen
 * - Benutzernamen
 * - Systemnamen
 * - Sicherheitsstufen
 * - Erfahrungspunkte
 * - Charakterlevel
 * - Credits
 * - Systemauslastung
 * - Arbeitsspeicher
 * - Speicherplatz
 * - Missionsfortschritt
 * - Sicherheitsbewertungen
 * - Anzahl der Warnungen
 * - Anzahl der Fehlermeldungen
 * - Freigeschaltete Fähigkeiten
 * - Abgeschlossene Missionen
 *
 * Mit jedem weiteren Java-Kapitel kannst du deinen
 * Cybersecurity-Simulator um neue Funktionen erweitern.
 *
 * PROGRAMMING IS YOUR SUPERPOWER.
 *
 * SYSTEM READY.
 *
 * ==========================================================
 */
}
