package tag04.uebungen.schleifen;

public class HarryPotter {
    /*
 * =============================================================
 * HARRY POTTER UND DER GEFANGENE DER ENDLOSSCHLEIFE
 * =============================================================
 *
 * Willkommen in Hogwarts – der Schule für Hexerei,
 * Zauberei und Softwareentwicklung.
 *
 * Dumbledore hat beschlossen, Hogwarts zu digitalisieren.
 *
 * Leider wurde die Entwicklung der Software an Ron
 * und Neville ausgelagert.
 *
 * Das Ergebnis:
 *
 * - Harry steckt in einer Endlosschleife.
 * - Ron hat Java mit JavaScript verwechselt.
 * - Hermine hat bereits die gesamte Dokumentation gelesen.
 * - Neville hat versehentlich den Server formatiert.
 * - Snape zieht bei jedem Compilerfehler Hauspunkte ab.
 * - Dobby wurde zum Systemadministrator ernannt.
 * - Voldemort besitzt Administratorrechte.
 *
 * Eure Aufgabe ist es, HogwartsOS zu entwickeln
 * und die magische Welt vor dem digitalen Untergang
 * zu bewahren.
 *
 * Eure magische Ausrüstung:
 *
 * Java, Scanner, Arrays und Schleifen.
 *
 * =============================================================
 * BEVOR IHR ANFANGT
 * =============================================================
 *
 * Versucht zunächst, die Aufgabe ohne Java-Code zu lösen.
 *
 * Überlegt euch:
 *
 * - Was soll mein Programm machen?
 * - Welche Informationen benötige ich?
 * - Welche Variablen und Datentypen benötige ich?
 * - Welche Entscheidungen muss mein Programm treffen?
 * - Welche Vorgänge müssen wiederholt werden?
 * - Wann soll eine Schleife beendet werden?
 *
 * Schreibt euren Lösungsweg zunächst als Kommentare.
 * Übersetzt anschließend die Kommentare in Java-Code.
 *
 * Auch Hermine hat nicht mit der Entwicklung eines
 * vollständigen Betriebssystems angefangen.
 *
 * =============================================================
 * LEVEL 1 - ACCIO SCHLEIFE
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Harry soll im Zauberkunstunterricht zehnmal
 * den Zauberspruch Lumos üben.
 *
 * Gebt mithilfe einer for-Schleife folgende Meldungen aus:
 *
 * Zauberversuch 1: Lumos!
 * Zauberversuch 2: Lumos!
 * Zauberversuch 3: Lumos!
 * ...
 * Zauberversuch 10: Lumos!
 *
 * Nach der Schleife:
 *
 * "Zaubertraining abgeschlossen!"
 * "Harry hat erfolgreich zehn Glühbirnen ersetzt."
 *
 * BONUS:
 *
 * Lasst den Benutzer entscheiden, wie oft Harry
 * den Zauberspruch üben soll.
 *
 * =============================================================
 * LEVEL 2 - DOBBYS SOCKEN
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Dobby besitzt acht Socken.
 *
 * Solange Dobby noch Socken besitzt, verschenkt er
 * pro Schleifendurchlauf eine davon.
 *
 * Gebt nach jedem Durchlauf den verbleibenden Bestand aus.
 *
 * Beispiel:
 *
 * Dobby verschenkt eine Socke.
 * Verbleibende Socken: 7
 *
 * Dobby verschenkt eine Socke.
 * Verbleibende Socken: 6
 *
 * ...
 *
 * Verbleibende Socken: 0
 *
 * CRITICAL ERROR: SockNotFoundException
 *
 * Dobby:
 * "Dobby benötigt ein größeres Inventar!"
 *
 * BONUS:
 *
 * Für jede verschenkte Socke erhält Dobby
 * fünf Freundschaftspunkte.
 *
 * Berechnet die insgesamt erhaltenen Punkte.
 *
 * =============================================================
 * LEVEL 3 - RONS KAPUTTER ZAUBERSTAB
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Ron besitzt einen defekten Zauberstab.
 *
 * Dieser wiederholt jeden Zauberspruch mehrfach.
 *
 * Fragt den Benutzer:
 *
 * - Welcher Zauberspruch soll ausgeführt werden?
 * - Wie oft soll er ausgeführt werden?
 *
 * Beispiel:
 *
 * Zauberspruch: Wingardium Leviosa
 * Wiederholungen: 3
 *
 * Zauberversuch 1: Wingardium Leviosa
 * Zauberversuch 2: Wingardium Leviosa
 * Zauberversuch 3: Wingardium Leviosa
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Der Zauberstab befindet sich im Overclocking-Modus."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * "ERROR: MagicNotFoundException"
 *
 * Hermine:
 * "Es heißt Leviosa, nicht Leviosaaaa."
 *
 * =============================================================
 * LEVEL 4 - DER HOGWARTS EXPRESS
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und While-Schleife
 * Zeit: ca. 5 Minuten
 *
 * Der Hogwarts Express fährt in wenigen Sekunden ab.
 *
 * Fragt den Benutzer, wie viele Sekunden bis zur
 * Abfahrt verbleiben.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Abfahrt in: 5 Sekunden
 * Abfahrt in: 4 Sekunden
 * Abfahrt in: 3 Sekunden
 * Abfahrt in: 2 Sekunden
 * Abfahrt in: 1 Sekunde
 *
 * HOGWARTS EXPRESS DEPARTED!
 *
 * ERROR: Ron befindet sich noch auf dem Bahnsteig.
 *
 * Negative Zahlen und 0 sind nicht erlaubt.
 *
 * BONUS:
 *
 * Verwendet Thread.sleep(1000) und try-catch,
 * um den Countdown ungefähr im Sekundentakt auszugeben.
 *
 * Wird die Wartezeit unterbrochen, soll der Countdown
 * abgebrochen werden.
 *
 * In diesem Fall darf die Abfahrt nicht als erfolgreich
 * ausgegeben werden.
 *
 * =============================================================
 * LEVEL 5 - DIE MAGISCHE LEISTUNGSPRÜFUNG
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Professor McGonagall möchte die magischen Fähigkeiten
 * eines Schülers erfassen.
 *
 * Die magische Stärke muss zwischen 1 und 100 liegen.
 *
 * Fragt den Benutzer nach seiner magischen Stärke.
 *
 * Solange die Eingabe ungültig ist, muss erneut
 * nach der Stärke gefragt werden.
 *
 * Beispiel:
 *
 * Magische Stärke: -5
 *
 * ERROR: Negative Magie erkannt.
 *
 * Magische Stärke: 9999
 *
 * ERROR: Du bist nicht Dumbledore.
 *
 * Magische Stärke: 75
 *
 * MAGIC LEVEL ACCEPTED!
 *
 * Gebt anschließend den entsprechenden Rang aus:
 *
 * 1 - 20:
 * "Muggel mit WLAN-Zugang"
 *
 * 21 - 40:
 * "Zauberlehrling"
 *
 * 41 - 60:
 * "Fortgeschrittener Zauberer"
 *
 * 61 - 80:
 * "Elite-Zauberer"
 *
 * 81 - 99:
 * "Meister der Magie"
 *
 * 100:
 * "Dumbledore mit Root-Rechten"
 *
 * =============================================================
 * LEVEL 6 - DER GRYFFINDOR LOGIN
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Strings und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * Die Fette Dame bewacht den Gemeinschaftsraum
 * von Gryffindor.
 *
 * Das aktuelle Trainingspasswort lautet:
 *
 * FortunaMajor
 *
 * Fragt den Benutzer so lange nach dem Passwort,
 * bis es korrekt eingegeben wurde.
 *
 * Groß- und Kleinschreibung müssen berücksichtigt werden.
 *
 * Bei falschem Passwort:
 *
 * ACCESS DENIED!
 *
 * "Die Fette Dame empfiehlt einen Passwortmanager."
 *
 * Bei korrektem Passwort:
 *
 * ACCESS GRANTED!
 *
 * "Willkommen im Gryffindor-Gemeinschaftsraum."
 *
 * BONUS:
 *
 * Der Benutzer besitzt maximal drei Anmeldeversuche.
 *
 * Gebt nach jedem falschen Versuch aus, wie viele
 * Versuche noch vorhanden sind.
 *
 * Sind alle Versuche verbraucht:
 *
 * ACCOUNT LOCKED!
 *
 * "Du musst heute im Flur schlafen."
 *
 * Bei erfolgreicher Anmeldung darf keine weitere
 * Passworteingabe erfolgen.
 *
 * =============================================================
 * LEVEL 7 - DER NIMBUS 2000
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Ron möchte sich einen Nimbus 2000 kaufen.
 *
 * Kaufpreis: 750 Galleonen
 * Startguthaben: 0 Galleonen
 *
 * Um das Geld zu verdienen, erledigt Ron verschiedene
 * Aufträge für die Bewohner von Hogwarts.
 *
 * Fragt den Benutzer wiederholt, wie viele Galleonen
 * durch einen Auftrag verdient wurden.
 *
 * Addiert jede gültige Einnahme zum Guthaben.
 *
 * Einnahmen müssen größer als 0 sein.
 *
 * Gebt nach jeder gültigen Eingabe aus:
 *
 * - Aktuelles Guthaben
 * - Noch benötigte Galleonen (mindestens 0)
 *
 * Sobald mindestens 750 Galleonen vorhanden sind,
 * wird der Nimbus 2000 gekauft.
 *
 * Zieht den Kaufpreis vom Guthaben ab.
 *
 * Beispiel:
 *
 * Verdiente Galleonen: 300
 * Guthaben: 300
 * Fehlende Galleonen: 450
 *
 * Verdiente Galleonen: 500
 *
 * ACHIEVEMENT UNLOCKED: NIMBUS 2000!
 * Verbleibendes Guthaben: 50 Galleonen
 *
 * Ron stellt anschließend fest, dass er Höhenangst hat.
 *
 * BONUS:
 *
 * Zählt, wie viele erfolgreiche Aufträge benötigt wurden.
 *
 * =============================================================
 * LEVEL 8 - DIE SCHÜLER VON HOGWARTS
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Schülern:
 *
 * Harry Potter
 * Hermine Granger
 * Ron Weasley
 * Neville Longbottom
 * Luna Lovegood
 * Draco Malfoy
 *
 * Gebt sämtliche Schüler mithilfe einer for-Schleife aus.
 *
 * Beispiel:
 *
 * Schüler 1: Harry Potter
 * Schüler 2: Hermine Granger
 * Schüler 3: Ron Weasley
 * ...
 * Schüler 6: Draco Malfoy
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jeden Schüler eine individuelle Meldung aus.
 *
 * Harry Potter:
 * "Hat den Endgegner bereits im Tutorial überlebt."
 *
 * Hermine Granger:
 * "Hat die Java-Dokumentation auswendig gelernt."
 *
 * Ron Weasley:
 * "Versucht seit drei Stunden, Eclipse zu starten."
 *
 * Neville Longbottom:
 * "Hat versehentlich das Betriebssystem gelöscht."
 *
 * Luna Lovegood:
 * "Sieht Bugs, die sonst niemand sehen kann."
 *
 * Draco Malfoy:
 * "Mein Vater wird von diesem Compilerfehler erfahren!"
 *
 * =============================================================
 * LEVEL 9 - DER SPRECHENDE HUT 2.0
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * Der Sprechende Hut wurde durch eine Java-Anwendung ersetzt.
 *
 * Fragt den Benutzer, wie viele neue Schüler
 * aufgenommen werden sollen.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt zwei String-Arrays mit dieser Größe:
 *
 * - Namen der Schüler
 * - Zugewiesene Häuser
 *
 * Fragt für jeden Schüler nach seinem Namen.
 *
 * Zeigt anschließend folgende Auswahl an:
 *
 * 1. Mut
 * 2. Intelligenz
 * 3. Loyalität
 * 4. Ehrgeiz
 *
 * Abhängig von der Auswahl wird ein Haus zugewiesen:
 *
 * 1 = Gryffindor
 * 2 = Ravenclaw
 * 3 = Hufflepuff
 * 4 = Slytherin
 *
 * Ungültige Auswahlen müssen erneut abgefragt werden.
 *
 * Speichert den Namen und das Haus jeweils
 * am gleichen Index der beiden Arrays.
 *
 * Gebt am Ende sämtliche Schüler aus.
 *
 * Beispiel:
 *
 * ========================================
 *          HOGWARTS SORTING REPORT
 * ========================================
 *
 * Harry Potter   | Gryffindor
 * Luna Lovegood  | Ravenclaw
 * Draco Malfoy   | Slytherin
 *
 * ========================================
 *
 * SORTING COMPLETE!
 *
 * Der Sprechende Hut wurde erfolgreich digitalisiert.
 *
 * BONUS:
 *
 * Zählt, wie viele Schüler jedem Haus zugewiesen wurden.
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: POTTER NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Harry ist schon wieder verschwunden.
 *
 * Snape vermutet, dass er sich außerhalb
 * des erlaubten Array-Bereichs befindet.
 *
 * Erstellt folgendes Array:
 *
 * Ron Weasley
 * Hermine Granger
 * Neville Longbottom
 * Harry Potter
 * Luna Lovegood
 * Draco Malfoy
 *
 * Fragt den Benutzer, welcher Schüler gesucht werden soll.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchter Schüler: harry potter
 *
 * Schüler gefunden!
 * Name: Harry Potter
 * Array-Index: 3
 * Schülernummer: 4
 *
 * Wenn der Schüler nicht gefunden wurde:
 *
 * ERROR 404: Wizard not found.
 *
 * "Bitte überprüfen Sie den Raum der Wünsche."
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob der Schüler gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Schüler überprüft wurden.
 *
 * =============================================================
 * LEVEL 11 - DER HAUSPOKAL
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Parallele Arrays und Berechnungen
 * Zeit: ca. 10-15 Minuten
 *
 * Dumbledore benötigt eine Statistik für den Hauspokal.
 *
 * Erstellt zwei Arrays.
 *
 * Häuser:
 *
 * Gryffindor
 * Ravenclaw
 * Hufflepuff
 * Slytherin
 *
 * Hauspunkte:
 *
 * 450, 420, 380, 470
 *
 * Beide Arrays gehören zusammen.
 *
 * Das Haus an Index 0 besitzt die Punktzahl
 * aus Index 0 des anderen Arrays.
 *
 * Gebt zunächst alle Häuser mit ihren Punkten aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamtanzahl aller Hauspunkte
 * - Durchschnittliche Punktzahl
 * - Höchste Punktzahl
 * - Niedrigste Punktzahl
 * - Name des erfolgreichsten Hauses
 * - Name des Hauses mit den wenigsten Punkten
 *
 * Bei einem Gleichstand genügt jeweils das erste Haus.
 *
 * Erwartetes Ergebnis:
 *
 * ========================================
 *             HOUSE CUP REPORT
 * ========================================
 *
 * Gesamtpunkte: 1720
 * Durchschnitt: 430.0
 *
 * Gewinner: Slytherin
 * Hauspunkte: 470
 *
 * Letzter Platz: Hufflepuff
 * Hauspunkte: 380
 *
 * ========================================
 *
 * Dumbledore:
 *
 * "Ich vergebe spontan 100 Punkte an Gryffindor."
 *
 * BONUS 1:
 *
 * Addiert 100 Punkte zu Gryffindor.
 *
 * Berechnet anschließend den Gewinner erneut.
 *
 * BONUS 2:
 *
 * Lasst den Benutzer die Hauspunkte selbst eingeben.
 *
 * Negative Hauspunkte sind in dieser Übung erlaubt,
 * weil Snape einen besonders schlechten Tag hat.
 *
 * =============================================================
 * LEVEL 12 - HOGWARTS IST VOLL
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Hogwarts besitzt aktuell sechs freie bzw. belegbare
 * Schülerplätze, die alle bereits belegt sind.
 *
 * Harry Potter
 * Hermine Granger
 * Ron Weasley
 * Neville Longbottom
 * Luna Lovegood
 * Draco Malfoy
 *
 * Plötzlich erscheint ein neuer Schüler:
 *
 * Günther McSchnurr
 *
 * Eine Katze mit Zauberstab, Thunfischvorräten
 * und fragwürdigen Ambitionen.
 *
 * Da Arrays eine feste Größe besitzen, kann Günther
 * nicht einfach angehängt werden.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert sämtliche bisherigen Schüler mithilfe
 * einer for-Schleife in das neue Array.
 *
 * Fügt Günther hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt alle Schüler und die neue Kapazität aus.
 *
 * Erwartetes Ergebnis:
 *
 * Alte Kapazität: 6
 * Neue Kapazität: 7
 *
 * Schüler 1: Harry Potter
 * Schüler 2: Hermine Granger
 * ...
 * Schüler 7: Günther McSchnurr
 *
 * MEMORY ALLOCATION SUCCESSFUL!
 *
 * Der Sprechende Hut:
 *
 * "Slytherin. Definitiv Slytherin."
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche Schüler
 * aufgenommen werden sollen.
 *
 * Erstellt ein entsprechend größeres Array und fragt
 * nach den Namen der neuen Schüler.
 *
 * =============================================================
 * LEVEL 13 - HARRY POTTER: THE FINAL DUEL
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Schleifen, Scanner, Bedingungen und Operatoren
 * Zeit: ca. 20-30 Minuten
 *
 * Entwickelt ein kleines rundenbasiertes Zauberduell.
 *
 * Ihr befindet euch in der Kammer des Schreckens
 * und müsst gegen einen virtuellen Basilisken antreten.
 *
 * -------------------------------------------------------------
 * CHARAKTERERSTELLUNG
 * -------------------------------------------------------------
 *
 * Fragt den Benutzer nach seinem Namen und seinem Haus.
 *
 * 1. Gryffindor
 * 2. Ravenclaw
 * 3. Hufflepuff
 * 4. Slytherin
 *
 * GRYFFINDOR:
 *
 * Lebenspunkte: 120
 * Magiepunkte: 100
 * Angriffsstärke: 30
 * Heiltränke: 2
 *
 * RAVENCLAW:
 *
 * Lebenspunkte: 80
 * Magiepunkte: 150
 * Angriffsstärke: 40
 * Heiltränke: 3
 *
 * HUFFLEPUFF:
 *
 * Lebenspunkte: 150
 * Magiepunkte: 80
 * Angriffsstärke: 20
 * Heiltränke: 5
 *
 * SLYTHERIN:
 *
 * Lebenspunkte: 100
 * Magiepunkte: 120
 * Angriffsstärke: 35
 * Heiltränke: 3
 *
 * Speichert die maximalen Lebenspunkte und Magiepunkte
 * zusätzlich in eigenen Variablen.
 *
 * Ungültige Hausauswahlen müssen erneut abgefragt werden.
 *
 * -------------------------------------------------------------
 * GEGNER
 * -------------------------------------------------------------
 *
 * Name: Basilisk
 * Lebenspunkte: 200
 * Angriffsstärke: 20
 *
 * -------------------------------------------------------------
 * KAMPFMENÜ
 * -------------------------------------------------------------
 *
 * Solange beide Charaktere noch Lebenspunkte besitzen
 * und der Spieler nicht geflohen ist, soll folgendes
 * Menü angezeigt werden:
 *
 * ========================================
 *          CHAMBER OF SECRETS
 * ========================================
 *
 * 1. Expelliarmus
 * 2. Protego
 * 3. Heiltrank verwenden
 * 4. Magiepunkte regenerieren
 * 5. Fawkes um Hilfe bitten
 * 6. Kampfstatus anzeigen
 * 0. Fliehen
 *
 * ========================================
 *
 * -------------------------------------------------------------
 * OPTION 1 - EXPELLIARMUS
 * -------------------------------------------------------------
 *
 * Der Zauberspruch kostet 15 Magiepunkte.
 *
 * Wenn genügend Magiepunkte vorhanden sind:
 *
 * - Magiepunkte um 15 reduzieren
 * - Lebenspunkte des Basilisken entsprechend
 *   der Angriffsstärke reduzieren
 *
 * Wenn der Basilisk anschließend noch lebt,
 * greift er den Spieler an.
 *
 * Der Spieler verliert 20 Lebenspunkte.
 *
 * Bei zu wenig Magiepunkten:
 *
 * ERROR: InsufficientMagicException
 *
 * In diesem Fall erfolgt kein gegnerischer Angriff.
 *
 * -------------------------------------------------------------
 * OPTION 2 - PROTEGO
 * -------------------------------------------------------------
 *
 * Der Spieler verwendet einen Schutzzauber.
 *
 * Der Zauber kostet fünf Magiepunkte.
 *
 * Bei ausreichender Magie:
 *
 * - Magiepunkte um fünf reduzieren
 * - Spieler verliert nur fünf Lebenspunkte
 *
 * Bei zu wenig Magiepunkten erfolgt keine Aktion.
 *
 * "Firewall erfolgreich aktiviert."
 *
 * -------------------------------------------------------------
 * OPTION 3 - HEILTRANK
 * -------------------------------------------------------------
 *
 * Wenn mindestens ein Heiltrank vorhanden ist
 * und der Spieler nicht vollständig gesund ist:
 *
 * - Lebenspunkte um 40 erhöhen
 * - Heiltrankbestand um eins reduzieren
 *
 * Die Lebenspunkte dürfen den jeweiligen
 * Maximalwert des Hauses nicht überschreiten.
 *
 * Der Basilisk greift anschließend an.
 *
 * Bei voller Gesundheit oder fehlenden Heiltränken
 * erfolgt keine Aktion und kein gegnerischer Angriff.
 *
 * -------------------------------------------------------------
 * OPTION 4 - MAGIE REGENERIEREN
 * -------------------------------------------------------------
 *
 * Der Spieler konzentriert sich und regeneriert
 * 30 Magiepunkte.
 *
 * Die maximalen Magiepunkte dürfen nicht
 * überschritten werden.
 *
 * Der Basilisk greift anschließend an.
 *
 * "Magic battery successfully recharged."
 *
 * -------------------------------------------------------------
 * OPTION 5 - FAWKES
 * -------------------------------------------------------------
 *
 * Fawkes, Dumbledores Phönix, kann pro Kampf
 * genau einmal helfen.
 *
 * Beim ersten Aufruf:
 *
 * - Basilisk verliert 60 Lebenspunkte
 * - Spieler erhält 30 Lebenspunkte zurück
 *
 * Die maximalen Lebenspunkte dürfen nicht
 * überschritten werden.
 *
 * In dieser Runde greift der Basilisk nicht zurück.
 *
 * Speichert mithilfe einer boolean-Variable,
 * dass Fawkes bereits geholfen hat.
 *
 * Bei weiteren Aufrufen:
 *
 * ERROR: PhoenixUnavailableException
 *
 * "Fawkes befindet sich aktuell im Wartungsmodus."
 *
 * -------------------------------------------------------------
 * OPTION 6 - KAMPFSTATUS
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Kampfwerte aus.
 *
 * Beispiel:
 *
 * ========================================
 *             WIZARD STATUS
 * ========================================
 *
 * Name: Harry Potter
 * Haus: Gryffindor
 * Lebenspunkte: 100 / 120
 * Magiepunkte: 85 / 100
 * Angriffsstärke: 30
 * Heiltränke: 2
 * Basilisk-Lebenspunkte: 170
 * Fawkes verfügbar: true
 *
 * ========================================
 *
 * Das Anzeigen des Status kostet keine Kampfrunde.
 *
 * -------------------------------------------------------------
 * OPTION 0 - FLIEHEN
 * -------------------------------------------------------------
 *
 * Beendet die Kampfsequenz.
 *
 * "Strategischer Rückzug erfolgreich."
 *
 * Snape:
 * "50 Punkte Abzug für Gryffindor."
 *
 * -------------------------------------------------------------
 * UNGÜLTIGE EINGABE
 * -------------------------------------------------------------
 *
 * ERROR 404: Spell not found.
 *
 * Ungültige Aktionen dürfen keine Spielwerte verändern.
 *
 * -------------------------------------------------------------
 * SPIELENDE
 * -------------------------------------------------------------
 *
 * Wenn der Spieler keine Lebenspunkte mehr besitzt:
 *
 * GAME OVER!
 *
 * "Du wurdest zum neuen Hausgeist ernannt."
 *
 * Wenn der Basilisk keine Lebenspunkte mehr besitzt:
 *
 * VICTORY!
 *
 * "ACHIEVEMENT UNLOCKED: MASTER OF THE CHAMBER!"
 *
 * Wenn der Spieler geflohen ist:
 *
 * "QUEST ABORTED!"
 *
 * Lebenspunkte, Magiepunkte und Heiltränke dürfen
 * niemals negativ werden.
 *
 * BONUS:
 *
 * Zählt zusätzlich:
 *
 * - Erfolgreich ausgeführte Zaubersprüche
 * - Verwendete Heiltränke
 * - Verbrauchte Magiepunkte
 * - Insgesamt verursachten Schaden
 * - Insgesamt erhaltenen Schaden
 *
 * Zählt beim Schaden nur die tatsächlich
 * abgezogenen Lebenspunkte.
 *
 * Gebt am Ende eine vollständige Kampfstatistik aus.
 *
 * =============================================================
 * LEVEL 14 - FINAL BOSS
 * HOGWARTS OS: SCHOOL OF WITCHCRAFT AND SOFTWARE ENGINEERING
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 45-60 Minuten oder länger
 *
 * Dumbledore benötigt eine neue Verwaltungssoftware
 * für Hogwarts.
 *
 * Die bisherige Schülerdatenbank besteht aus einer Datei:
 *
 * hogwarts_final_final_DOBBY_NEU_BACKUP.xlsx
 *
 * Hermine kennt die Datei.
 * Ron versteht die Datei nicht.
 * Neville hat die Datei gelöscht.
 * Voldemort besitzt das einzige Backup.
 *
 * Entwickelt ein vollständiges Verwaltungssystem
 * für Hogwarts.
 *
 * -------------------------------------------------------------
 * STARTBEDINGUNGEN
 * -------------------------------------------------------------
 *
 * Schülerkapazität: 8
 * Registrierte Schüler: 5
 * Schulbudget: 500 Galleonen
 * Zaubertrankbestand: 30
 * Vergangene Schultage: 0
 * Abgeschlossene Unterrichtsstunden: 0
 * Insgesamt gesammelte Erfahrungspunkte: 0
 *
 * Erstellt folgende parallele Arrays:
 *
 * String-Array: Schülernamen
 * String-Array: Häuser
 * int-Array: Magische Stärke
 * int-Array: Erfahrungspunkte
 *
 * Alle vier Arrays besitzen dieselbe Länge.
 *
 * Bereits registrierte Schüler:
 *
 * Name                Haus          Stärke    XP
 *
 * Harry Potter        Gryffindor      70       0
 * Hermine Granger     Gryffindor      95       0
 * Ron Weasley         Gryffindor      40       0
 * Luna Lovegood       Ravenclaw       75       0
 * Draco Malfoy        Slytherin       65       0
 *
 * Erstellt zusätzlich zwei unabhängige Arrays
 * für die Verwaltung des Hauspokals.
 *
 * Häuser:
 *
 * Gryffindor, Ravenclaw, Hufflepuff, Slytherin
 *
 * Hauspunkte:
 *
 * 100, 100, 100, 100
 *
 * Diese beiden Arrays besitzen jeweils vier Plätze
 * und werden bei einer Schulerweiterung nicht vergrößert.
 *
 * ========================================
 *                HOGWARTS OS
 * ========================================
 *
 *  1. Schüler anzeigen
 *  2. Schüler aufnehmen
 *  3. Schüler umbenennen
 *  4. Schüler suchen
 *  5. Unterricht starten
 *  6. Schüler trainieren
 *  7. Zaubertränke kaufen
 *  8. Hogwarts erweitern
 *  9. Nächsten Schultag starten
 * 10. Hauspokal anzeigen
 * 11. Schulstatistik anzeigen
 *  0. Programm beenden
 *
 * ========================================
 *
 * Das Menü soll so lange wiederholt werden,
 * bis der Benutzer die 0 eingibt.
 *
 * Sämtliche Spielwerte müssen zwischen den einzelnen
 * Menüdurchläufen erhalten bleiben.
 *
 * -------------------------------------------------------------
 * OPTION 1 - SCHÜLER ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche registrierten Schüler aus.
 *
 * Beispiel:
 *
 * ID 1 | Harry Potter | Gryffindor | Stärke: 70 | XP: 0
 * ID 2 | Hermine Granger | Gryffindor | Stärke: 95 | XP: 0
 * ID 3 | Ron Weasley | Gryffindor | Stärke: 40 | XP: 0
 *
 * Freie Array-Plätze sollen nicht ausgegeben werden.
 *
 * -------------------------------------------------------------
 * OPTION 2 - SCHÜLER AUFNEHMEN
 * -------------------------------------------------------------
 *
 * Fragt nach folgenden Informationen:
 *
 * - Vollständiger Name
 * - Alter
 * - Magische Stärke
 * - Besitzt einen Zauberstab? (boolean)
 * - Besitzt magische Fähigkeiten? (boolean)
 *
 * Ein Schüler darf aufgenommen werden, wenn:
 *
 * - Der Name nicht leer ist.
 * - Der Name noch nicht vergeben wurde.
 * - Das Alter mindestens 11 beträgt.
 * - Die magische Stärke zwischen 1 und 100 liegt.
 * - Ein Zauberstab vorhanden ist.
 * - Magische Fähigkeiten vorhanden sind.
 * - Noch ein freier Platz im Array vorhanden ist.
 *
 * Überprüft mithilfe einer Schleife, ob der Name
 * bereits vergeben wurde.
 *
 * Groß- und Kleinschreibung spielen dabei keine Rolle.
 *
 * Bei erfolgreicher Aufnahme erscheint die Auswahl
 * des Sprechenden Hutes:
 *
 * 1. Mut          -> Gryffindor
 * 2. Intelligenz  -> Ravenclaw
 * 3. Loyalität    -> Hufflepuff
 * 4. Ehrgeiz      -> Slytherin
 *
 * Ungültige Auswahlen müssen erneut abgefragt werden.
 *
 * Speichert anschließend den Namen, das Haus
 * und die magische Stärke in den entsprechenden Arrays.
 *
 * Die Erfahrungspunkte beginnen bei 0.
 *
 * Erhöht die Anzahl der registrierten Schüler.
 *
 * Alter, Zauberstab und magische Fähigkeiten müssen
 * nicht dauerhaft gespeichert werden.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * NEW WIZARD REGISTERED!
 *
 * Bei fehlenden magischen Fähigkeiten:
 *
 * ERROR: MuggelDetectedException
 *
 * -------------------------------------------------------------
 * OPTION 3 - SCHÜLER UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Schüler mit ihrer ID an.
 *
 * Fragt nach der ID und dem neuen Namen.
 *
 * Überprüft:
 *
 * - Existiert die ausgewählte ID?
 * - Ist der neue Name nicht leer?
 * - Ist der Name nicht bereits einem anderen
 *   Schüler zugeordnet?
 *
 * Überschreibt anschließend den bisherigen Namen.
 *
 * Beispiel:
 *
 * Ron Weasley
 *
 * wird zu:
 *
 * Ronald Bilius Weasley - Professional Debugger
 *
 * Haus, magische Stärke und Erfahrungspunkte
 * bleiben unverändert.
 *
 * -------------------------------------------------------------
 * OPTION 4 - SCHÜLER SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach dem Namen eines Schülers.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Gebt bei erfolgreicher Suche folgende Informationen aus:
 *
 * - Name
 * - ID
 * - Array-Index
 * - Haus
 * - Magische Stärke
 * - Erfahrungspunkte
 *
 * Wenn niemand gefunden wurde:
 *
 * ERROR 404: Wizard not found.
 *
 * "Bitte überprüft die Karte des Rumtreibers."
 *
 * -------------------------------------------------------------
 * OPTION 5 - UNTERRICHT STARTEN
 * -------------------------------------------------------------
 *
 * Erstellt folgende Unterrichtsfächer:
 *
 * ========================================
 *             LESSON TERMINAL
 * ========================================
 *
 * 1. Kräuterkunde
 *    Mindeststärke: 10
 *    Belohnung: 20 Galleonen
 *    Zaubertrankverbrauch: 1
 *    Erfahrungspunkte: 10
 *    Hauspunkte: 5
 *
 * 2. Zauberkunst
 *    Mindeststärke: 30
 *    Belohnung: 50 Galleonen
 *    Zaubertrankverbrauch: 2
 *    Erfahrungspunkte: 25
 *    Hauspunkte: 10
 *
 * 3. Zaubertränke
 *    Mindeststärke: 50
 *    Belohnung: 100 Galleonen
 *    Zaubertrankverbrauch: 3
 *    Erfahrungspunkte: 50
 *    Hauspunkte: 20
 *
 * 4. Verteidigung gegen die dunklen Künste
 *    Mindeststärke: 75
 *    Belohnung: 200 Galleonen
 *    Zaubertrankverbrauch: 5
 *    Erfahrungspunkte: 100
 *    Hauspunkte: 40
 *
 * 5. Java-Programmierung bei Professor Snape
 *    Mindeststärke: 100
 *    Belohnung: 500 Galleonen
 *    Zaubertrankverbrauch: 10
 *    Erfahrungspunkte: 250
 *    Hauspunkte: 100
 *
 * 0. Unterricht abbrechen
 *
 * ========================================
 *
 * Fragt den Benutzer:
 *
 * - Welcher Unterricht soll gestartet werden?
 * - Welcher registrierte Schüler soll teilnehmen?
 *
 * Eine Unterrichtsstunde ist nur erfolgreich, wenn:
 *
 * - Das Unterrichtsfach existiert.
 * - Der ausgewählte Schüler existiert.
 * - Die magische Stärke des Schülers ausreicht.
 * - Genügend Zaubertränke vorhanden sind.
 *
 * Bei einer erfolgreichen Unterrichtsstunde:
 *
 * - Belohnung zum Schulbudget addieren
 * - Zaubertrankbestand reduzieren
 * - Erfahrungspunkte des Schülers erhöhen
 * - Gesamterfahrungspunkte erhöhen
 * - Anzahl abgeschlossener Unterrichtsstunden erhöhen
 * - Hauspunkte des entsprechenden Hauses erhöhen
 *
 * Durchsucht das Array mit den Häusern, um
 * herauszufinden, welchem Haus die Punkte
 * gutgeschrieben werden müssen.
 *
 * Beispiel mit den Startwerten:
 *
 * Schüler: Hermine Granger
 * Unterricht: Verteidigung gegen die dunklen Künste
 *
 * LOADING LESSON...
 * CHECKING MAGIC LEVEL...
 * CASTING EXPECTO PATRONUM...
 *
 * LESSON COMPLETE!
 *
 * Belohnung: 200 Galleonen
 * Erfahrungspunkte: 100
 * Hauspunkte für Gryffindor: 40
 * Verbrauchte Zaubertränke: 5
 *
 * Neues Schulbudget: 700 Galleonen
 * Verbleibende Zaubertränke: 25
 * Gryffindor-Hauspunkte: 140
 *
 * Bei einer fehlgeschlagenen Unterrichtsstunde
 * dürfen sich keine Bestände oder Statistiken verändern.
 *
 * Unterrichtsstunden dürfen wiederholt werden.
 * Jede Wiederholung gilt als neue Unterrichtsstunde.
 *
 * -------------------------------------------------------------
 * OPTION 6 - SCHÜLER TRAINIEREN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Schüler mit ihrer magischen Stärke an.
 *
 * Fragt nach der ID des Schülers, der trainiert werden soll.
 *
 * Ein Training kostet 50 Galleonen.
 *
 * Bei erfolgreichem Training steigt die magische
 * Stärke des ausgewählten Schülers um zehn Punkte.
 *
 * Die maximale magische Stärke beträgt 100.
 *
 * Voraussetzungen:
 *
 * - Der Schüler existiert.
 * - Mindestens 50 Galleonen sind vorhanden.
 * - Die magische Stärke liegt unter 100.
 *
 * Bei erfolgreichem Training:
 *
 * MAGIC UPGRADE SUCCESSFUL!
 *
 * Bei maximaler Stärke:
 *
 * ERROR: Dieser Schüler hat Hogwarts durchgespielt.
 *
 * -------------------------------------------------------------
 * OPTION 7 - ZAUBERTRÄNKE KAUFEN
 * -------------------------------------------------------------
 *
 * Ein Händler aus der Winkelgasse bietet Zaubertränke an.
 *
 * Ein Zaubertrank kostet zehn Galleonen.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Die Anzahl muss größer als 0 sein.
 * Das Schulbudget muss ausreichen.
 *
 * Bei erfolgreichem Kauf:
 *
 * - Schulbudget reduzieren
 * - Zaubertrankbestand erhöhen
 *
 * Beispiel:
 *
 * Gewünschte Zaubertränke: 10
 * Gesamtkosten: 100 Galleonen
 *
 * POTION DELIVERY SUCCESSFUL!
 *
 * Snape:
 * "Diese Qualität ist bestenfalls akzeptabel."
 *
 * -------------------------------------------------------------
 * OPTION 8 - HOGWARTS ERWEITERN
 * -------------------------------------------------------------
 *
 * Ein zusätzlicher Schülerplatz kostet 100 Galleonen.
 *
 * Fragt den Benutzer, wie viele zusätzliche Plätze
 * benötigt werden.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Gesamtkosten.
 *
 * Wenn genügend Galleonen vorhanden sind:
 *
 * - Erstellt ein größeres String-Array für die Namen.
 * - Erstellt ein größeres String-Array für die Häuser.
 * - Erstellt ein größeres int-Array für die Stärke.
 * - Erstellt ein größeres int-Array für die XP.
 * - Kopiert sämtliche vorhandenen Informationen.
 * - Ersetzt die bisherigen Arrays.
 * - Zieht die Kosten vom Schulbudget ab.
 *
 * Die Anzahl der registrierten Schüler verändert
 * sich durch die Erweiterung nicht.
 *
 * Achtet darauf, dass sämtliche Schüler-Arrays
 * weiterhin dieselbe Länge besitzen.
 *
 * HOGWARTS MEMORY ALLOCATION SUCCESSFUL!
 *
 * Dumbledore:
 * "Der Raum der Wünsche wurde erfolgreich erweitert."
 *
 * -------------------------------------------------------------
 * OPTION 9 - NÄCHSTEN SCHULTAG STARTEN
 * -------------------------------------------------------------
 *
 * Jeder Schultag verbraucht Ressourcen.
 *
 * Pro registriertem Schüler wird ein Zaubertrank benötigt.
 *
 * Zusätzlich kostet jeder Schultag 20 Galleonen.
 *
 * Überprüft zunächst, ob beide Bestände ausreichen.
 *
 * Wenn genügend Ressourcen vorhanden sind:
 *
 * - Zaubertrankbestand reduzieren
 * - Schulbudget reduzieren
 * - Anzahl der Schultage um eins erhöhen
 *
 * Gebt mithilfe einer Schleife für jeden Schüler
 * eine individuelle Meldung aus.
 *
 * Beispiel:
 *
 * Harry Potter beginnt den Unterricht.
 * Hermine Granger hat bereits alle Aufgaben erledigt.
 * Ron Weasley sucht seinen Zauberstab.
 * Luna Lovegood untersucht unsichtbare Bugs.
 * Draco Malfoy beschwert sich beim Schulleiter.
 *
 * Für alle anderen Schüler genügt eine Standardmeldung.
 *
 * DAY 1 COMPLETED!
 *
 * Verbrauchte Zaubertränke: 5
 * Verbleibende Zaubertränke: 25
 * Verbleibendes Schulbudget: 480 Galleonen
 *
 * Wenn die Bestände nicht ausreichen, kann der
 * nächste Schultag nicht gestartet werden.
 *
 * Sämtliche Werte bleiben in diesem Fall unverändert.
 *
 * Bei jedem fünften erfolgreich abgeschlossenen Schultag:
 *
 * ACHIEVEMENT UNLOCKED: HOGWARTS SURVIVOR!
 *
 * Verwendet hierfür den Modulo-Operator.
 *
 * -------------------------------------------------------------
 * OPTION 10 - HAUSPOKAL ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche Häuser mit ihren Hauspunkten aus.
 *
 * Berechnet zusätzlich:
 *
 * - Gesamtanzahl aller Hauspunkte
 * - Durchschnittliche Hauspunkte
 * - Haus mit den meisten Punkten
 * - Haus mit den wenigsten Punkten
 *
 * Zählt außerdem mithilfe einer Schleife,
 * wie viele registrierte Schüler jedem Haus angehören.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *              HOUSE CUP
 * ========================================
 *
 * Gryffindor  | Schüler: 3 | Punkte: 100
 * Ravenclaw   | Schüler: 1 | Punkte: 100
 * Hufflepuff  | Schüler: 0 | Punkte: 100
 * Slytherin   | Schüler: 1 | Punkte: 100
 *
 * Gesamtpunkte: 400
 * Durchschnitt: 100.0
 *
 * ========================================
 *
 * Bei einem Gleichstand genügt jeweils das erste Haus.
 *
 * Wenn Gryffindor führt:
 *
 * "Dumbledore ist mit der Statistik zufrieden."
 *
 * Wenn Slytherin führt:
 *
 * "Snape hat zum ersten Mal gelächelt."
 *
 * -------------------------------------------------------------
 * OPTION 11 - SCHULSTATISTIK ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Informationen aus.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *             HOGWARTS REPORT
 * ========================================
 *
 * Vergangene Schultage: 0
 * Registrierte Schüler: 5
 * Schülerkapazität: 8
 * Freie Plätze: 3
 * Schulbudget: 500 Galleonen
 * Zaubertränke: 30
 * Abgeschlossene Unterrichtsstunden: 0
 * Gesamterfahrungspunkte: 0
 *
 * ========================================
 *
 * Berechnet zusätzlich:
 *
 * - Gesamte magische Stärke aller Schüler
 * - Durchschnittliche magische Stärke
 * - Schüler mit der höchsten magischen Stärke
 * - Schüler mit der niedrigsten magischen Stärke
 * - Schüler mit den meisten Erfahrungspunkten
 * - Anzahl der Schüler mit Stärke 100
 *
 * Bei einem Gleichstand genügt jeweils der erste Schüler.
 *
 * Wenn keine Schüler registriert sind, darf nicht
 * durch 0 dividiert werden.
 *
 * Berechnet außerdem, wie viele vollständige Schultage
 * mit den vorhandenen Ressourcen noch möglich wären.
 *
 * Berücksichtigt dabei sowohl den Zaubertrankbestand
 * als auch das Schulbudget.
 *
 * Der kleinere der beiden Werte entscheidet.
 *
 * Wenn keine Schüler registriert sind,
 * soll keine Schultagberechnung durchgeführt werden.
 *
 * Bei weniger als 50 Galleonen:
 *
 * "WARNUNG: Hogwarts befindet sich in einer Finanzkrise."
 *
 * Wenn nicht genügend Zaubertränke für einen
 * weiteren Schultag vorhanden sind:
 *
 * CRITICAL ERROR: InsufficientPotionException
 *
 * Wenn keine freien Schülerplätze vorhanden sind:
 *
 * ERROR: HogwartsArrayFullException
 *
 * -------------------------------------------------------------
 * OPTION 0 - PROGRAMM BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet die Menüschleife.
 *
 * SHUTTING DOWN HOGWARTS OS...
 * SAVING STUDENT DATABASE...
 * BACKUP SUCCESSFUL...
 *
 * ERROR: Neville hat das Backup gelöscht.
 *
 * Snape:
 *
 * "100 Punkte Abzug für Gryffindor."
 *
 * =============================================================
 * BONUS 1 - DIE KARTE DES RUMTREIBERS
 * =============================================================
 *
 * Erstellt zusätzlich ein String-Array für den
 * aktuellen Aufenthaltsort jedes Schülers.
 *
 * Das Array besitzt genauso viele Plätze wie
 * das Array mit den Schülernamen.
 *
 * Jeder bereits registrierte und neu aufgenommene
 * Schüler beginnt in der Großen Halle.
 *
 * Mögliche Aufenthaltsorte:
 *
 * 1. Große Halle
 * 2. Bibliothek
 * 3. Gemeinschaftsraum
 * 4. Raum der Wünsche
 * 5. Verbotener Wald
 * 6. Winkelgasse
 *
 * Ergänzt einen Menüpunkt, über den der Aufenthaltsort
 * eines Schülers aktualisiert werden kann.
 *
 * Überprüft die Schüler-ID und die Ortsauswahl.
 *
 * Ergänzt außerdem eine Suche nach Aufenthaltsorten.
 *
 * Beispiel:
 *
 * Gesuchter Ort: Bibliothek
 *
 * Hermine Granger wurde gefunden.
 * Luna Lovegood wurde gefunden.
 *
 * Anzahl der Schüler in der Bibliothek: 2
 *
 * Wenn Harry Potter im Verbotenen Wald gefunden wird:
 *
 * "WARNUNG: Harry hat eine neue Nebenquest gestartet."
 *
 * Bei einer Schulerweiterung muss auch das
 * Aufenthaltsort-Array vergrößert werden.
 *
 * =============================================================
 * BONUS 2 - DOBBYS SOCKENVERWALTUNG
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Socken:
 *
 * Rote Socke
 * Grüne Socke
 * Blaue Socke
 * Unsichtbare Socke
 * RGB-Gaming-Socke
 *
 * Erstellt zusätzlich ein boolean-Array.
 *
 * true  = Socke wurde verschenkt
 * false = Socke ist noch verfügbar
 *
 * Ergänzt einen Menüpunkt zur Sockenverwaltung.
 *
 * Zeigt sämtliche Socken mit ihrem Status an.
 *
 * Fragt den Benutzer, welche Socke verschenkt werden soll.
 *
 * Eine Socke darf nur einmal verschenkt werden.
 *
 * Gebt anschließend aus:
 *
 * - Anzahl verfügbarer Socken
 * - Anzahl verschenkter Socken
 * - Namen aller verfügbaren Socken
 *
 * Wenn sämtliche Socken verschenkt wurden:
 *
 * ACHIEVEMENT UNLOCKED: DOBBY IS FREE!
 *
 * =============================================================
 * BONUS 3 - DIE WINKELGASSE
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Produkten:
 *
 * Zauberstab
 * Unsichtbarkeitsumhang
 * Schokofrosch
 * Nimbus 2000
 * Magische Gummiente
 * Dose Thunfisch
 *
 * Erstellt zusätzlich ein int-Array mit den Preisen:
 *
 * 50, 300, 5, 750, 10, 3
 *
 * Erstellt außerdem ein int-Array für die
 * bereits gekauften Mengen.
 *
 * Ergänzt einen Menüpunkt für den Einkauf
 * in der Winkelgasse.
 *
 * Der Benutzer darf ein Produkt auswählen
 * und die gewünschte Menge eingeben.
 *
 * Überprüft:
 *
 * - Existiert das Produkt?
 * - Ist die gewünschte Menge größer als 0?
 * - Reicht das Schulbudget aus?
 *
 * Aktualisiert bei erfolgreichem Kauf
 * das Schulbudget und den Produktbestand.
 *
 * Die gekauften Produkte dienen zunächst nur
 * der Inventarverwaltung.
 *
 * Wenn mindestens zehn magische Gummienten
 * gekauft wurden:
 *
 * ACHIEVEMENT UNLOCKED: RUBBER DUCK WIZARDRY!
 *
 * Wenn mindestens 100 Dosen Thunfisch gekauft wurden:
 *
 * "Günther wurde zum Schulleiter ernannt."
 *
 * =============================================================
 * BONUS 4 - SNAPES HAUSPUNKTEVERWALTUNG
 * =============================================================
 *
 * Ergänzt einen Menüpunkt, über den Hauspunkte
 * hinzugefügt oder abgezogen werden können.
 *
 * Fragt nach:
 *
 * - Haus
 * - Anzahl der Punkte
 * - Begründung
 *
 * Positive Zahlen erhöhen die Hauspunkte.
 * Negative Zahlen reduzieren die Hauspunkte.
 *
 * Negative Gesamtpunktzahlen sind erlaubt.
 *
 * Beispiel:
 *
 * Haus: Gryffindor
 * Punkte: -50
 * Begründung: Harry hat geatmet.
 *
 * Snape:
 * "Eine absolut nachvollziehbare Entscheidung."
 *
 * Wenn einem Haus mehr als 100 Punkte auf einmal
 * abgezogen werden:
 *
 * "WARNUNG: Professor Snape befindet sich im Rage-Modus."
 *
 * =============================================================
 * BONUS 5 - DIE ZAG-PRÜFUNG
 * =============================================================
 *
 * Erstellt ein kleines Java-Quiz.
 *
 * Erstellt ein String-Array mit folgenden Fragen:
 *
 * 1. Bei welchem Index beginnt ein Array?
 * 2. Welche Schleife läuft mindestens einmal?
 * 3. Welche Methode vergleicht den Inhalt zweier Strings?
 * 4. Welcher Operator steht für logisches UND?
 * 5. Welcher Datentyp speichert true oder false?
 * 6. Welcher Operator liefert den Rest einer Division?
 * 7. Welche Eigenschaft liefert die Länge eines Arrays?
 * 8. Wie heißt die Java-Klasse für Benutzereingaben,
 *    die wir bisher verwendet haben?
 *
 * Erstellt ein zweites String-Array mit den Antworten:
 *
 * 0
 * do-while
 * equals
 * &&
 * boolean
 * %
 * length
 * Scanner
 *
 * Stellt sämtliche Fragen mithilfe einer Schleife.
 *
 * Vergleicht die Antworten mit den gespeicherten Lösungen.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Für jede richtige Antwort gibt es einen Punkt.
 *
 * Gebt am Ende die erreichte Punktzahl und die Note aus.
 *
 * 8 Punkte:
 * "Ohnegleichen"
 *
 * 6 - 7 Punkte:
 * "Erwartungen übertroffen"
 *
 * 4 - 5 Punkte:
 * "Annehmbar"
 *
 * 2 - 3 Punkte:
 * "Mies"
 *
 * 1 Punkt:
 * "Schrecklich"
 *
 * 0 Punkte:
 * "Troll"
 *
 * Bei acht richtigen Antworten:
 *
 * ACHIEVEMENT UNLOCKED: HERMIONE MODE!
 *
 * Bei null richtigen Antworten:
 *
 * "Ron empfiehlt, gemeinsam Tag 01 zu wiederholen."
 *
 * =============================================================
 * BONUS 6 - EIN SCHÜLER VERLÄSST HOGWARTS
 * =============================================================
 *
 * Ergänzt einen Menüpunkt, über den ein Schüler
 * aus Hogwarts entfernt werden kann.
 *
 * Fragt nach der ID des Schülers.
 *
 * Überprüft, ob die ID gültig ist.
 *
 * Verschiebt anschließend alle nachfolgenden
 * Array-Elemente um einen Platz nach links.
 *
 * Setzt den letzten zuvor belegten Platz zurück:
 *
 * Name: null
 * Haus: null
 * Magische Stärke: 0
 * Erfahrungspunkte: 0
 * Aufenthaltsort, falls vorhanden: null
 *
 * Reduziert die Anzahl der registrierten Schüler.
 *
 * Achtet darauf, dass sämtliche parallelen
 * Schüler-Arrays gemeinsam verschoben werden.
 *
 * Die bereits gesammelten Hauspunkte und die
 * historischen Gesamterfahrungspunkte bleiben erhalten.
 *
 * Die Statistik der aktuell registrierten Schüler
 * muss jedoch neu berechnet werden.
 *
 * WIZARD SUCCESSFULLY UNINSTALLED!
 *
 * =============================================================
 * BONUS 7 - DIE HORKRUX-SUCHE
 * =============================================================
 *
 * Erstellt ein String-Array mit sieben Horkruxen:
 *
 * Tom Riddles Tagebuch
 * Vorlost Gaunts Ring
 * Slytherins Medaillon
 * Hufflepuffs Kelch
 * Ravenclaws Diadem
 * Nagini
 * Harrys unbeabsichtigtes Seelenfragment
 *
 * Erstellt zusätzlich ein boolean-Array.
 *
 * true  = Horkrux wurde vernichtet
 * false = Horkrux existiert noch
 *
 * Die Vernichtung wird ausschließlich durch das
 * Ändern des boolean-Wertes simuliert.
 *
 * Erstellt außerdem ein int-Array mit den benötigten
 * magischen Stärkewerten:
 *
 * 20, 40, 50, 60, 75, 90, 100
 *
 * Ergänzt einen Menüpunkt für die Horkrux-Missionen.
 *
 * Zeigt sämtliche Horkruxe mit ihrem Status an.
 *
 * Fragt den Benutzer:
 *
 * - Welcher Horkrux soll vernichtet werden?
 * - Welcher Schüler soll die Mission durchführen?
 *
 * Eine Mission ist nur erfolgreich, wenn:
 *
 * - Der Horkrux existiert.
 * - Der Horkrux noch nicht vernichtet wurde.
 * - Der Schüler existiert.
 * - Die magische Stärke des Schülers ausreicht.
 * - Mindestens fünf Zaubertränke vorhanden sind.
 *
 * Bei einer erfolgreichen Mission:
 *
 * - Horkrux als vernichtet markieren
 * - Fünf Zaubertränke abziehen
 * - 200 Erfahrungspunkte zum Schüler addieren
 * - 200 zu den Gesamterfahrungspunkten addieren
 * - 100 Galleonen zum Schulbudget addieren
 * - 50 Hauspunkte dem entsprechenden Haus hinzufügen
 *
 * Ein bereits vernichteter Horkrux darf nicht
 * erneut belohnt werden.
 *
 * Diese Missionen werden unabhängig von den
 * normalen Unterrichtsstunden gezählt.
 *
 * Gebt anschließend aus:
 *
 * - Anzahl vernichteter Horkruxe
 * - Anzahl verbleibender Horkruxe
 * - Namen aller verbleibenden Horkruxe
 *
 * Beispiel:
 *
 * ========================================
 *            HORCRUX TRACKER
 * ========================================
 *
 * Vernichtet: 3 / 7
 * Verbleibend: 4
 *
 * Voldemort.exe: teilweise deinstalliert.
 *
 * ========================================
 *
 * =============================================================
 * BONUS 8 - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt beim Anzeigen der Schulstatistik folgende Erfolge:
 *
 * Mindestens zehn abgeschlossene Unterrichtsstunden:
 *
 * ACHIEVEMENT: Professional Wizard
 *
 * Mindestens zehn registrierte Schüler:
 *
 * ACHIEVEMENT: Hogwarts Expansion Pack
 *
 * Mindestens 100 Zaubertränke:
 *
 * ACHIEVEMENT: Snape's Potion Factory
 *
 * Mindestens 1000 Galleonen:
 *
 * ACHIEVEMENT: Gringotts Premium Customer
 *
 * Mindestens 20 abgeschlossene Schultage:
 *
 * ACHIEVEMENT: Hogwarts Veteran
 *
 * Mindestens drei Schüler mit Stärke 100:
 *
 * ACHIEVEMENT: Order of the Java Developers
 *
 * Ein Haus besitzt mindestens 1000 Hauspunkte:
 *
 * ACHIEVEMENT: House Cup Overlord
 *
 * Kein Schulbudget und keine Zaubertränke:
 *
 * ACHIEVEMENT: Ron Weasley's Financial Management
 *
 * =============================================================
 * BONUS 9 - DIE SCHLACHT UM HOGWARTS
 * =============================================================
 *
 * Voraussetzung: BONUS 7 wurde umgesetzt.
 *
 * Ergänzt einen Menüpunkt für die finale Mission.
 *
 * "Voldemort besiegen"
 *
 * Die finale Mission ist nur möglich, wenn:
 *
 * - Sämtliche sieben Horkruxe vernichtet wurden.
 * - Mindestens zehn Schüler registriert sind.
 * - Mindestens 20 Schultage abgeschlossen wurden.
 * - Mindestens zehn Unterrichtsstunden abgeschlossen wurden.
 * - Die gesamte magische Stärke aller Schüler
 *   mindestens 700 beträgt.
 * - Mindestens 20 Zaubertränke vorhanden sind.
 * - Voldemort noch nicht besiegt wurde.
 *
 * Wenn eine Voraussetzung nicht erfüllt ist,
 * gebt eine entsprechende Fehlermeldung aus.
 *
 * Bei erfolgreicher Mission:
 *
 * - 20 Zaubertränke abziehen
 * - Eine boolean-Variable auf true setzen,
 *   die speichert, dass Voldemort besiegt wurde
 *
 * Die finale Mission darf nur einmal erfolgreich
 * abgeschlossen werden.
 *
 * Gebt anschließend folgende Meldungen aus:
 *
 * ========================================
 *             FINAL BOSS BATTLE
 * ========================================
 *
 * Loading Hogwarts Defense System...
 * Checking magical permissions...
 * Verifying Horcrux database...
 * Casting Expelliarmus...
 * Removing Voldemort from administrators...
 * Uninstalling DarkMagicOS...
 *
 * VOLDEMORT.EXE SUCCESSFULLY REMOVED!
 *
 * ACHIEVEMENT UNLOCKED: THE BOY WHO CODED!
 *
 * Hogwarts wurde gerettet.
 *
 * Harry kann endlich Urlaub machen.
 * Ron hat endlich Java verstanden.
 * Hermine entwickelt bereits HogwartsOS 2.0.
 * Neville erhält keine Administratorrechte mehr.
 *
 * Snape zieht trotzdem 50 Punkte von Gryffindor ab.
 *
 * ========================================
 *
 * BONUS:
 *
 * Verwendet eine Schleife und Thread.sleep(1000),
 * um die einzelnen Systemmeldungen nacheinander
 * auszugeben.
 *
 * Speichert die Meldungen dafür in einem String-Array.
 *
 * Bei einer Unterbrechung wird nur die Animation
 * abgebrochen. Der bereits gespeicherte Missionserfolg
 * bleibt erhalten.
 *
 * =============================================================
 * BONUS 10 - SECRET ENDING
 * =============================================================
 *
 * Voraussetzungen:
 *
 * BONUS 3 und BONUS 9 wurden umgesetzt.
 *
 * Wenn folgende Bedingungen gleichzeitig erfüllt sind:
 *
 * - Voldemort wurde besiegt.
 * - Günther McSchnurr ist Schüler von Hogwarts.
 * - Mindestens 2000 Galleonen sind vorhanden.
 * - Mindestens 100 Dosen Thunfisch wurden gekauft.
 *
 * Erscheint beim Anzeigen der Schulstatistik
 * folgende Meldung:
 *
 * ========================================
 *           SECRET ENDING UNLOCKED
 * ========================================
 *
 * Voldemort wurde besiegt.
 *
 * Dumbledore geht in den Ruhestand.
 *
 * Günther wurde zum neuen Schulleiter ernannt.
 *
 * Sämtliche Unterrichtsfächer wurden ersetzt:
 *
 * - Verteidigung gegen leere Thunfischdosen
 * - Fortgeschrittenes Schlafen
 * - Angewandte Weltherrschaft
 * - Kratzen an Produktionsservern
 *
 * Slytherin erhält 999999 Hauspunkte.
 *
 * Dobby wird zum persönlichen Butler ernannt.
 *
 * Hogwarts wurde in Catwarts umbenannt.
 *
 * Günther:
 *
 * "Accio Thunfisch!"
 *
 * WORLD DOMINATION SUCCESSFUL!
 *
 * ========================================
 *
 * =============================================================
 * ALLGEMEINE REGELN
 * =============================================================
 *
 * Verwendet ausschließlich bisher behandelte Themen:
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Logische Operatoren
 * - Scanner
 * - Arrays
 * - While-Schleifen
 * - Do-While-Schleifen
 * - For-Schleifen
 *
 * Optional:
 *
 * - Thread.sleep()
 * - Try-Catch
 *
 * Ihr benötigt keine:
 *
 * - ArrayList
 * - Eigenen Methoden
 * - Zusätzlichen Klassen
 * - Objektorientierte Programmierung
 * - Datenbanken
 * - Game Engine
 * - Dunkle Magie
 * - Unverzeihlichen Flüche
 * - Administratorrechte von Voldemort
 * - Acht Jahre Berufserfahrung in Hogwarts
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * die erwarteten Datentypen eingibt.
 *
 * Achtet auf die nextLine()-Falle nach Zahleneingaben
 * und boolean-Eingaben.
 *
 * Schließt euren Scanner am Ende des Programms.
 *
 * Sämtliche Preise, Stärkewerte, Verbrauchswerte
 * und Spielregeln wurden für diese Übung erfunden.
 *
 * =============================================================
 * WICHTIG - WIE FANGE ICH BEIM FINAL BOSS AN?
 * =============================================================
 *
 * Versucht nicht, das gesamte Programm gleichzeitig
 * zu entwickeln.
 *
 * 1. Erstellt eure Startvariablen.
 *
 * 2. Erstellt die benötigten Arrays.
 *
 * 3. Erstellt das Hauptmenü.
 *
 * 4. Überprüft, ob das Menü wiederholt angezeigt wird.
 *
 * 5. Überprüft, ob das Menü beendet werden kann.
 *
 * 6. Implementiert den ersten Menüpunkt.
 *
 * 7. Testet den ersten Menüpunkt.
 *
 * 8. Ergänzt den nächsten Menüpunkt.
 *
 * 9. Wiederholt diesen Vorgang.
 *
 * Schreibt bei jedem Menüpunkt zunächst als Kommentare
 * auf, was passieren soll.
 *
 * Versucht anschließend, jeden einzelnen Kommentar
 * in Java-Code zu übersetzen.
 *
 * Ein großes Programm besteht aus vielen kleinen
 * Problemen, die ihr einzeln lösen könnt.
 *
 * Ihr müsst nicht direkt die gesamte Lösung kennen.
 *
 * =============================================================
 *
 * Ron:
 *
 * while (true) {
 *     System.out.println("Wingardium Leviosa!");
 * }
 *
 * Hermine:
 *
 * "RON! DU HAST DIE ABBRUCHBEDINGUNG VERGESSEN!"
 *
 * Snape:
 *
 * "50 Punkte Abzug für Gryffindor."
 *
 * =============================================================
 *
 * Die drei unverzeihlichen Flüche der Java-Entwicklung:
 *
 * 1. NullPointerException
 * 2. ArrayIndexOutOfBoundsException
 * 3. Eine Endlosschleife auf dem Produktionsserver
 *
 * =============================================================
 */
}
