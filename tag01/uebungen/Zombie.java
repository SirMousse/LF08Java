package tag01.uebungen;

public class Zombie {
    /*
 * ==========================================================
 * ZOMBIE-APOKALYPSE (30 Minuten)
 * ==========================================================
 *
 * Willkommen in der Zombie-Apokalypse!
 *
 * Ein unbekanntes Virus hat sich auf der Erde ausgebreitet.
 * Die Zivilisation ist zusammengebrochen und die letzten
 * Überlebenden haben sich in kleinen Lagern versammelt.
 *
 * Deine Aufgabe als Java-Entwickler besteht darin,
 * verschiedene Programme für die Überlebenden zu erstellen.
 *
 * LERNZIELE:
 * - Selbstständig Java-Dateien erstellen
 * - System.out.println() anwenden
 * - System.out.print() anwenden
 * - Leerzeilen erzeugen
 * - Texte übersichtlich formatieren
 * - Eigene Rahmen und Menüs gestalten
 * - Erste Bestandteile eines Survival-Spiels entwickeln
 *
 * WICHTIG:
 * Verwende noch keine Variablen, Scanner, Schleifen
 * oder Bedingungen. Diese kommen in späteren Kapiteln.
 * Arbeite ausschließlich mit einfachen Textausgaben.
 *
 * Sämtliche Zahlen und Werte werden vorerst nur
 * als Text ausgegeben und nicht berechnet.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 1: UeberlebendenAusweis.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Das letzte Überlebendenlager benötigt digitale
 * Ausweise für alle Bewohner.
 *
 * Erstelle einen persönlichen Ausweis für einen
 * selbst erfundenen Überlebenden.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Vorname und Nachname
 * - Alter
 * - Ehemaliger Beruf
 * - Aktuelle Aufgabe
 * - Zugehörigkeit
 * - Ausrüstung
 * - Besondere Fähigkeit
 * - Lebenspunkte
 * - Infektionsstatus
 * - Zugangsberechtigung
 *
 * Beispielausgabe:
 *
 * ========================================
 *          UEBERLEBENDEN-AUSWEIS
 * ========================================
 *
 * Ausweisnummer: 0001
 * Name: Jack Miller
 * Alter: 34 Jahre
 * Ehemaliger Beruf: Mechaniker
 * Aktuelle Aufgabe: Versorgungstechniker
 * Zugehörigkeit: Camp Phoenix
 * Ausrüstung: Werkzeugkasten
 * Fähigkeit: Reparaturen
 * Lebenspunkte: 100/100
 * Infektionsstatus: Negativ
 * Zugangsberechtigung: Stufe 2
 *
 * ========================================
 * Status: Zutritt erlaubt
 * ========================================
 *
 * Zusatzaufgabe:
 * Erstelle unterhalb des ersten Ausweises einen
 * zweiten Ausweis für einen anderen Überlebenden.
 *
 * Trenne beide Ausweise durch zwei Leerzeilen.
 * Verwende unterschiedliche Berufe und Fähigkeiten.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 2: ZombieAkte.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Die Wissenschaftler des Überlebendenlagers untersuchen
 * verschiedene Arten von Zombies.
 *
 * Sie benötigen eine digitale Datenbank, in der
 * Informationen über die Infizierten angezeigt werden.
 *
 * Erstelle eine Zombie-Akte für einen selbst
 * erfundenen Zombie-Typ.
 *
 * Folgende Informationen sollen enthalten sein:
 *
 * - Identifikationsnummer
 * - Bezeichnung
 * - Zombie-Typ
 * - Größe
 * - Gewicht
 * - Infektionsdauer
 * - Bewegungsgeschwindigkeit
 * - Besondere Eigenschaften
 * - Lebenspunkte
 * - Gefahrenstufe
 * - Letzter bekannter Aufenthaltsort
 * - Aktueller Status
 *
 * Beispielausgabe:
 *
 * +--------------------------------------+
 *           INFIZIERTEN-DATENBANK
 * +--------------------------------------+
 *
 * Identifikationsnummer: Z-001
 * Bezeichnung: Wanderer
 * Zombie-Typ: Standard-Infizierter
 * Größe: 180 cm
 * Gewicht: 75 kg
 * Infektionsdauer: 14 Tage
 * Geschwindigkeit: Langsam
 * Eigenschaft: Reagiert auf Geräusche
 * Lebenspunkte: 50/50
 * Gefahrenstufe: Niedrig
 * Aufenthaltsort: Verlassene Innenstadt
 * Status: Aktiv
 *
 * +--------------------------------------+
 * Akte erstellt durch: Forschungsteam 01
 * +--------------------------------------+
 *
 * Zusatzaufgabe:
 * Erstelle eine zweite Zombie-Akte.
 *
 * Mögliche Zombie-Typen:
 *
 * - Wanderer
 * - Läufer
 * - Mutant
 * - Schreier
 * - Kriecher
 * - Nachtjäger
 * - Koloss
 *
 * Die Eigenschaften und Werte darfst du selbst erfinden.
 * Verwende für die zweite Akte einen anderen Rahmen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 3: SurvivalInventar.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Ein Überlebender bereitet sich darauf vor,
 * das sichere Lager zu verlassen.
 *
 * Dafür benötigt er eine übersichtliche Liste
 * seiner gesamten Ausrüstung und Vorräte.
 *
 * Erstelle ein Programm, das sein Inventar ausgibt.
 *
 * Unterteile das Inventar in folgende Kategorien:
 *
 * - Ausrüstung
 * - Lebensmittel
 * - Getränke
 * - Medizin
 * - Werkzeuge
 * - Besondere Gegenstände
 *
 * Jede Kategorie soll mindestens zwei Einträge enthalten.
 * Zwischen den Kategorien soll eine Leerzeile stehen.
 *
 * Beispielausgabe:
 *
 * ========================================
 *             SURVIVAL-INVENTAR
 * ========================================
 *
 * Besitzer: Jack Miller
 * Rucksack: 18/25 Plätze belegt
 *
 * [AUSRUESTUNG]
 * - 1x Taschenlampe
 * - 1x Schutzweste
 * - 1x Schlafsack
 *
 * [LEBENSMITTEL]
 * - 3x Konservendose
 * - 2x Energieriegel
 *
 * [GETRAENKE]
 * - 2x Wasserflasche
 * - 1x Trinkflasche
 *
 * [MEDIZIN]
 * - 2x Verband
 * - 1x Erste-Hilfe-Set
 *
 * [WERKZEUGE]
 * - 1x Hammer
 * - 1x Schraubenschlüssel
 *
 * [BESONDERE GEGENSTAENDE]
 * - 1x Funkgerät
 * - 1x Stadtkarte
 *
 * ========================================
 * Gesamtgewicht: 12,5 kg
 * Maximales Gewicht: 25 kg
 * Inventarstatus: Einsatzbereit
 * ========================================
 *
 * Zusatzaufgabe:
 * Ergänze unterhalb des Inventars eine Übersicht
 * über den Zustand des Überlebenden.
 *
 * - Lebenspunkte: 100/100
 * - Ausdauer: 80/100
 * - Hunger: 20/100
 * - Durst: 15/100
 * - Müdigkeit: 10/100
 *
 * Verwende mindestens zweimal System.out.print(),
 * um mehrere Textausgaben in derselben Zeile
 * darzustellen.
 *
 * Die Werte müssen noch nicht berechnet werden.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 4: UeberlebendenLager.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Das Überlebendenlager Camp Phoenix benötigt eine
 * digitale Übersicht über seine Einrichtungen,
 * Bewohner und vorhandenen Ressourcen.
 *
 * Erstelle ein Programm, das den aktuellen Zustand
 * des Lagers übersichtlich darstellt.
 *
 * Folgende Bereiche sollen ausgegeben werden:
 *
 * - Allgemeine Lagerinformationen
 * - Bewohner
 * - Lebensmittelvorräte
 * - Wasservorräte
 * - Medizinische Versorgung
 * - Gebäude und Einrichtungen
 * - Sicherheitsstatus
 *
 * Beispielausgabe:
 *
 * ================================================
 *           CAMP PHOENIX - LAGERSTATUS
 * ================================================
 *
 * Tag seit dem Ausbruch: 47
 * Standort: Verlassene Fabrik
 * Lagerleiter: Sarah Connor
 *
 * [BEWOHNER]
 * Überlebende: 24
 * Ärzte: 2
 * Mechaniker: 3
 * Versorgungsteam: 5
 *
 * [RESSOURCEN]
 * Lebensmittel: 120 Einheiten
 * Trinkwasser: 250 Liter
 * Medizin: 15 Einheiten
 * Treibstoff: 40 Liter
 * Baumaterial: 80 Einheiten
 *
 * [GEBAEUDE]
 * Krankenstation: Betriebsbereit
 * Werkstatt: Betriebsbereit
 * Lagerhalle: Betriebsbereit
 * Funkstation: Beschädigt
 * Schlafbereich: Betriebsbereit
 * Generator: Wartung erforderlich
 *
 * [SICHERHEIT]
 * Haupttor: Geschlossen
 * Stromversorgung: Aktiv
 * Infizierte in der Umgebung: Unbekannt
 * Alarmstufe: Gelb
 *
 * ================================================
 * Lagerstatus: Stabil
 * ================================================
 *
 * Zusatzaufgabe:
 * Ergänze einen Bereich für aktuelle Lageraufgaben.
 *
 * Beispiel:
 *
 * [OFFENE AUFGABEN]
 *
 * [ ] Lebensmittel beschaffen
 * [ ] Generator reparieren
 * [ ] Trinkwasservorräte auffüllen
 * [X] Krankenstation einrichten
 * [X] Funkgerät überprüfen
 *
 * Erfinde mindestens zwei weitere Aufgaben.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 5: ZombieSurvivalStart.java (7 Minuten)
 * ----------------------------------------------------------
 *
 * Du entwickelst dein eigenes textbasiertes
 * Zombie-Survival-Rollenspiel.
 *
 * Erstelle dafür einen kreativen Startbildschirm,
 * der wie das Hauptmenü eines Computerspiels aussieht.
 *
 * Dein Startbildschirm muss enthalten:
 *
 * - Einen großen Spieltitel
 * - Einen selbst gestalteten Rahmen
 * - Einen passenden Untertitel
 * - Eine kurze Hintergrundgeschichte
 * - Mindestens acht Menüpunkte
 * - Eine Versionsnummer
 * - Einen Entwicklernamen
 * - Mindestens vier Leerzeilen
 * - Einen Hinweis zur Spielbedienung
 *
 * Beispielausgabe:
 *
 * ################################################
 * #                                              #
 * #               ZOMBIE SURVIVAL                #
 * #              THE LAST OUTBREAK               #
 * #                                              #
 * ################################################
 *
 * TAG 47 NACH DEM AUSBRUCH
 *
 * Die Welt, wie wir sie kannten, existiert nicht mehr.
 * Die Städte sind verlassen.
 * Die Ressourcen werden knapp.
 * Die letzten Überlebenden kämpfen um ihre Zukunft.
 *
 * Deine Geschichte beginnt jetzt.
 *
 * ----------------- HAUPTMENUE -------------------
 *
 * [1] Neues Spiel starten
 * [2] Spielstand laden
 * [3] Überlebenden erstellen
 * [4] Inventar anzeigen
 * [5] Überlebendenlager betreten
 * [6] Weltkarte öffnen
 * [7] Zombie-Datenbank öffnen
 * [8] Einstellungen
 * [0] Spiel verlassen
 *
 * ------------------------------------------------
 *
 * Bitte wähle einen Menüpunkt aus.
 *
 * Serverstatus: Offline
 * Spielmodus: Einzelspieler
 * Version: 1.0.0
 * Entwickler: Dein Name
 *
 * ################################################
 *
 * WICHTIG:
 * Das Menü muss noch nicht funktionieren.
 * Es geht ausschließlich um die optische Darstellung
 * in der Java-Konsole.
 *
 * Zusatzaufgabe:
 * Erstelle oberhalb oder unterhalb des Menüs eine
 * kleine ASCII-Zeichnung aus Textzeichen.
 *
 * Mögliche Motive:
 *
 * - Ein Zombie
 * - Ein Totenkopf
 * - Ein verlassenes Gebäude
 * - Ein Warnschild
 * - Ein Funkgerät
 * - Ein Überlebendenlager
 *
 * Beispiel:
 *
 *          ___________
 *         /           \
 *        /   O     O   \
 *       |       ^       |
 *       |    -------    |
 *        \             /
 *         \___________/
 *
 * Tipp:
 * Wenn du einen Backslash in einem Java-Text ausgeben
 * möchtest, musst du ihn doppelt schreiben: \\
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
 * BONUS 1: SurvivalCharakterAuswahl.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Charakterauswahl für dein Zombie-Spiel.
 *
 * Der Spieler soll zwischen mindestens vier
 * verschiedenen Charakterklassen wählen können.
 *
 * Mögliche Charakterklassen:
 *
 * - Sanitäter
 * - Mechaniker
 * - Kundschafter
 * - Wissenschaftler
 * - Techniker
 * - Versorger
 *
 * Jeder Charakter soll folgende Eigenschaften besitzen:
 *
 * - Name
 * - Charakterklasse
 * - Lebenspunkte
 * - Ausdauer
 * - Stärke
 * - Geschwindigkeit
 * - Intelligenz
 * - Tragfähigkeit
 * - Spezialfähigkeit
 * - Startausrüstung
 *
 * Beispielausgabe:
 *
 * ========================================
 *           CHARAKTER 01 - SANITAETER
 * ========================================
 *
 * Name: Emily Carter
 * Klasse: Sanitäter
 *
 * Lebenspunkte:     100/100
 * Ausdauer:          80/100
 * Stärke:            40/100
 * Geschwindigkeit:   70/100
 * Intelligenz:       90/100
 * Tragfähigkeit:     20 kg
 *
 * Spezialfähigkeit: Medizinische Versorgung
 *
 * Startausrüstung:
 * - 3x Verband
 * - 1x Erste-Hilfe-Set
 * - 1x Wasserflasche
 *
 * ========================================
 *
 * Erstelle für jeden Charakter einen eigenen Rahmen.
 * Die Werte darfst du selbst erfinden.
 *
 *
 * ----------------------------------------------------------
 * BONUS 2: SurvivalHaendler.java
 * ----------------------------------------------------------
 *
 * In Camp Phoenix gibt es einen Händler,
 * der Ausrüstung und Vorräte verkauft.
 *
 * Erstelle ein übersichtliches Händler-Menü.
 *
 * Dein Programm soll folgende Inhalte ausgeben:
 *
 * - Name des Geschäfts
 * - Name des Händlers
 * - Verfügbare Währung
 * - Mindestens acht verschiedene Produkte
 * - Preise
 * - Verfügbare Stückzahlen
 * - Sonderangebote
 * - Begrüßung und Verabschiedung
 *
 * Beispielausgabe:
 *
 * ================================================
 *              BLACK MARKET PHOENIX
 * ================================================
 *
 * Händler: Old Mike
 * Währung: Credits
 *
 * ID   GEGENSTAND         PREIS       BESTAND
 * ------------------------------------------------
 * 01   Wasserflasche      10 CR       15
 * 02   Konservendose      15 CR       20
 * 03   Verband            20 CR       10
 * 04   Taschenlampe       35 CR        4
 * 05   Rucksack           80 CR        3
 * 06   Funkgerät         120 CR        2
 * 07   Werkzeugkasten    100 CR        2
 * 08   Erste-Hilfe-Set    60 CR        5
 * ------------------------------------------------
 *
 * SONDERANGEBOT:
 * 3 Wasserflaschen für 25 Credits
 *
 * Dein Guthaben: 150 Credits
 *
 * [1] Gegenstand kaufen
 * [2] Gegenstand verkaufen
 * [0] Händler verlassen
 *
 * ================================================
 *
 * Achte besonders darauf, dass die Spalten
 * möglichst ordentlich untereinanderstehen.
 *
 * Alle Preise und Bestände werden nur als Text
 * ausgegeben und noch nicht berechnet.
 *
 *
 * ----------------------------------------------------------
 * BONUS 3: SurvivalMissionen.java
 * ----------------------------------------------------------
 *
 * Die Lagerleitung benötigt ein digitales Missionssystem.
 *
 * Erstelle eine Übersicht mit mindestens fünf
 * verschiedenen Missionen für die Überlebenden.
 *
 * Jede Mission soll folgende Angaben besitzen:
 *
 * - Missionsnummer
 * - Missionsname
 * - Beschreibung
 * - Einsatzort
 * - Schwierigkeitsgrad
 * - Belohnung
 * - Erfahrungspunkte
 * - Missionsstatus
 *
 * Beispielausgabe:
 *
 * ========================================
 *              MISSIONSZENTRALE
 * ========================================
 *
 * [MISSION 001]
 *
 * Name: Die letzten Vorräte
 * Beschreibung: Lebensmittel für das Lager finden.
 * Einsatzort: Verlassener Supermarkt
 * Schwierigkeit: Einfach
 * Belohnung: 50 Credits
 * Erfahrungspunkte: 100 XP
 * Status: Verfügbar
 *
 * ----------------------------------------
 *
 * [MISSION 002]
 *
 * Name: Ein Signal in der Dunkelheit
 * Beschreibung: Die Funkstation reparieren.
 * Einsatzort: Camp Phoenix
 * Schwierigkeit: Mittel
 * Belohnung: 100 Credits
 * Erfahrungspunkte: 250 XP
 * Status: Verfügbar
 *
 * ----------------------------------------
 *
 * Weitere mögliche Missionen:
 *
 * - Vermisste Überlebende suchen
 * - Medizinische Vorräte beschaffen
 * - Einen Generator reparieren
 * - Eine Wasserquelle finden
 * - Ein verlassenes Lager erkunden
 * - Eine Funkverbindung herstellen
 *
 * Erfinde eigene Missionen und passende Belohnungen.
 *
 *
 * ----------------------------------------------------------
 * BONUS 4: SurvivalStatusAnzeige.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Statusanzeige, wie man sie aus
 * verschiedenen Survival-Computerspielen kennt.
 *
 * Stelle die Werte mithilfe von Textzeichen
 * als Fortschrittsbalken dar.
 *
 * Beispielausgabe:
 *
 * ================================================
 *               SPIELERSTATUS
 * ================================================
 *
 * Name: Jack Miller
 * Level: 3
 * Erfahrung: 250/500 XP
 *
 * Leben:      [##########] 100%
 * Ausdauer:   [########--]  80%
 * Nahrung:    [######----]  60%
 * Wasser:     [#######---]  70%
 * Energie:    [#####-----]  50%
 * Infektion:  [----------]   0%
 *
 * ------------------------------------------------
 *
 * Credits: 150
 * Spielzeit: 02:35:17
 * Überlebte Tage: 7
 * Abgeschlossene Missionen: 4
 *
 * ================================================
 * Zustand: Stabil
 * ================================================
 *
 * Die Fortschrittsbalken werden vollständig
 * von Hand mit Textzeichen erstellt.
 *
 * Es sind noch keine Berechnungen notwendig.
 *
 *
 * ==========================================================
 *                   ENDE DER UEBUNGEN
 * ==========================================================
 *
 * Herzlichen Glückwunsch!
 *
 * Du hast die ersten Bestandteile deines eigenen
 * Zombie-Survival-Rollenspiels entwickelt.
 *
 * Im nächsten Kapitel lernst du Variablen kennen.
 *
 * Damit kannst du später folgende Werte speichern:
 *
 * - Spielernamen
 * - Lebenspunkte
 * - Ausdauer
 * - Hunger und Durst
 * - Erfahrungspunkte
 * - Charakterlevel
 * - Credits
 * - Inventarplätze
 * - Infektionswerte
 * - Anzahl der Überlebenden
 *
 * Mit jedem weiteren Java-Kapitel kannst du dein
 * Survival-Spiel um neue Funktionen erweitern.
 *
 * ==========================================================
 */
}
