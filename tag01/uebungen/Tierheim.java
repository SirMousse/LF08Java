package tag01.uebungen;

public class Tierheim {
    /*
 * ==========================================================
 * TIERHEIM (30 Minuten)
 * ==========================================================
 *
 * Willkommen im Tierheim Pfotenparadies!
 *
 * Jeden Tag werden im Tierheim verschiedene Tiere
 * aufgenommen, gepflegt, gefüttert und vermittelt.
 *
 * Die Mitarbeiter benötigen eine eigene Software,
 * um den Überblick über alle Tiere, Mitarbeiter,
 * Futtervorräte und Vermittlungen zu behalten.
 *
 * Deine Aufgabe als Java-Entwickler besteht darin,
 * die ersten Programme für das Tierheim zu erstellen.
 *
 * LERNZIELE:
 * - Selbstständig Java-Dateien erstellen
 * - System.out.println() anwenden
 * - System.out.print() anwenden
 * - Leerzeilen erzeugen
 * - Texte übersichtlich formatieren
 * - Eigene Rahmen und Menüs gestalten
 * - Erste Bestandteile einer Verwaltungssoftware erstellen
 *
 * WICHTIG:
 * Verwende noch keine Variablen, Scanner, Schleifen
 * oder Bedingungen. Diese kommen in späteren Kapiteln.
 *
 * Arbeite ausschließlich mit einfachen Textausgaben.
 * Sämtliche Zahlen und Werte werden vorerst nur
 * als Text ausgegeben und nicht berechnet.
 *
 * Alle Namen, Tierdaten und Verwaltungsinformationen
 * in diesen Übungen sind frei erfundene Beispieldaten.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 1: MitarbeiterAusweis.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Das Tierheim benötigt digitale Mitarbeiterausweise
 * für alle Angestellten und ehrenamtlichen Helfer.
 *
 * Erstelle einen persönlichen Mitarbeiterausweis
 * für einen selbst erfundenen Mitarbeiter.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Mitarbeiternummer
 * - Vorname und Nachname
 * - Alter
 * - Beruf
 * - Abteilung
 * - Beschäftigungsart
 * - Arbeitszeiten
 * - Besondere Fähigkeiten
 * - Zugangsberechtigungen
 * - Aktueller Mitarbeiterstatus
 *
 * Beispielausgabe:
 *
 * ========================================
 *         TIERHEIM PFOTENPARADIES
 *            MITARBEITERAUSWEIS
 * ========================================
 *
 * Mitarbeiternummer: MA-001
 * Name: Lisa Schneider
 * Alter: 29 Jahre
 * Beruf: Tierpflegerin
 * Abteilung: Hundehaus
 * Beschäftigung: Vollzeit
 * Arbeitszeit: 07:00 - 15:30 Uhr
 *
 * [FAEHIGKEITEN]
 * - Tierpflege
 * - Hundetraining
 * - Tierbeobachtung
 *
 * [ZUGANGSBERECHTIGUNGEN]
 * Hundehaus: Erlaubt
 * Katzenhaus: Erlaubt
 * Futterlager: Erlaubt
 * Krankenstation: Nur mit Genehmigung
 * Verwaltung: Nicht erlaubt
 *
 * ========================================
 * Mitarbeiterstatus: Aktiv
 * ========================================
 *
 * Zusatzaufgabe:
 * Erstelle unterhalb des ersten Ausweises einen
 * zweiten Ausweis für einen anderen Mitarbeiter.
 *
 * Mögliche Berufe:
 *
 * - Tierarzt
 * - Tierpfleger
 * - Reinigungskraft
 * - Verwaltungsmitarbeiter
 * - Hundetrainer
 * - Ehrenamtlicher Helfer
 * - Tierheimleiter
 *
 * Trenne beide Ausweise durch zwei Leerzeilen.
 * Verwende unterschiedliche Zugangsberechtigungen
 * und gestalte den zweiten Ausweis mit einem
 * anderen Rahmen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 2: MeineTierakte.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Jedes neu aufgenommene Tier benötigt eine eigene Akte.
 *
 * In dieser Akte sollen alle wichtigen Informationen
 * über das Tier übersichtlich dargestellt werden.
 *
 * Erstelle eine Tierakte für ein Tier deiner Wahl.
 *
 * Folgende Informationen sollen enthalten sein:
 *
 * - Tiernummer
 * - Name
 * - Tierart
 * - Rasse
 * - Alter
 * - Geschlecht
 * - Gewicht
 * - Fellfarbe
 * - Aufnahmedatum
 * - Unterbringung
 * - Gesundheitszustand
 * - Charaktereigenschaften
 * - Verträglichkeit mit anderen Tieren
 * - Vermittlungsstatus
 *
 * Beispielausgabe:
 *
 * +--------------------------------------+
 *              DIGITALE TIERAKTE
 * +--------------------------------------+
 *
 * Tiernummer: T-001
 * Name: Luna
 * Tierart: Hund
 * Rasse: Labrador-Mischling
 * Alter: 4 Jahre
 * Geschlecht: Weiblich
 * Gewicht: 25,5 kg
 * Fellfarbe: Braun
 * Aufnahmedatum: 15.11.2026
 * Unterbringung: Hundehaus, Zimmer 3
 *
 * [GESUNDHEIT]
 * Gesundheitszustand: Gesund
 * Geimpft: Ja
 * Gechippt: Ja
 * Kastriert: Ja
 * Medikamente: Keine
 *
 * [CHARAKTER]
 * - Freundlich
 * - Verspielt
 * - Menschenbezogen
 * - Lernbereit
 *
 * [VERTRAEGLICHKEIT]
 * Mit Hunden: Ja
 * Mit Katzen: Unbekannt
 * Mit Kindern: Ja
 *
 * +--------------------------------------+
 * Vermittlungsstatus: Vermittlungsbereit
 * Verantwortliche Pflegerin: Lisa Schneider
 * +--------------------------------------+
 *
 * Zusatzaufgabe:
 * Erstelle eine zweite Tierakte für eine andere Tierart.
 *
 * Mögliche Tiere:
 *
 * - Katze
 * - Kaninchen
 * - Meerschweinchen
 * - Wellensittich
 * - Hamster
 * - Schildkröte
 *
 * Passe die Eigenschaften an die jeweilige Tierart an.
 * Erfinde eigene Namen, Altersangaben und Eigenschaften.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 3: Futterlager.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Das Tierheim benötigt täglich große Mengen Tierfutter.
 *
 * Damit den Mitarbeitern nicht plötzlich das Futter
 * ausgeht, soll eine digitale Lagerübersicht entstehen.
 *
 * Erstelle ein Programm, das die aktuellen
 * Futterbestände und weiteren Vorräte ausgibt.
 *
 * Unterteile die Vorräte in folgende Kategorien:
 *
 * - Hundefutter
 * - Katzenfutter
 * - Kleintierfutter
 * - Vogelfutter
 * - Leckerlis
 * - Pflegeprodukte
 *
 * Jede Kategorie soll mindestens zwei Einträge enthalten.
 * Zwischen den Kategorien soll eine Leerzeile stehen.
 *
 * Beispielausgabe:
 *
 * ================================================
 *             TIERHEIM FUTTERLAGER
 * ================================================
 *
 * Lagerverantwortlicher: Thomas Weber
 * Letzte Kontrolle: 30.11.2026
 *
 * [HUNDEFUTTER]
 * - Trockenfutter: 120 kg
 * - Nassfutter: 85 Dosen
 * - Welpenfutter: 15 kg
 *
 * [KATZENFUTTER]
 * - Trockenfutter: 45 kg
 * - Nassfutter: 110 Dosen
 * - Kittenfutter: 10 kg
 *
 * [KLEINTIERFUTTER]
 * - Kaninchenfutter: 25 kg
 * - Meerschweinchenfutter: 15 kg
 * - Heu: 40 kg
 *
 * [VOGELFUTTER]
 * - Körnermischung: 12 kg
 * - Kolbenhirse: 20 Stück
 *
 * [LECKERLIS]
 * - Hundekekse: 5 kg
 * - Katzensnacks: 25 Packungen
 *
 * [PFLEGEPRODUKTE]
 * - Tiershampoo: 8 Flaschen
 * - Katzenstreu: 60 kg
 * - Einstreu: 35 kg
 *
 * ------------------------------------------------
 *
 * [NACHBESTELLUNGEN]
 *
 * Welpenfutter: Nachbestellung erforderlich
 * Katzenstreu: Ausreichend vorhanden
 * Heu: Ausreichend vorhanden
 *
 * ================================================
 * Lagerstatus: Teilweise Nachbestellung notwendig
 * ================================================
 *
 * Zusatzaufgabe:
 * Ergänze eine Übersicht über die letzte Futterspende.
 *
 * Beispiel:
 *
 * [LETZTE FUTTERSPENDE]
 *
 * Spender: Familie Müller
 * Hundefutter: 20 kg
 * Katzenfutter: 15 Dosen
 * Leckerlis: 3 Packungen
 * Datum: 28.11.2026
 *
 * Vielen Dank für Ihre Unterstützung!
 *
 * Verwende außerdem mindestens zweimal
 * System.out.print(), um mehrere Textausgaben
 * in derselben Zeile darzustellen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 4: TierVermittlung.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Viele Tiere im Tierheim warten auf ein neues Zuhause.
 *
 * Damit Interessenten sich über die Tiere informieren
 * können, soll ein digitales Vermittlungsportal entstehen.
 *
 * Erstelle ein Programm, das mindestens drei Tiere
 * zur Vermittlung vorstellt.
 *
 * Jedes Tier soll folgende Informationen besitzen:
 *
 * - Vermittlungsnummer
 * - Name
 * - Tierart
 * - Rasse
 * - Alter
 * - Charakter
 * - Besonderheiten
 * - Anforderungen an das neue Zuhause
 * - Schutzgebühr
 * - Vermittlungsstatus
 *
 * Beispielausgabe:
 *
 * ================================================
 *          TIERHEIM VERMITTLUNGSPORTAL
 * ================================================
 *
 * Diese Tiere suchen ein liebevolles Zuhause!
 *
 * [TIER 001]
 *
 * Name: Luna
 * Tierart: Hund
 * Rasse: Labrador-Mischling
 * Alter: 4 Jahre
 * Charakter: Freundlich und verspielt
 * Besonderheit: Liebt lange Spaziergänge
 * Neues Zuhause: Familie mit ausreichend Zeit
 * Schutzgebühr: 350 Euro
 * Status: Vermittlungsbereit
 *
 * ------------------------------------------------
 *
 * [TIER 002]
 *
 * Name: Felix
 * Tierart: Katze
 * Rasse: Europäisch Kurzhaar
 * Alter: 6 Jahre
 * Charakter: Ruhig und verschmust
 * Besonderheit: Mag einen ruhigen Rückzugsort
 * Neues Zuhause: Ruhiger Haushalt
 * Schutzgebühr: 150 Euro
 * Status: Vermittlungsbereit
 *
 * ------------------------------------------------
 *
 * [TIER 003]
 *
 * Name: Hoppel
 * Tierart: Kaninchen
 * Rasse: Zwergkaninchen
 * Alter: 2 Jahre
 * Charakter: Neugierig und aktiv
 * Besonderheit: Benötigt einen Artgenossen
 * Neues Zuhause: Großzügiges, geeignetes Gehege
 * Schutzgebühr: 50 Euro
 * Status: Vermittlungsbereit
 *
 * ================================================
 * Interesse an einem unserer Tiere?
 * Vereinbaren Sie einen Kennenlerntermin!
 * ================================================
 *
 * Zusatzaufgabe:
 * Ergänze einen Bereich für bereits vermittelte Tiere.
 *
 * Beispiel:
 *
 * [ERFOLGREICHE VERMITTLUNGEN]
 *
 * Rocky - Hund - Vermittelt
 * Mimi  - Katze - Vermittelt
 * Nala  - Katze - Vermittelt
 *
 * Vermittelte Tiere in diesem Monat: 3
 *
 * Erfinde mindestens zwei weitere Tiere,
 * die noch auf ein neues Zuhause warten.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 5: TierheimStartbildschirm.java (7 Minuten)
 * ----------------------------------------------------------
 *
 * Du entwickelst deine eigene Verwaltungssoftware
 * für ein modernes Tierheim.
 *
 * Erstelle dafür einen kreativen Startbildschirm,
 * der wie das Hauptmenü einer richtigen Software aussieht.
 *
 * Dein Startbildschirm muss enthalten:
 *
 * - Einen großen Programmtitel
 * - Einen selbst gestalteten Rahmen
 * - Den Namen des Tierheims
 * - Einen passenden Untertitel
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
 * #              TIERHEIM MANAGER                #
 * #               PFOTENPARADIES                 #
 * #                                              #
 * ################################################
 *
 *                /\_/\
 *               ( o.o )
 *                > ^ <
 *
 * Willkommen im Tierheim Pfotenparadies!
 *
 * Jedes Tier verdient ein liebevolles Zuhause.
 *
 * Mit dieser Software verwalten wir unsere Tiere,
 * Mitarbeiter, Futtervorräte und Vermittlungen.
 *
 * ----------------- HAUPTMENUE -------------------
 *
 * [01] Tier aufnehmen
 * [02] Tierakten anzeigen
 * [03] Mitarbeiter verwalten
 * [04] Futterlager öffnen
 * [05] Tiervermittlung öffnen
 * [06] Tierarzttermine anzeigen
 * [07] Pflegeplan anzeigen
 * [08] Spendenverwaltung öffnen
 * [09] Tierheimstatistik anzeigen
 * [10] Einstellungen
 * [00] Programm beenden
 *
 * ------------------------------------------------
 *
 * Bitte wähle einen Menüpunkt aus.
 *
 * [AKTUELLER TIERHEIMSTATUS]
 *
 * Hunde: 15
 * Katzen: 22
 * Kleintiere: 12
 * Vögel: 6
 *
 * Tiere insgesamt: 55
 * Freie Plätze: 15
 * Mitarbeiter im Dienst: 8
 *
 * ------------------------------------------------
 *
 * Angemeldet als: Administrator
 * Systemstatus: Betriebsbereit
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
 * - Hund
 * - Katze
 * - Kaninchen
 * - Pfotenabdruck
 * - Futternapf
 * - Hundehütte
 * - Tierheimgebäude
 *
 * Beispiel für ein Kaninchen:
 *
 *              (\_/)
 *              (o.o)
 *              (> <)
 *
 * Tipp:
 * Wenn du einen Backslash in einem Java-Text ausgeben
 * möchtest, musst du ihn doppelt schreiben: \\
 *
 * Ein einfaches Beispiel:
 *
 * System.out.println("   /\\_/\\");
 * System.out.println("  ( o.o )");
 * System.out.println("   > ^ <");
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
 * BONUS 1: TierarztAkte.java
 * ----------------------------------------------------------
 *
 * Der Tierarzt benötigt eine digitale Patientenakte
 * für die medizinische Betreuung der Tierheimtiere.
 *
 * Erstelle mindestens zwei medizinische Tierakten.
 *
 * Jede Akte soll folgende Informationen besitzen:
 *
 * - Patientennummer
 * - Name des Tieres
 * - Tierart
 * - Alter
 * - Gewicht
 * - Untersuchungsdatum
 * - Untersuchungsgrund
 * - Gesundheitszustand
 * - Impfstatus
 * - Behandlungsstatus
 * - Nächster Kontrolltermin
 * - Verantwortlicher Tierarzt
 *
 * Beispielausgabe:
 *
 * ========================================
 *           TIERAERZTLICHE PATIENTENAKTE
 * ========================================
 *
 * Patientennummer: P-001
 * Name: Luna
 * Tierart: Hund
 * Alter: 4 Jahre
 * Gewicht: 25,5 kg
 *
 * [UNTERSUCHUNG]
 *
 * Datum: 30.11.2026
 * Grund: Routineuntersuchung
 * Allgemeinzustand: Gut
 * Impfstatus: Vollständig
 * Auffälligkeiten: Keine
 *
 * [BEHANDLUNG]
 *
 * Behandlung: Keine erforderlich
 * Medikamente: Keine
 * Nächste Kontrolle: 30.05.2027
 *
 * ========================================
 * Tierarzt: Dr. Weber
 * Status: Untersuchung abgeschlossen
 * ========================================
 *
 * Verwende ausschließlich erfundene Beispieldaten.
 * Medizinische Entscheidungen müssen nicht
 * programmiert werden.
 *
 *
 * ----------------------------------------------------------
 * BONUS 2: TierheimPflegeplan.java
 * ----------------------------------------------------------
 *
 * Damit alle Tiere zuverlässig versorgt werden,
 * benötigen die Mitarbeiter einen täglichen Pflegeplan.
 *
 * Erstelle einen vollständigen Tagesplan mit
 * mindestens acht verschiedenen Aufgaben.
 *
 * Jede Aufgabe soll folgende Angaben besitzen:
 *
 * - Uhrzeit
 * - Tätigkeit
 * - Abteilung
 * - Verantwortlicher Mitarbeiter
 * - Aufgabenstatus
 *
 * Beispielausgabe:
 *
 * ================================================
 *              TAEGLICHER PFLEGEPLAN
 * ================================================
 *
 * Datum: Montag, 30.11.2026
 *
 * [07:00 UHR]
 * Aufgabe: Hunde füttern
 * Abteilung: Hundehaus
 * Mitarbeiter: Lisa
 * Status: Erledigt
 *
 * [07:30 UHR]
 * Aufgabe: Katzen füttern
 * Abteilung: Katzenhaus
 * Mitarbeiter: Thomas
 * Status: Erledigt
 *
 * [08:00 UHR]
 * Aufgabe: Tierunterkünfte reinigen
 * Abteilung: Kleintierhaus
 * Mitarbeiter: Julia
 * Status: Offen
 *
 * [09:00 UHR]
 * Aufgabe: Spaziergänge
 * Abteilung: Hundehaus
 * Mitarbeiter: Michael
 * Status: Offen
 *
 * ------------------------------------------------
 *
 * Weitere mögliche Aufgaben:
 *
 * - Trinkwasser kontrollieren
 * - Futter vorbereiten
 * - Katzenzimmer reinigen
 * - Beschäftigung für die Tiere vorbereiten
 * - Futtervorräte überprüfen
 * - Tierbeobachtungen dokumentieren
 * - Vermittlungsgespräche führen
 * - Abendfütterung vorbereiten
 *
 * ================================================
 * Tagesstatus: Aufgaben in Bearbeitung
 * ================================================
 *
 * Ergänze eigene Aufgaben und passende Uhrzeiten.
 *
 *
 * ----------------------------------------------------------
 * BONUS 3: TierheimSpenden.java
 * ----------------------------------------------------------
 *
 * Das Tierheim finanziert einen Teil seiner Arbeit
 * durch Geld- und Sachspenden.
 *
 * Erstelle eine digitale Spendenübersicht mit
 * mindestens fünf verschiedenen Spenden.
 *
 * Jede Spende soll folgende Angaben besitzen:
 *
 * - Spendennummer
 * - Name des Spenders
 * - Spendenart
 * - Betrag oder Gegenstand
 * - Datum
 * - Verwendungszweck
 * - Status
 *
 * Beispielausgabe:
 *
 * ========================================
 *             SPENDENVERWALTUNG
 * ========================================
 *
 * [SPENDE 001]
 *
 * Spender: Familie Müller
 * Spendenart: Geldspende
 * Betrag: 100 Euro
 * Datum: 25.11.2026
 * Verwendungszweck: Tierarztkosten
 * Status: Erhalten
 *
 * ----------------------------------------
 *
 * [SPENDE 002]
 *
 * Spender: Anonym
 * Spendenart: Sachspende
 * Gegenstand: 20 kg Hundefutter
 * Datum: 26.11.2026
 * Verwendungszweck: Hundeversorgung
 * Status: Erhalten
 *
 * ----------------------------------------
 *
 * [SPENDENUEBERSICHT]
 *
 * Geldspenden: 1250 Euro
 * Futterspenden: 85 kg
 * Decken: 12 Stück
 * Spielzeug: 24 Stück
 *
 * ========================================
 * Vielen Dank für Ihre Unterstützung!
 * ========================================
 *
 * Weitere mögliche Sachspenden:
 *
 * - Handtücher
 * - Tierdecken
 * - Transportboxen
 * - Kratzbäume
 * - Futternäpfe
 * - Tierfutter
 * - Spielzeug
 *
 * Alle Beträge werden zunächst nur als Text ausgegeben.
 * Es müssen noch keine Summen berechnet werden.
 *
 *
 * ----------------------------------------------------------
 * BONUS 4: TierheimStatistik.java
 * ----------------------------------------------------------
 *
 * Die Tierheimleitung möchte eine Übersicht über
 * die aktuelle Auslastung und die Vermittlungen erhalten.
 *
 * Erstelle eine Statistik mit verschiedenen
 * Zahlen und Fortschrittsbalken aus Textzeichen.
 *
 * Beispielausgabe:
 *
 * ================================================
 *               TIERHEIM STATISTIK
 * ================================================
 *
 * Berichtsmonat: November 2026
 *
 * [AKTUELLER TIERBESTAND]
 *
 * Hunde:       15
 * Katzen:      22
 * Kleintiere:  12
 * Vögel:        6
 *
 * Tiere insgesamt: 55
 * Maximale Kapazität: 70
 *
 * ------------------------------------------------
 *
 * [AUSLASTUNG DER ABTEILUNGEN]
 *
 * Hundehaus:     [######----]  60%
 * Katzenhaus:    [########--]  80%
 * Kleintierhaus: [######----]  60%
 * Vogelhaus:     [######----]  60%
 *
 * ------------------------------------------------
 *
 * [VERMITTLUNGSSTATISTIK]
 *
 * Neu aufgenommene Tiere: 18
 * Vermittelte Tiere: 14
 * Zurückgekehrte Tiere: 2
 * Vermittlungsbereite Tiere: 35
 *
 * [MITARBEITER]
 *
 * Festangestellte: 12
 * Ehrenamtliche Helfer: 25
 * Auszubildende: 3
 *
 * [FINANZEN]
 *
 * Geldspenden:    4500 Euro
 * Futterkosten:   1800 Euro
 * Tierarztkosten: 2200 Euro
 * Betriebskosten: 1500 Euro
 *
 * ================================================
 * Berichtsstatus: Abgeschlossen
 * ================================================
 *
 * Die Fortschrittsbalken werden vollständig
 * von Hand mit Textzeichen erstellt.
 *
 * Es sind noch keine Berechnungen notwendig.
 *
 *
 * ----------------------------------------------------------
 * BONUS 5: TierheimLageplan.java
 * ----------------------------------------------------------
 *
 * Besucher und neue Mitarbeiter sollen sich
 * im Tierheim besser zurechtfinden.
 *
 * Erstelle einen Lageplan des Tierheims
 * ausschließlich mit Textzeichen.
 *
 * Der Lageplan soll mindestens acht Bereiche enthalten.
 *
 * Mögliche Bereiche:
 *
 * - Empfang
 * - Verwaltung
 * - Hundehaus
 * - Katzenhaus
 * - Kleintierhaus
 * - Vogelhaus
 * - Krankenstation
 * - Quarantänestation
 * - Futterlager
 * - Hundeauslauf
 * - Besucherbereich
 * - Mitarbeiterraum
 *
 * Beispielausgabe:
 *
 * ==================================================
 *             LAGEPLAN PFOTENPARADIES
 * ==================================================
 *
 * +------------------------------------------------+
 * |                                                |
 * | [HUNDEHAUS]             [HUNDEAUSLAUF]          |
 * |                                                |
 * | [KATZENHAUS]            [KLEINTIERHAUS]         |
 * |                                                |
 * | [VOGELHAUS]             [FUTTERLAGER]           |
 * |                                                |
 * | [KRANKENSTATION]        [QUARANTAENE]           |
 * |                                                |
 * | [VERWALTUNG]            [BESUCHERBEREICH]       |
 * |                                                |
 * |                  [EMPFANG]                     |
 * |                      |                         |
 * +------------------ EINGANG ---------------------+
 *
 * LEGENDE:
 *
 * [NAME] = Gebäude oder Abteilung
 *   P    = Parkplatz
 *   X    = Zutritt nur für Mitarbeiter
 *   I    = Information
 *
 * Aktueller Standort: Empfang
 *
 * ==================================================
 *
 * Zusatzaufgabe:
 * Ergänze deinen Lageplan um Wege, Grünflächen,
 * Parkplätze und einen Mitarbeiterbereich.
 *
 * Du darfst dein eigenes Tierheim gestalten.
 *
 *
 * ----------------------------------------------------------
 * BONUS 6: TierheimTerminplaner.java
 * ----------------------------------------------------------
 *
 * Das Tierheim muss verschiedene Termine organisieren.
 *
 * Dazu gehören Vermittlungsgespräche, Tierarztbesuche,
 * Futterlieferungen und Besuchstermine.
 *
 * Erstelle eine Terminübersicht mit mindestens
 * sechs verschiedenen Terminen.
 *
 * Jeder Termin soll folgende Angaben enthalten:
 *
 * - Terminnummer
 * - Datum
 * - Uhrzeit
 * - Terminart
 * - Beteiligtes Tier
 * - Ansprechpartner
 * - Ort
 * - Status
 *
 * Beispielausgabe:
 *
 * ========================================
 *              TERMINVERWALTUNG
 * ========================================
 *
 * [TERMIN 001]
 *
 * Datum: 01.12.2026
 * Uhrzeit: 10:00 Uhr
 * Terminart: Kennenlerngespräch
 * Tier: Luna
 * Interessent: Familie Schmidt
 * Ansprechpartner: Lisa Schneider
 * Ort: Besucherbereich
 * Status: Bestätigt
 *
 * ----------------------------------------
 *
 * [TERMIN 002]
 *
 * Datum: 01.12.2026
 * Uhrzeit: 11:30 Uhr
 * Terminart: Routineuntersuchung
 * Tier: Felix
 * Ansprechpartner: Dr. Weber
 * Ort: Krankenstation
 * Status: Geplant
 *
 * ----------------------------------------
 *
 * Weitere mögliche Termine:
 *
 * - Futterlieferung
 * - Aufnahme eines neuen Tieres
 * - Vermittlungsgespräch
 * - Mitarbeiterschulung
 * - Besuch einer Schulklasse
 * - Abholung einer Sachspende
 * - Tag der offenen Tür
 *
 * Ergänze am Ende eine kleine Terminübersicht.
 *
 * Termine insgesamt: 6
 * Bestätigte Termine: 4
 * Offene Termine: 2
 *
 * Das Erstellen, Ändern und Löschen von Terminen
 * muss noch nicht funktionieren.
 *
 *
 * ==========================================================
 *                   ENDE DER UEBUNGEN
 * ==========================================================
 *
 * Herzlichen Glückwunsch!
 *
 * Du hast die ersten Bestandteile deiner eigenen
 * Tierheim-Verwaltungssoftware entwickelt.
 *
 * Im nächsten Kapitel lernst du Variablen kennen.
 *
 * Damit kannst du später folgende Werte speichern:
 *
 * - Tiernamen
 * - Tiernummern
 * - Alter der Tiere
 * - Gewicht der Tiere
 * - Tierarten
 * - Gesundheitszustände
 * - Vermittlungsstatus
 * - Mitarbeiternamen
 * - Mitarbeiterrechte
 * - Futterbestände
 * - Spendengelder
 * - Schutzgebühren
 * - Anzahl der Tiere
 * - Freie Tierheimplätze
 * - Anzahl der Vermittlungen
 *
 * Mit jedem weiteren Java-Kapitel kannst du deine
 * Tierheim-Verwaltungssoftware um neue Funktionen
 * erweitern.
 *
 * ==========================================================
 */
}
