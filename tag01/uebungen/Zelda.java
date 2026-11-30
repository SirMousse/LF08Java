package tag01.uebungen;

public class Zelda {
    /*
 * ==========================================================
 * THE LEGEND OF ZELDA (30 Minuten)
 * ==========================================================
 *
 * Willkommen im Königreich Hyrule!
 *
 * Eine dunkle Macht bedroht das Königreich.
 * Prinzessin Zelda benötigt die Hilfe eines mutigen Helden,
 * um Hyrule vor dem Untergang zu bewahren.
 *
 * Deine Aufgabe als Java-Entwickler besteht darin,
 * verschiedene Programme für die Welt von Zelda
 * und dein eigenes Abenteuer zu erstellen.
 *
 * LERNZIELE:
 * - Selbstständig Java-Dateien erstellen
 * - System.out.println() anwenden
 * - System.out.print() anwenden
 * - Leerzeilen erzeugen
 * - Texte übersichtlich formatieren
 * - Eigene Rahmen und Menüs gestalten
 * - Erste Bestandteile eines Rollenspiels entwickeln
 *
 * WICHTIG:
 * Verwende noch keine Variablen, Scanner, Schleifen
 * oder Bedingungen. Diese kommen in späteren Kapiteln.
 *
 * Arbeite ausschließlich mit einfachen Textausgaben.
 * Sämtliche Zahlen und Werte werden vorerst nur
 * als Text ausgegeben und nicht berechnet.
 *
 * Die Spielwerte in den Beispielen sind teilweise
 * frei erfunden und dürfen verändert werden.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 1: HeldenAusweis.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Die königliche Verwaltung von Hyrule benötigt
 * digitale Ausweise für ihre Helden und Abenteurer.
 *
 * Erstelle einen persönlichen Heldenausweis für Link
 * oder einen selbst erfundenen Charakter.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Name
 * - Alter
 * - Volk
 * - Herkunft
 * - Charakterklasse
 * - Aufgabe
 * - Waffe
 * - Schild
 * - Lebensenergie
 * - Ausdauer
 * - Besondere Fähigkeit
 * - Aktueller Status
 *
 * Beispielausgabe:
 *
 * ========================================
 *          KOENIGREICH HYRULE
 *             HELDEN-AUSWEIS
 * ========================================
 *
 * Ausweisnummer: HY-001
 * Name: Link
 * Alter: 17 Jahre
 * Volk: Hylianer
 * Herkunft: Hyrule
 * Charakterklasse: Schwertkämpfer
 * Aufgabe: Das Königreich beschützen
 *
 * [AUSRUESTUNG]
 * Waffe: Master-Schwert
 * Schild: Hylia-Schild
 * Kleidung: Recken-Gewand
 *
 * [EIGENSCHAFTEN]
 * Lebensenergie: 10/10 Herzen
 * Ausdauer: 100/100
 * Fähigkeit: Schwertkampf
 * Triforce: Mut
 *
 * ========================================
 * Status: Bereit für das Abenteuer
 * Genehmigt durch: Prinzessin Zelda
 * ========================================
 *
 * Zusatzaufgabe:
 * Erstelle unterhalb des ersten Ausweises einen
 * zweiten Ausweis für einen anderen Charakter.
 *
 * Mögliche Charaktere:
 *
 * - Zelda
 * - Impa
 * - Sidon
 * - Mipha
 * - Daruk
 * - Revali
 * - Urbosa
 *
 * Trenne beide Ausweise durch zwei Leerzeilen.
 * Verwende unterschiedliche Fähigkeiten und Rahmen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 2: MonsterAkte.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Die Forscher von Hyrule untersuchen die verschiedenen
 * Monster und Kreaturen des Königreichs.
 *
 * Sie benötigen ein digitales Monster-Handbuch,
 * in dem alle wichtigen Informationen stehen.
 *
 * Erstelle eine Monster-Akte für einen Gegner
 * aus der Welt von Zelda.
 *
 * Folgende Informationen sollen enthalten sein:
 *
 * - Identifikationsnummer
 * - Name
 * - Monsterart
 * - Größe
 * - Gewicht
 * - Lebensraum
 * - Lebenspunkte
 * - Angriffsstärke
 * - Verteidigung
 * - Besondere Fähigkeit
 * - Schwachstelle
 * - Gefahrenstufe
 * - Mögliche Belohnung
 * - Aktueller Status
 *
 * Beispielausgabe:
 *
 * +--------------------------------------+
 *           HYRULE MONSTER-HANDBUCH
 * +--------------------------------------+
 *
 * Identifikationsnummer: M-001
 * Name: Roter Bokblin
 * Monsterart: Bokblin
 * Größe: 150 cm
 * Gewicht: 65 kg
 * Lebensraum: Ebene von Hyrule
 *
 * [KAMPFWERTE]
 * Lebenspunkte: 50/50
 * Angriffsstärke: 15
 * Verteidigung: 10
 * Geschwindigkeit: Mittel
 *
 * [BESONDERHEITEN]
 * Fähigkeit: Nahkampf
 * Schwachstelle: Geringe Verteidigung
 * Gefahrenstufe: Niedrig
 *
 * [BELOHNUNGEN]
 * - Bokblin-Horn
 * - Bokblin-Zahn
 * - 10 Erfahrungspunkte
 *
 * +--------------------------------------+
 * Status: Entdeckt
 * +--------------------------------------+
 *
 * Zusatzaufgabe:
 * Erstelle eine zweite Monster-Akte.
 *
 * Mögliche Monster:
 *
 * - Moblin
 * - Leune
 * - Echsalfos
 * - Hinox
 * - Iwarok
 * - Schleim
 * - Griock
 *
 * Die Eigenschaften und Werte darfst du selbst erfinden.
 * Verwende für die zweite Akte einen anderen Rahmen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 3: HyruleInventar.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Link bereitet sich auf eine lange Reise durch Hyrule vor.
 *
 * Dafür benötigt er eine übersichtliche Liste seiner
 * Waffen, Schilde, Materialien und Lebensmittel.
 *
 * Erstelle ein Programm, das sein Inventar ausgibt.
 *
 * Unterteile das Inventar in folgende Kategorien:
 *
 * - Waffen
 * - Schilde
 * - Bögen und Pfeile
 * - Rüstung
 * - Lebensmittel
 * - Materialien
 * - Besondere Gegenstände
 *
 * Jede Kategorie soll mindestens zwei Einträge enthalten.
 * Zwischen den Kategorien soll eine Leerzeile stehen.
 *
 * Beispielausgabe:
 *
 * ========================================
 *              HYRULE-INVENTAR
 * ========================================
 *
 * Besitzer: Link
 * Inventarstatus: Einsatzbereit
 *
 * [WAFFEN]
 * - 1x Master-Schwert
 * - 1x Ritterschwert
 *
 * [SCHILDE]
 * - 1x Hylia-Schild
 * - 1x Holzschild
 *
 * [BOEGEN UND PFEILE]
 * - 1x Ritterbogen
 * - 30x Holzpfeile
 * - 10x Feuerpfeile
 *
 * [RUESTUNG]
 * - 1x Recken-Gewand
 * - 1x Hylia-Hose
 *
 * [LEBENSMITTEL]
 * - 5x Apfel
 * - 3x Hyrule-Pilz
 * - 2x Fleischspieß
 *
 * [MATERIALIEN]
 * - 4x Feuerstein
 * - 3x Bernstein
 * - 2x Bokblin-Horn
 *
 * [BESONDERE GEGENSTAENDE]
 * - 1x Parasegel
 * - 1x Shiekah-Stein
 *
 * ========================================
 * Rubine: 250
 * Inventarplätze: 18/30
 * ========================================
 *
 * Zusatzaufgabe:
 * Ergänze unterhalb des Inventars eine Übersicht
 * über die aktuell ausgerüsteten Gegenstände.
 *
 * Beispiel:
 *
 * [AKTIVE AUSRUESTUNG]
 *
 * Waffe: Master-Schwert
 * Angriff: 30
 * Schild: Hylia-Schild
 * Verteidigung: 90
 * Bogen: Ritterbogen
 * Pfeile: 30
 *
 * Verwende mindestens zweimal System.out.print(),
 * um mehrere Textausgaben in derselben Zeile
 * darzustellen.
 *
 * Alle Werte werden noch nicht berechnet.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 4: HyruleDungeon.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Link hat einen geheimnisvollen Tempel entdeckt.
 *
 * Bevor er den Dungeon betritt, benötigt er eine
 * Übersicht über die Räume, Gegner und Schätze.
 *
 * Erstelle ein Programm, das einen selbst erfundenen
 * Dungeon aus der Welt von Zelda beschreibt.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Name des Dungeons
 * - Standort
 * - Element
 * - Schwierigkeitsgrad
 * - Mindestens fünf Räume
 * - Gegner
 * - Rätsel
 * - Endgegner
 * - Belohnungen
 * - Fortschritt
 *
 * Beispielausgabe:
 *
 * ================================================
 *               DER TEMPEL DES FEUERS
 * ================================================
 *
 * Standort: Todesberg
 * Element: Feuer
 * Schwierigkeit: Schwer
 * Empfohlene Lebensenergie: 8 Herzen
 *
 * [RAUM 01 - EINGANGSHALLE]
 * Gegner: 2 Feuer-Schleime
 * Aufgabe: Eingang erkunden
 * Status: Abgeschlossen
 *
 * [RAUM 02 - LAVAKAMMER]
 * Gegner: 3 Bokblins
 * Aufgabe: Verborgenen Schalter finden
 * Status: Abgeschlossen
 *
 * [RAUM 03 - RAETSELKAMMER]
 * Aufgabe: Drei Fackeln entzünden
 * Belohnung: Kleiner Schlüssel
 * Status: Offen
 *
 * [RAUM 04 - SCHATZKAMMER]
 * Schatz: Feuerbogen
 * Benötigt: Kleiner Schlüssel
 * Status: Verschlossen
 *
 * [RAUM 05 - BOSSRAUM]
 * Endgegner: Feuer-Golem
 * Lebenspunkte: 500/500
 * Gefahrenstufe: Sehr hoch
 * Status: Verschlossen
 *
 * ------------------------------------------------
 *
 * [DUNGEON-BELOHNUNGEN]
 *
 * - 1x Herzcontainer
 * - 1x Feuer-Medaillon
 * - 300 Rubine
 * - 500 Erfahrungspunkte
 *
 * ================================================
 * Fortschritt: 2 von 5 Räumen
 * Dungeonstatus: Nicht abgeschlossen
 * ================================================
 *
 * Zusatzaufgabe:
 * Erstelle eine kleine Dungeon-Karte aus Textzeichen.
 *
 * Beispiel:
 *
 *              [BOSS]
 *                 |
 *              [RAUM 4]
 *                 |
 * [SCHATZ] --- [RAUM 3]
 *                 |
 *              [RAUM 2]
 *                 |
 *              [EINGANG]
 *
 * Erfinde einen zusätzlichen geheimen Raum
 * mit einem besonderen Schatz.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 5: ZeldaStartbildschirm.java (7 Minuten)
 * ----------------------------------------------------------
 *
 * Du entwickelst dein eigenes textbasiertes Rollenspiel
 * im Universum von The Legend of Zelda.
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
 * #             THE LEGEND OF ZELDA              #
 * #              THE LOST TRIFORCE               #
 * #                                              #
 * ################################################
 *
 *                  /\
 *                 /__\
 *                /\  /\
 *               /__\/__\
 *
 * Willkommen im Königreich Hyrule!
 *
 * Eine uralte Dunkelheit ist erwacht.
 * Die Macht des Triforce droht verloren zu gehen.
 * Geheimnisvolle Tempel warten auf ihre Entdeckung.
 *
 * Nur ein mutiger Held kann Hyrule noch retten.
 *
 * Dein Abenteuer beginnt jetzt!
 *
 * ----------------- HAUPTMENUE -------------------
 *
 * [1] Neues Abenteuer starten
 * [2] Spielstand laden
 * [3] Helden erstellen
 * [4] Inventar anzeigen
 * [5] Weltkarte öffnen
 * [6] Monster-Handbuch öffnen
 * [7] Quest-Tagebuch öffnen
 * [8] Einstellungen
 * [9] Mitwirkende anzeigen
 * [0] Spiel verlassen
 *
 * ------------------------------------------------
 *
 * Bitte wähle einen Menüpunkt aus.
 *
 * Spielmodus: Einzelspieler
 * Schwierigkeit: Normal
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
 * Erstelle eine weitere kleine ASCII-Zeichnung.
 *
 * Mögliche Motive:
 *
 * - Das Triforce
 * - Das Master-Schwert
 * - Der Hylia-Schild
 * - Ein Herzcontainer
 * - Eine Schatztruhe
 * - Schloss Hyrule
 * - Ein Rubin
 *
 * Beispiel für ein Schwert:
 *
 *                 /\
 *                 ||
 *                 ||
 *                 ||
 *                 ||
 *              ========
 *                 ||
 *                 ||
 *                 OO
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
 * BONUS 1: HyruleCharakterAuswahl.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Charakterauswahl für dein Zelda-Spiel.
 *
 * Der Spieler soll zwischen mindestens vier
 * verschiedenen Charakteren oder Völkern wählen können.
 *
 * Mögliche Völker:
 *
 * - Hylianer
 * - Zora
 * - Goronen
 * - Orni
 * - Gerudo
 * - Shiekah
 *
 * Jeder Charakter soll folgende Eigenschaften besitzen:
 *
 * - Name
 * - Volk
 * - Charakterklasse
 * - Lebensenergie
 * - Ausdauer
 * - Angriff
 * - Verteidigung
 * - Geschwindigkeit
 * - Magische Energie
 * - Spezialfähigkeit
 * - Startausrüstung
 *
 * Beispielausgabe:
 *
 * ========================================
 *            CHARAKTER 01 - ZORA
 * ========================================
 *
 * Name: Sidon
 * Volk: Zora
 * Klasse: Wasserkrieger
 *
 * Lebensenergie:    120/120
 * Ausdauer:          90/100
 * Angriff:           75/100
 * Verteidigung:      70/100
 * Geschwindigkeit:   85/100
 * Magische Energie:  80/100
 *
 * Spezialfähigkeit: Wasserbeherrschung
 *
 * Startausrüstung:
 * - 1x Zora-Speer
 * - 1x Zora-Schild
 * - 3x Heiltrank
 *
 * ========================================
 *
 * Erstelle für jeden Charakter einen eigenen Rahmen.
 * Die Spielwerte darfst du selbst erfinden.
 *
 *
 * ----------------------------------------------------------
 * BONUS 2: HyruleHaendler.java
 * ----------------------------------------------------------
 *
 * In einem kleinen Dorf in Hyrule befindet sich
 * ein Händler für Waffen, Lebensmittel und Materialien.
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
 * - Preise in Rubinen
 * - Verfügbare Stückzahlen
 * - Sonderangebote
 * - Aktuelles Guthaben des Spielers
 *
 * Beispielausgabe:
 *
 * ==================================================
 *              TERRIS ABENTEURER-LADEN
 * ==================================================
 *
 * Händler: Terri
 * Standort: Stall der Ebene
 * Währung: Rubine
 *
 * ID   GEGENSTAND          PREIS       BESTAND
 * --------------------------------------------------
 * 01   Apfel                 5 R          20
 * 02   Hyrule-Pilz          10 R          15
 * 03   Holzpfeile           20 R          30
 * 04   Holzschild           50 R           4
 * 05   Ritterschwert       150 R           2
 * 06   Ritterbogen         120 R           3
 * 07   Heiltrank            60 R           8
 * 08   Ausdauertrank        80 R           5
 * 09   Feuerstein           15 R          10
 * 10   Bernstein            30 R           6
 * --------------------------------------------------
 *
 * SONDERANGEBOT:
 * 10 Holzpfeile für nur 15 Rubine!
 *
 * Dein Guthaben: 350 Rubine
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
 * BONUS 3: HyruleQuestTagebuch.java
 * ----------------------------------------------------------
 *
 * Link benötigt ein digitales Quest-Tagebuch,
 * um seine Abenteuer und Aufgaben zu verwalten.
 *
 * Erstelle eine Übersicht mit mindestens fünf Quests.
 *
 * Jede Quest soll folgende Angaben besitzen:
 *
 * - Questnummer
 * - Questname
 * - Questgeber
 * - Beschreibung
 * - Einsatzort
 * - Schwierigkeitsgrad
 * - Belohnung
 * - Erfahrungspunkte
 * - Queststatus
 *
 * Beispielausgabe:
 *
 * ========================================
 *              QUEST-TAGEBUCH
 * ========================================
 *
 * [HAUPTQUEST 001]
 *
 * Name: Rette das Königreich
 * Questgeber: Prinzessin Zelda
 * Beschreibung: Finde die verlorenen Triforce-Teile.
 * Einsatzort: Hyrule
 * Schwierigkeit: Legendär
 * Belohnung: 1000 Rubine
 * Erfahrungspunkte: 2000 XP
 * Status: Aktiv
 *
 * ----------------------------------------
 *
 * [NEBENQUEST 002]
 *
 * Name: Die verlorenen Hühner
 * Questgeber: Dorfbewohner
 * Beschreibung: Finde fünf entlaufene Hühner.
 * Einsatzort: Kakariko
 * Schwierigkeit: Einfach
 * Belohnung: 50 Rubine
 * Erfahrungspunkte: 100 XP
 * Status: Offen
 *
 * ----------------------------------------
 *
 * Weitere mögliche Quests:
 *
 * - Einen geheimen Schrein entdecken
 * - Einen Leunen besiegen
 * - Zehn Äpfel sammeln
 * - Ein seltenes Pferd finden
 * - Einen verlorenen Schatz suchen
 * - Das Master-Schwert finden
 * - Einen geheimen Tempel erkunden
 *
 * Erfinde eigene Quests und passende Belohnungen.
 *
 *
 * ----------------------------------------------------------
 * BONUS 4: ZeldaStatusAnzeige.java
 * ----------------------------------------------------------
 *
 * Erstelle eine Statusanzeige, wie man sie aus
 * verschiedenen Zelda-Spielen kennt.
 *
 * Stelle die Werte mithilfe von Textzeichen
 * als Fortschrittsbalken dar.
 *
 * Beispielausgabe:
 *
 * ================================================
 *                 HELDENSTATUS
 * ================================================
 *
 * Name: Link
 * Level: 12
 * Erfahrung: 750/1000 XP
 *
 * Herzen:     [O][O][O][O][O][O][O][O][ ][ ]
 *
 * Leben:      [########--]  80%
 * Ausdauer:   [######----]  60%
 * Magie:      [#######---]  70%
 * Erfahrung:  [#######---]  75%
 *
 * ------------------------------------------------
 *
 * [KAMPFWERTE]
 *
 * Angriff:          45
 * Verteidigung:     30
 * Geschwindigkeit:  25
 *
 * [AUSRUESTUNG]
 *
 * Waffe: Master-Schwert
 * Schild: Hylia-Schild
 * Bogen: Ritterbogen
 *
 * [SPIELFORTSCHRITT]
 *
 * Rubine: 1250
 * Entdeckte Schreine: 24
 * Gefundene Krogs: 15
 * Abgeschlossene Quests: 18
 * Besiegte Endgegner: 3
 * Spielzeit: 12:45:30
 *
 * ================================================
 * Aktueller Standort: Kakariko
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
 * BONUS 5: HyruleWeltkarte.java
 * ----------------------------------------------------------
 *
 * Erstelle eine kleine Weltkarte von Hyrule
 * ausschließlich mit Textzeichen.
 *
 * Die Karte soll mindestens acht Orte enthalten.
 *
 * Mögliche Orte:
 *
 * - Schloss Hyrule
 * - Kakariko
 * - Hateno
 * - Gerudo-Stadt
 * - Goronia
 * - Dorf der Orni
 * - Dorf der Zoras
 * - Todesberg
 * - Vergessener Tempel
 * - Verlorene Wälder
 *
 * Beispiel einer frei gestalteten Spielkarte:
 *
 * ==================================================
 *                   KARTE VON HYRULE
 * ==================================================
 *
 *                       N
 *                       |
 *                  W ---+--- O
 *                       |
 *                       S
 *
 * +------------------------------------------------+
 * |                                                |
 * | [ORNI]        [WAELDER]          [TODESBERG]   |
 * |                                                |
 * |                    [SCHLOSS]       [GORONIA]   |
 * |                                                |
 * |          [HYRULE-EBENE]                        |
 * |                                     [ZORAS]    |
 * |                                                |
 * | [GERUDO]          [KAKARIKO]                   |
 * |                                    [HATENO]    |
 * |                                                |
 * +------------------------------------------------+
 *
 * LEGENDE:
 *
 * [NAME] = Entdeckter Ort
 *   ?    = Unbekannter Ort
 *   X    = Gefahrengebiet
 *   P    = Spielerposition
 *   S    = Schatz
 *
 * Aktueller Standort: Kakariko
 * Entdeckte Gebiete: 8
 *
 * ==================================================
 *
 * Zusatzaufgabe:
 * Ergänze deine Karte um Flüsse, Berge, Wälder,
 * Schreine und geheime Schatzkammern.
 *
 * Die Karte muss nicht geografisch korrekt sein.
 * Du darfst dein eigenes Hyrule gestalten.
 *
 *
 * ----------------------------------------------------------
 * BONUS 6: ZeldaKochbuch.java
 * ----------------------------------------------------------
 *
 * Link möchte verschiedene Gerichte zubereiten,
 * um seine Lebensenergie und Ausdauer aufzufüllen.
 *
 * Erstelle ein digitales Kochbuch mit mindestens
 * fünf unterschiedlichen Rezepten.
 *
 * Jedes Rezept soll folgende Informationen enthalten:
 *
 * - Rezeptnummer
 * - Name des Gerichts
 * - Benötigte Zutaten
 * - Wiederhergestellte Herzen
 * - Besondere Wirkung
 * - Wirkungsdauer
 * - Verkaufswert
 *
 * Beispielausgabe:
 *
 * ========================================
 *              LINKS KOCHBUCH
 * ========================================
 *
 * [REZEPT 001]
 *
 * Name: Gebratene Äpfel
 *
 * Zutaten:
 * - 3x Apfel
 *
 * Heilung: 3 Herzen
 * Wirkung: Lebensenergie wiederherstellen
 * Verkaufswert: 15 Rubine
 *
 * ----------------------------------------
 *
 * [REZEPT 002]
 *
 * Name: Scharfes Pilzgericht
 *
 * Zutaten:
 * - 2x Hyrule-Pilz
 * - 2x Chili
 *
 * Heilung: 4 Herzen
 * Wirkung: Kälteschutz
 * Wirkungsdauer: 5 Minuten
 * Verkaufswert: 35 Rubine
 *
 * ----------------------------------------
 *
 * Weitere mögliche Rezepte:
 *
 * - Fleischspieß
 * - Ausdauertrank
 * - Fischgericht
 * - Honigapfel
 * - Pilzsuppe
 * - Feen-Elixier
 *
 * Die Zutaten und Spielwerte darfst du selbst erfinden.
 * Das Kochen muss noch nicht funktionieren.
 *
 *
 * ==========================================================
 *                   ENDE DER UEBUNGEN
 * ==========================================================
 *
 * Herzlichen Glückwunsch, Held von Hyrule!
 *
 * Du hast die ersten Bestandteile deines eigenen
 * Zelda-Konsolenrollenspiels entwickelt.
 *
 * Im nächsten Kapitel lernst du Variablen kennen.
 *
 * Damit kannst du später folgende Werte speichern:
 *
 * - Spielernamen
 * - Lebensenergie
 * - Herzen
 * - Ausdauer
 * - Magische Energie
 * - Angriffsstärke
 * - Verteidigung
 * - Erfahrungspunkte
 * - Charakterlevel
 * - Rubine
 * - Inventarplätze
 * - Anzahl der Pfeile
 * - Anzahl der Schlüssel
 * - Questfortschritt
 * - Dungeonfortschritt
 *
 * Mit jedem weiteren Java-Kapitel kannst du dein
 * Zelda-Rollenspiel um neue Funktionen erweitern.
 *
 * ==========================================================
 */
}
