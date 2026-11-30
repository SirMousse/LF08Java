package tag01.uebungen;

public class Abenteuer {
    /*
 * ==========================================================
 * ABENTEUER (30 Minuten)
 * ==========================================================
 *
 * Willkommen bei Adventure: The Lost World!
 *
 * Tief im unerforschten Dschungel befindet sich eine
 * längst vergessene Zivilisation. Einer alten Legende
 * zufolge verbirgt sich dort ein wertvoller Schatz.
 *
 * Geheimnisvolle Tempel, verlassene Ruinen, gefährliche
 * Höhlen und unbekannte Kreaturen warten auf dich.
 *
 * Deine Aufgabe als Java-Entwickler besteht darin,
 * die ersten Programme für dein eigenes Abenteuer-
 * und Entdecker-Rollenspiel zu erstellen.
 *
 * LERNZIELE:
 *
 * - Selbstständig Java-Dateien erstellen
 * - System.out.println() anwenden
 * - System.out.print() anwenden
 * - Leerzeilen erzeugen
 * - Texte übersichtlich formatieren
 * - Eigene Rahmen und Menüs gestalten
 * - Einfache Tabellen darstellen
 * - Kreative ASCII-Zeichnungen erstellen
 * - Erste Bestandteile eines Abenteuerspiels entwickeln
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
 * Alle Charaktere, Orte, Gegenstände und Spielwerte
 * darfst du selbst erfinden.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 1: AbenteurerAusweis.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Die internationale Entdeckergilde benötigt digitale
 * Ausweise für ihre Abenteurer und Schatzsucher.
 *
 * Erstelle einen persönlichen Abenteurerausweis
 * für einen selbst erfundenen Charakter.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Mitgliedsnummer
 * - Vorname und Nachname
 * - Alter
 * - Herkunft
 * - Beruf
 * - Abenteurerklasse
 * - Erfahrungsstufe
 * - Besondere Fähigkeiten
 * - Ausrüstung
 * - Lebenspunkte
 * - Ausdauer
 * - Zugangsberechtigungen
 * - Aktuelle Mission
 * - Aktueller Status
 *
 * Beispielausgabe:
 *
 * ================================================
 *             INTERNATIONALE ENTDECKERGILDE
 *                  ABENTEURER-AUSWEIS
 * ================================================
 *
 * Mitgliedsnummer: AG-001
 * Name: Alex Morgan
 * Alter: 32 Jahre
 * Herkunft: London
 * Beruf: Archäologe
 * Klasse: Schatzsucher
 * Erfahrungsstufe: Fortgeschritten
 *
 * [FAEHIGKEITEN]
 *
 * - Klettern
 * - Orientierung
 * - Alte Schriften entziffern
 * - Rätsel lösen
 *
 * [AUSRUESTUNG]
 *
 * - Kompass
 * - Taschenlampe
 * - Abenteurerrucksack
 * - Notizbuch
 *
 * [CHARAKTERWERTE]
 *
 * Lebenspunkte: 100/100
 * Ausdauer: 85/100
 * Erfahrung: 250 XP
 *
 * [ZUGANGSBERECHTIGUNGEN]
 *
 * Forschungsstation: Erlaubt
 * Artefaktarchiv: Erlaubt
 * Geheimes Tempelarchiv: Nicht erlaubt
 *
 * ================================================
 * Aktuelle Mission: Der verlorene Tempel
 * Status: Bereit für die Expedition
 * ================================================
 *
 * Zusatzaufgabe:
 *
 * Erstelle einen zweiten Abenteurerausweis für
 * einen anderen Charakter.
 *
 * Mögliche Charakterklassen:
 *
 * - Archäologe
 * - Schatzsucher
 * - Entdecker
 * - Naturforscher
 * - Kartograf
 * - Bergsteiger
 * - Höhlenforscher
 * - Expeditionstechniker
 *
 * Trenne beide Ausweise durch zwei Leerzeilen.
 * Verwende unterschiedliche Fähigkeiten und Rahmen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 2: ArtefaktAkte.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Während einer Expedition wurde ein geheimnisvolles
 * Artefakt in einem verlassenen Tempel entdeckt.
 *
 * Die Forscher benötigen eine digitale Datenbank,
 * in der alle gefundenen Artefakte dokumentiert werden.
 *
 * Erstelle eine Artefaktakte für einen selbst
 * erfundenen Schatz oder historischen Gegenstand.
 *
 * Folgende Informationen sollen enthalten sein:
 *
 * - Artefaktnummer
 * - Name
 * - Gegenstandsart
 * - Geschätztes Alter
 * - Herkunft
 * - Material
 * - Größe
 * - Gewicht
 * - Seltenheit
 * - Geschätzter Wert
 * - Fundort
 * - Besondere Eigenschaften
 * - Erhaltungszustand
 * - Forschungsstatus
 *
 * Beispielausgabe:
 *
 * +----------------------------------------------+
 *              ARTEFAKT-DATENBANK
 * +----------------------------------------------+
 *
 * Artefaktnummer: AR-001
 * Name: Das Auge der Sonne
 * Gegenstandsart: Magischer Edelstein
 * Geschätztes Alter: 2500 Jahre
 * Herkunft: Vergessene Zivilisation
 * Material: Gold und Rubin
 * Größe: 15 cm
 * Gewicht: 850 Gramm
 * Seltenheit: Legendär
 * Geschätzter Wert: 15000 Goldmünzen
 *
 * [FUNDINFORMATIONEN]
 *
 * Fundort: Tempel der Sonne
 * Region: Insel der Vergessenen
 * Entdecker: Alex Morgan
 *
 * [BESONDERHEITEN]
 *
 * - Leuchtet bei Sonnenlicht
 * - Enthält geheimnisvolle Schriftzeichen
 * - Könnte einen verborgenen Raum öffnen
 *
 * [ZUSTAND]
 *
 * Erhaltungszustand: Sehr gut
 * Beschädigungen: Keine
 * Forschungsstatus: Untersuchung läuft
 *
 * +----------------------------------------------+
 * Aufbewahrung: Artefaktarchiv
 * +----------------------------------------------+
 *
 * Zusatzaufgabe:
 *
 * Erstelle eine zweite Artefaktakte.
 *
 * Mögliche Artefakte:
 *
 * - Goldener Kompass
 * - Kristallschädel
 * - Verfluchte Krone
 * - Antike Schriftrolle
 * - Magischer Schlüssel
 * - Silbernes Amulett
 * - Verschollene Schatzkarte
 * - Kristall der Ewigkeit
 *
 * Erfinde eigene Eigenschaften und eine
 * geheimnisvolle Hintergrundgeschichte.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 3: AbenteuerInventar.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Ein Abenteurer bereitet sich auf eine mehrtägige
 * Expedition in den unerforschten Dschungel vor.
 *
 * Dafür benötigt er eine übersichtliche Liste
 * seiner Ausrüstung und seiner Vorräte.
 *
 * Erstelle ein Programm, das sein Inventar ausgibt.
 *
 * Unterteile das Inventar in folgende Kategorien:
 *
 * - Expeditionsausrüstung
 * - Werkzeuge
 * - Lebensmittel
 * - Getränke
 * - Medizin
 * - Forschungsgegenstände
 * - Gefundene Schätze
 *
 * Jede Kategorie soll mindestens zwei Einträge enthalten.
 * Zwischen den Kategorien soll eine Leerzeile stehen.
 *
 * Beispielausgabe:
 *
 * ================================================
 *              ABENTEUER-INVENTAR
 * ================================================
 *
 * Besitzer: Alex Morgan
 * Rucksack: Expeditionsrucksack
 *
 * [EXPEDITIONSAUSRUESTUNG]
 *
 * - 1x Taschenlampe
 * - 1x Kompass
 * - 1x Schlafsack
 *
 * [WERKZEUGE]
 *
 * - 1x Kletterseil
 * - 1x Taschenmesser
 * - 1x Multitool
 *
 * [LEBENSMITTEL]
 *
 * - 5x Energieriegel
 * - 3x Konservendose
 * - 2x Trockenobst
 *
 * [GETRAENKE]
 *
 * - 3x Wasserflasche
 * - 1x Trinkflasche
 *
 * [MEDIZIN]
 *
 * - 2x Verband
 * - 1x Erste-Hilfe-Set
 *
 * [FORSCHUNGSGEGENSTAENDE]
 *
 * - 1x Notizbuch
 * - 1x Kamera
 * - 1x Lupe
 *
 * [GEFUNDENE SCHAETZE]
 *
 * - 3x Goldmünze
 * - 1x Antiker Schlüssel
 * - 2x Edelstein
 *
 * ------------------------------------------------
 *
 * Goldmünzen: 150
 * Inventarplätze: 18/30
 * Gesamtgewicht: 14,5 kg
 * Maximales Gewicht: 25 kg
 *
 * ================================================
 * Inventarstatus: Bereit für die Expedition
 * ================================================
 *
 * Zusatzaufgabe:
 *
 * Ergänze unterhalb des Inventars eine Übersicht
 * über den aktuellen Zustand des Abenteurers.
 *
 * Beispiel:
 *
 * [ABENTEURERSTATUS]
 *
 * Lebenspunkte: 100/100
 * Ausdauer: 85/100
 * Hunger: 20/100
 * Durst: 15/100
 * Energie: 90/100
 *
 * Verwende mindestens zweimal System.out.print(),
 * um mehrere Textausgaben in derselben Zeile
 * darzustellen.
 *
 * Die Werte müssen noch nicht berechnet werden.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 4: VerlorenerTempel.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Tief im Dschungel wurde ein unbekannter Tempel entdeckt.
 *
 * Bevor die Expedition beginnt, benötigt der Abenteurer
 * eine Übersicht über die verschiedenen Räume,
 * Geheimnisse, Rätsel und möglichen Schätze.
 *
 * Erstelle ein Programm, das einen selbst erfundenen
 * Tempel oder eine geheimnisvolle Ruine beschreibt.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Name des Tempels
 * - Standort
 * - Geschätztes Alter
 * - Schwierigkeitsgrad
 * - Mindestens fünf Räume
 * - Verschiedene Rätsel
 * - Verborgene Schätze
 * - Geheime Durchgänge
 * - Erkundungsfortschritt
 * - Abschlussbelohnung
 *
 * Beispielausgabe:
 *
 * ================================================
 *               DER TEMPEL DER SONNE
 * ================================================
 *
 * Standort: Insel der Vergessenen
 * Region: Nördlicher Dschungel
 * Alter: Ungefähr 2500 Jahre
 * Schwierigkeit: Schwer
 *
 * [RAUM 01 - EINGANGSHALLE]
 *
 * Besonderheit: Antike Wandmalereien
 * Aufgabe: Schriftzeichen untersuchen
 * Fund: Alte Steintafel
 * Status: Erkundet
 *
 * [RAUM 02 - HALLE DER STATUEN]
 *
 * Besonderheit: Vier geheimnisvolle Statuen
 * Aufgabe: Symbole richtig zuordnen
 * Belohnung: Bronzeschlüssel
 * Status: Erkundet
 *
 * [RAUM 03 - KAMMER DER RAETSEL]
 *
 * Besonderheit: Verschlossenes Steintor
 * Aufgabe: Sonnenrätsel lösen
 * Belohnung: Goldener Schlüssel
 * Status: Offen
 *
 * [RAUM 04 - GEHEIME BIBLIOTHEK]
 *
 * Besonderheit: Antike Schriftrollen
 * Benötigt: Bronzeschlüssel
 * Schatz: Karte einer unbekannten Insel
 * Status: Verschlossen
 *
 * [RAUM 05 - SCHATZKAMMER]
 *
 * Besonderheit: Goldener Altar
 * Benötigt: Goldener Schlüssel
 * Schatz: Das Auge der Sonne
 * Status: Verschlossen
 *
 * ------------------------------------------------
 *
 * [EXPEDITIONSBELOHNUNGEN]
 *
 * - 500 Goldmünzen
 * - 1x Legendäres Artefakt
 * - 1000 Erfahrungspunkte
 * - Neuer Kartenausschnitt
 *
 * ================================================
 * Erkundungsfortschritt: 2 von 5 Räumen
 * Tempelstatus: Nicht vollständig erkundet
 * ================================================
 *
 * Zusatzaufgabe:
 *
 * Erstelle eine kleine Tempelkarte aus Textzeichen.
 *
 * Beispiel:
 *
 *             [SCHATZKAMMER]
 *                    |
 *             [RAETSELKAMMER]
 *                    |
 * [BIBLIOTHEK] --- [HALLE]
 *                    |
 *               [EINGANG]
 *
 * Ergänze einen geheimen Raum mit einem
 * besonders wertvollen Schatz.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 5: AbenteuerStartbildschirm.java (7 Minuten)
 * ----------------------------------------------------------
 *
 * Du entwickelst dein eigenes textbasiertes
 * Abenteuer- und Schatzsucher-Rollenspiel.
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
 * - Mindestens zehn Menüpunkte
 * - Eine Versionsnummer
 * - Einen Entwicklernamen
 * - Mindestens vier Leerzeilen
 * - Einen Hinweis zur Spielbedienung
 * - Eine kleine ASCII-Zeichnung
 *
 * Beispielausgabe:
 *
 * ################################################
 * #                                              #
 * #                  ADVENTURE                   #
 * #                THE LOST WORLD                #
 * #                                              #
 * ################################################
 *
 *                       /\
 *                      /  \
 *                 /\  /    \  /\
 *                /  \/      \/  \
 *               /                \
 *              /__________________\
 *
 * Willkommen, Abenteurer!
 *
 * Eine alte Schatzkarte führt dich zu einer Insel,
 * die auf keiner modernen Landkarte verzeichnet ist.
 *
 * Dort warten vergessene Tempel, geheimnisvolle
 * Kreaturen und Schätze einer verlorenen Zivilisation.
 *
 * Wirst du das Geheimnis der Insel lüften?
 *
 * Dein Abenteuer beginnt jetzt!
 *
 * ----------------- HAUPTMENUE -------------------
 *
 * [01] Neues Abenteuer starten
 * [02] Spielstand laden
 * [03] Abenteurer erstellen
 * [04] Inventar anzeigen
 * [05] Weltkarte öffnen
 * [06] Expeditionstagebuch öffnen
 * [07] Artefakt-Datenbank öffnen
 * [08] Händler besuchen
 * [09] Forschungsstation betreten
 * [10] Einstellungen
 * [00] Spiel verlassen
 *
 * ------------------------------------------------
 *
 * Bitte wähle einen Menüpunkt aus.
 *
 * [AKTUELLER SPIELSTATUS]
 *
 * Entdeckte Gebiete: 0
 * Gefundene Schätze: 0
 * Erkundete Tempel: 0
 * Abgeschlossene Missionen: 0
 *
 * ------------------------------------------------
 *
 * Spielmodus: Einzelspieler
 * Schwierigkeit: Normal
 * Version: 1.0.0
 * Entwickler: Dein Name
 *
 * ################################################
 *
 * WICHTIG:
 *
 * Das Menü muss noch nicht funktionieren.
 * Es geht ausschließlich um die optische Darstellung
 * in der Java-Konsole.
 *
 * Zusatzaufgabe:
 *
 * Erstelle eine weitere kleine ASCII-Zeichnung.
 *
 * Mögliche Motive:
 *
 * - Schatztruhe
 * - Kompass
 * - Berglandschaft
 * - Pyramide
 * - Tempel
 * - Palmen
 * - Schiff
 * - Edelstein
 * - Verlassene Ruine
 *
 * Beispiel für eine Schatztruhe:
 *
 *              ______________
 *             /_____________/|
 *            |      ___     ||
 *            |     | O |    ||
 *            |     |___|    ||
 *            |______________|/
 *
 * Tipp:
 *
 * Wenn du einen Backslash in einem Java-Text ausgeben
 * möchtest, musst du ihn doppelt schreiben: \\
 *
 * Beispiel:
 *
 * System.out.println("     /\\");
 * System.out.println("    /  \\");
 * System.out.println("   /____\\");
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
 * [ ] Sind meine ASCII-Zeichnungen korrekt?
 * [ ] Sind die Informationen übersichtlich dargestellt?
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
 * BONUS 1: AbenteurerCharakterAuswahl.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Charakterauswahl für dein Abenteuerspiel.
 *
 * Der Spieler soll zwischen mindestens vier
 * verschiedenen Charakterklassen wählen können.
 *
 * Mögliche Charakterklassen:
 *
 * - Schatzsucher
 * - Archäologe
 * - Naturforscher
 * - Bergsteiger
 * - Kartograf
 * - Höhlenforscher
 * - Seefahrer
 * - Entdecker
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
 * - Geschicklichkeit
 * - Spezialfähigkeit
 * - Startausrüstung
 *
 * Beispielausgabe:
 *
 * ================================================
 *          CHARAKTER 01 - ARCHAEologe
 * ================================================
 *
 * Name: Alex Morgan
 * Klasse: Archäologe
 *
 * Lebenspunkte:     100/100
 * Ausdauer:          80/100
 * Stärke:            50/100
 * Geschwindigkeit:   65/100
 * Intelligenz:       95/100
 * Geschicklichkeit:  75/100
 *
 * Spezialfähigkeit: Alte Schriften entziffern
 *
 * [STARTAUSRUESTUNG]
 *
 * - 1x Notizbuch
 * - 1x Lupe
 * - 1x Taschenlampe
 * - 1x Kompass
 *
 * Startgold: 100 Goldmünzen
 *
 * ================================================
 *
 * Erstelle für jeden Charakter einen eigenen Rahmen.
 * Die Spielwerte darfst du selbst erfinden.
 *
 *
 * ----------------------------------------------------------
 * BONUS 2: AbenteuerHaendler.java
 * ----------------------------------------------------------
 *
 * In einem kleinen Expeditionslager befindet sich
 * ein Händler für Ausrüstung und Vorräte.
 *
 * Erstelle ein übersichtliches Händler-Menü.
 *
 * Dein Programm soll folgende Inhalte ausgeben:
 *
 * - Name des Geschäfts
 * - Name des Händlers
 * - Standort
 * - Öffnungszeiten
 * - Mindestens zehn verschiedene Produkte
 * - Preise in Goldmünzen
 * - Verfügbare Stückzahlen
 * - Sonderangebote
 * - Aktuelles Guthaben des Spielers
 *
 * Beispielausgabe:
 *
 * ==================================================
 *              MORGAN'S EXPEDITIONSLADEN
 * ==================================================
 *
 * Händler: Captain Morgan
 * Standort: Hafen der Entdecker
 * Währung: Goldmünzen
 * Öffnungszeiten: 08:00 - 20:00 Uhr
 *
 * ID   GEGENSTAND          PREIS       BESTAND
 * --------------------------------------------------
 * 01   Wasserflasche         5 G          30
 * 02   Energieriegel        10 G          25
 * 03   Taschenlampe         40 G           8
 * 04   Kompass              50 G           5
 * 05   Kletterseil          75 G           4
 * 06   Rucksack            120 G           3
 * 07   Erste-Hilfe-Set      60 G           6
 * 08   Fernglas             80 G           5
 * 09   Schatzkarte         250 G           1
 * 10   Schlafsack           90 G           4
 * --------------------------------------------------
 *
 * SONDERANGEBOT:
 * 3 Wasserflaschen für nur 12 Goldmünzen!
 *
 * Dein Guthaben: 350 Goldmünzen
 *
 * [1] Gegenstand kaufen
 * [2] Gegenstand verkaufen
 * [3] Sonderangebote anzeigen
 * [0] Laden verlassen
 *
 * ==================================================
 *
 * Achte besonders darauf, dass die Spalten
 * möglichst ordentlich untereinanderstehen.
 *
 * Das Kaufen und Verkaufen muss noch nicht funktionieren.
 * Alle Preise und Bestände werden nur als Text ausgegeben.
 *
 *
 * ----------------------------------------------------------
 * BONUS 3: AbenteuerMissionen.java
 * ----------------------------------------------------------
 *
 * Die Entdeckergilde benötigt ein digitales Missionssystem.
 *
 * Erstelle eine Übersicht mit mindestens fünf
 * verschiedenen Abenteuermissionen.
 *
 * Jede Mission soll folgende Angaben besitzen:
 *
 * - Missionsnummer
 * - Missionsname
 * - Auftraggeber
 * - Beschreibung
 * - Einsatzort
 * - Schwierigkeitsgrad
 * - Benötigte Ausrüstung
 * - Belohnung
 * - Erfahrungspunkte
 * - Missionsstatus
 *
 * Beispielausgabe:
 *
 * ================================================
 *               EXPEDITIONSZENTRALE
 * ================================================
 *
 * [HAUPTMISSION 001]
 *
 * Name: Das Geheimnis der verlorenen Insel
 * Auftraggeber: Professor Miller
 * Beschreibung: Finde den verschollenen Sonnentempel.
 * Einsatzort: Insel der Vergessenen
 * Schwierigkeit: Schwer
 * Ausrüstung: Kompass und Schatzkarte
 * Belohnung: 500 Goldmünzen
 * Erfahrungspunkte: 1000 XP
 * Status: Aktiv
 *
 * ------------------------------------------------
 *
 * [NEBENMISSION 002]
 *
 * Name: Die verschwundene Expedition
 * Auftraggeber: Entdeckergilde
 * Beschreibung: Suche nach vermissten Forschern.
 * Einsatzort: Nördlicher Dschungel
 * Schwierigkeit: Mittel
 * Ausrüstung: Taschenlampe und Funkgerät
 * Belohnung: 250 Goldmünzen
 * Erfahrungspunkte: 500 XP
 * Status: Offen
 *
 * ------------------------------------------------
 *
 * Weitere mögliche Missionen:
 *
 * - Eine verschollene Schatzkarte finden
 * - Einen geheimen Wasserfall entdecken
 * - Eine unbekannte Höhle erforschen
 * - Einen Berggipfel erreichen
 * - Ein altes Rätsel entschlüsseln
 * - Eine versunkene Stadt entdecken
 * - Eine verlassene Forschungsstation untersuchen
 * - Eine seltene Pflanze dokumentieren
 *
 * Erfinde eigene Missionen und passende Belohnungen.
 *
 *
 * ----------------------------------------------------------
 * BONUS 4: AbenteuerStatusAnzeige.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Statusanzeige, wie man sie aus
 * verschiedenen Abenteuer-Computerspielen kennt.
 *
 * Stelle die Werte mithilfe von Textzeichen
 * als Fortschrittsbalken dar.
 *
 * Beispielausgabe:
 *
 * ================================================
 *                ABENTEURERSTATUS
 * ================================================
 *
 * Name: Alex Morgan
 * Klasse: Archäologe
 * Level: 5
 * Erfahrung: 750/1000 XP
 *
 * Leben:      [##########] 100%
 * Ausdauer:   [########--]  80%
 * Nahrung:    [######----]  60%
 * Wasser:     [#######---]  70%
 * Energie:    [#########-]  90%
 * Erfahrung:  [#######---]  75%
 *
 * ------------------------------------------------
 *
 * [CHARAKTERWERTE]
 *
 * Stärke:          45
 * Intelligenz:     90
 * Geschwindigkeit: 60
 * Geschicklichkeit: 75
 *
 * [AUSRUESTUNG]
 *
 * Rucksack: Expeditionsrucksack
 * Werkzeug: Multitool
 * Navigation: Goldener Kompass
 *
 * [SPIELFORTSCHRITT]
 *
 * Goldmünzen: 1250
 * Entdeckte Gebiete: 8
 * Erkundete Höhlen: 4
 * Gefundene Artefakte: 6
 * Gelöste Rätsel: 12
 * Abgeschlossene Missionen: 9
 * Spielzeit: 08:45:30
 *
 * ================================================
 * Aktueller Standort: Tempel der Sonne
 * Zustand: Abenteuerbereit
 * ================================================
 *
 * Die Fortschrittsbalken werden vollständig
 * von Hand mit Textzeichen erstellt.
 *
 * Es sind noch keine Berechnungen notwendig.
 *
 *
 * ----------------------------------------------------------
 * BONUS 5: AbenteuerWeltkarte.java
 * ----------------------------------------------------------
 *
 * Erstelle eine kleine Weltkarte einer geheimnisvollen
 * Insel ausschließlich mit Textzeichen.
 *
 * Die Karte soll mindestens zehn Orte enthalten.
 *
 * Mögliche Orte:
 *
 * - Hafen der Entdecker
 * - Verlassene Forschungsstation
 * - Nördlicher Dschungel
 * - Kristallhöhle
 * - Tempel der Sonne
 * - Tempel des Mondes
 * - Vergessene Stadt
 * - Goldener Wasserfall
 * - Vulkan
 * - Piratenbucht
 * - Verlorenes Tal
 * - Geheimer Schatzstrand
 *
 * Beispielausgabe:
 *
 * ==================================================
 *               INSEL DER VERGESSENEN
 * ==================================================
 *
 *                       N
 *                       |
 *                  W ---+--- O
 *                       |
 *                       S
 *
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * ~                                                ~
 * ~       [VULKAN]        [KRISTALLHOEHLE]          ~
 * ~                                                ~
 * ~  [DSCHUNGEL]          [TEMPEL DER SONNE]        ~
 * ~                                                ~
 * ~         [WASSERFALL]        [ALTE STADT]        ~
 * ~                                                ~
 * ~  [PIRATENBUCHT]             [VERLORENES TAL]    ~
 * ~                                                ~
 * ~         [FORSCHUNGSSTATION]                    ~
 * ~                                                ~
 * ~                   [HAFEN]        [STRAND]       ~
 * ~                                                ~
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *
 * LEGENDE:
 *
 * [NAME] = Entdeckter Ort
 *   ~    = Wasser
 *   ^    = Berge
 *   T    = Dschungel
 *   ?    = Unbekannter Ort
 *   X    = Gefahrengebiet
 *   P    = Spielerposition
 *   S    = Schatz
 *
 * Aktueller Standort: Hafen der Entdecker
 * Entdeckte Gebiete: 3
 * Unbekannte Gebiete: 8
 *
 * ==================================================
 *
 * Zusatzaufgabe:
 *
 * Ergänze deine Karte um Flüsse, Berge, Wälder,
 * versteckte Wege und geheime Schatzkammern.
 *
 * Du darfst deine eigene Abenteuerwelt gestalten.
 *
 *
 * ----------------------------------------------------------
 * BONUS 6: Expeditionstagebuch.java
 * ----------------------------------------------------------
 *
 * Der Abenteurer möchte seine täglichen Erlebnisse
 * und Entdeckungen in einem Tagebuch festhalten.
 *
 * Erstelle ein digitales Expeditionstagebuch
 * mit mindestens fünf verschiedenen Einträgen.
 *
 * Jeder Eintrag soll folgende Angaben enthalten:
 *
 * - Expeditionstag
 * - Uhrzeit
 * - Standort
 * - Wetter
 * - Entdeckung
 * - Besondere Ereignisse
 * - Gefundene Gegenstände
 * - Nächstes Ziel
 *
 * Beispielausgabe:
 *
 * ================================================
 *              EXPEDITIONSTAGEBUCH
 * ================================================
 *
 * Expedition: Die verlorene Insel
 * Abenteurer: Alex Morgan
 *
 * [TAG 01 - DIE ANKUNFT]
 *
 * Uhrzeit: 09:30 Uhr
 * Standort: Hafen der Entdecker
 * Wetter: Sonnig
 *
 * Ereignis:
 * Nach einer langen Schiffsreise haben wir endlich
 * die geheimnisvolle Insel erreicht.
 *
 * Entdeckung: Verlassene Forschungsstation
 * Gefundener Gegenstand: Alte Landkarte
 * Nächstes Ziel: Nördlicher Dschungel
 *
 * ------------------------------------------------
 *
 * [TAG 02 - DER DSCHUNGEL]
 *
 * Uhrzeit: 14:15 Uhr
 * Standort: Goldener Wasserfall
 * Wetter: Leichter Regen
 *
 * Ereignis:
 * Hinter einem Wasserfall haben wir einen
 * geheimnisvollen Eingang entdeckt.
 *
 * Entdeckung: Verborgene Höhle
 * Gefundener Gegenstand: Bronzeschlüssel
 * Nächstes Ziel: Kristallhöhle
 *
 * ------------------------------------------------
 *
 * [TAG 03 - DIE KRISTALLHOEHLE]
 *
 * Uhrzeit: 11:45 Uhr
 * Standort: Kristallhöhle
 * Wetter: Bewölkt
 *
 * Ereignis:
 * Die Wände der Höhle leuchten in verschiedenen
 * Farben. Eine alte Inschrift weist den Weg
 * zu einem längst vergessenen Tempel.
 *
 * Entdeckung: Antike Inschrift
 * Gefundener Gegenstand: Blauer Kristall
 * Nächstes Ziel: Tempel der Sonne
 *
 * ================================================
 * Expedition wird fortgesetzt ...
 * ================================================
 *
 * Schreibe mindestens zwei weitere Tagebucheinträge.
 * Erfinde eine eigene zusammenhängende Geschichte.
 *
 *
 * ----------------------------------------------------------
 * BONUS 7: AbenteuerRaetsel.java
 * ----------------------------------------------------------
 *
 * In den alten Tempeln befinden sich verschiedene
 * Rätsel, die der Abenteurer lösen muss.
 *
 * Erstelle ein digitales Rätselbuch mit mindestens
 * fünf unterschiedlichen Rätseln.
 *
 * Jedes Rätsel soll folgende Angaben enthalten:
 *
 * - Rätselnummer
 * - Name
 * - Fundort
 * - Beschreibung
 * - Mögliche Antworten
 * - Hinweis
 * - Schwierigkeitsgrad
 * - Belohnung
 * - Status
 *
 * Beispielausgabe:
 *
 * ================================================
 *                ANTIKE RAETSEL
 * ================================================
 *
 * [RAETSEL 001 - DAS GEHEIMNIS DER ZEIT]
 *
 * Fundort: Tempel der Sonne
 * Schwierigkeit: Einfach
 *
 * Frage:
 * Was hat Zeiger, aber keine Hände?
 *
 * [A] Ein Kompass
 * [B] Eine Uhr
 * [C] Ein Spiegel
 * [D] Eine Schatztruhe
 *
 * Hinweis: Es zeigt dir die Zeit.
 *
 * Belohnung: 50 Goldmünzen
 * Status: Ungelöst
 *
 * ------------------------------------------------
 *
 * [RAETSEL 002 - DER GEHEIME SCHLUESSEL]
 *
 * Fundort: Halle der Statuen
 * Schwierigkeit: Mittel
 *
 * Frage:
 * Was wird größer, je mehr man davon wegnimmt?
 *
 * [A] Ein Berg
 * [B] Ein Baum
 * [C] Ein Loch
 * [D] Ein Fluss
 *
 * Hinweis: Denke an eine Ausgrabung.
 *
 * Belohnung: Bronzeschlüssel
 * Status: Ungelöst
 *
 * ================================================
 *
 * Erfinde drei weitere Rätsel mit eigenen Antworten.
 *
 * Die Antworten müssen noch nicht überprüft werden.
 * Es geht ausschließlich um die Textdarstellung.
 *
 *
 * ----------------------------------------------------------
 * BONUS 8: AbenteuerSchatzsammlung.java
 * ----------------------------------------------------------
 *
 * Nach mehreren Expeditionen besitzt der Abenteurer
 * eine umfangreiche Sammlung wertvoller Schätze.
 *
 * Erstelle eine digitale Schatzsammlung mit
 * mindestens acht verschiedenen Gegenständen.
 *
 * Jeder Schatz soll folgende Informationen besitzen:
 *
 * - Schatznummer
 * - Name
 * - Fundort
 * - Seltenheit
 * - Wert
 * - Zustand
 *
 * Beispielausgabe:
 *
 * ========================================================
 *                    SCHATZSAMMLUNG
 * ========================================================
 *
 * ID   SCHATZ                 SELTENHEIT         WERT
 * --------------------------------------------------------
 * 01   Goldmünze              Gewöhnlich          10 G
 * 02   Silberring             Gewöhnlich          50 G
 * 03   Blauer Kristall        Selten             150 G
 * 04   Antiker Schlüssel      Selten             200 G
 * 05   Goldener Kompass       Episch             750 G
 * 06   Kristallschädel        Episch            1500 G
 * 07   Verfluchte Krone       Legendär          5000 G
 * 08   Auge der Sonne         Legendär         15000 G
 * --------------------------------------------------------
 *
 * [SAMMLUNGSFORTSCHRITT]
 *
 * Gewöhnlich: [########--] 80%
 * Selten:     [######----] 60%
 * Episch:     [####------] 40%
 * Legendär:   [##--------] 20%
 *
 * Gefundene Schätze: 8
 * Mögliche Schätze: 40
 * Sammlungsfortschritt: 20%
 *
 * ========================================================
 *
 * Ergänze für jeden Schatz einen eigenen Detailabschnitt
 * mit Fundort und Erhaltungszustand.
 *
 * Alle Werte und Fortschrittsbalken werden von Hand
 * als Text ausgegeben und noch nicht berechnet.
 *
 *
 * ==========================================================
 *                   ENDE DER UEBUNGEN
 * ==========================================================
 *
 * Herzlichen Glückwunsch, Abenteurer!
 *
 * Du hast die ersten Bestandteile deines eigenen
 * Abenteuer-Konsolenrollenspiels entwickelt.
 *
 * Im nächsten Kapitel lernst du Variablen kennen.
 *
 * Damit kannst du später folgende Werte speichern:
 *
 * - Spielernamen
 * - Charakterklassen
 * - Lebenspunkte
 * - Ausdauer
 * - Hunger und Durst
 * - Erfahrungspunkte
 * - Charakterlevel
 * - Goldmünzen
 * - Inventarplätze
 * - Anzahl der Schätze
 * - Anzahl der Schlüssel
 * - Entdeckte Gebiete
 * - Gelöste Rätsel
 * - Missionsfortschritt
 * - Spielzeit
 *
 * Mit jedem weiteren Java-Kapitel kannst du dein
 * Abenteuerspiel um neue Funktionen erweitern.
 *
 * Dein größtes Abenteuer hat gerade erst begonnen!
 *
 * ==========================================================
 */
}
