package tag04.uebungen.schleifen;

public class JapanischesKernkraftwerk {
    /*
 * =============================================================
 * NIPPON REACTOR OS - DIE RADIOAKTIVE ENDLOSSCHLEIFE
 * =============================================================
 *
 * Willkommen bei NullPointer Energy Japan.
 *
 * Einem fiktiven japanischen Kernkraftwerk, dessen
 * Verwaltungssoftware zuletzt 2003 aktualisiert wurde.
 *
 * Die aktuelle Situation:
 *
 * - Der Verwaltungsserver läuft noch mit Windows XP.
 * - Takeshi hat das Administratorpasswort vergessen.
 * - Hiroshi befindet sich in einer Kaffee-Endlosschleife.
 * - Yuki ist die einzige Person, die Java verstanden hat.
 * - Der Drucker verlangt Cyan, obwohl er schwarz drucken soll.
 * - Godzilla hat sich als neuer Mitarbeiter beworben.
 * - Die Geschäftsführung möchte sämtliche Probleme mit KI lösen.
 * - Günther wurde zum externen Unternehmensberater ernannt.
 *
 * Eure Aufgabe ist es, Nippon Reactor OS zu entwickeln.
 *
 * Sämtliche technischen Werte und Spielmechaniken sind frei
 * erfunden. Es handelt sich um eine Verwaltungssimulation,
 * nicht um die Steuerung eines echten Kernkraftwerks.
 *
 * Eure Ausrüstung:
 *
 * Java, Scanner, Arrays, Bedingungen und Schleifen.
 *
 * =============================================================
 * BEVOR IHR ANFANGT
 * =============================================================
 *
 * Überlegt euch zunächst:
 *
 * - Was soll mein Programm machen?
 * - Welche Informationen benötige ich?
 * - Welche Variablen und Datentypen benötige ich?
 * - Welche Entscheidungen muss mein Programm treffen?
 * - Was muss wiederholt werden?
 * - Wann soll die Wiederholung beendet werden?
 * - Welche Informationen muss ich dauerhaft speichern?
 *
 * Schreibt euren Lösungsweg zunächst als Kommentare.
 * Übersetzt anschließend die Kommentare in Java-Code.
 *
 * Ihr müsst nicht direkt die gesamte Lösung kennen.
 *
 * =============================================================
 * LEVEL 1 - KAFFEE FÜR TAKESHI
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Takeshi hat für die gesamte Abteilung zehn virtuelle
 * Tassen Kaffee bestellt.
 *
 * Gebt mithilfe einer for-Schleife folgende Meldungen aus:
 *
 * Kaffee 1 wurde zubereitet.
 * Kaffee 2 wurde zubereitet.
 * Kaffee 3 wurde zubereitet.
 * ...
 * Kaffee 10 wurde zubereitet.
 *
 * Nach der Schleife:
 *
 * COFFEE PRODUCTION COMPLETE!
 *
 * "Die IT-Abteilung ist jetzt betriebsbereit."
 *
 * BONUS:
 *
 * Eine Tasse kostet 150 Yen.
 *
 * Berechnet mithilfe der Schleife die Gesamtkosten.
 *
 * =============================================================
 * LEVEL 2 - HIROSHIS RAMEN-VORRAT
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Hiroshi besitzt acht Packungen Instant-Ramen.
 *
 * Pro Schleifendurchlauf wird eine Packung an einen
 * Mitarbeiter ausgegeben.
 *
 * Solange noch Ramen vorhanden sind, soll die
 * Ausgabe fortgesetzt werden.
 *
 * Beispiel:
 *
 * Eine Packung Ramen wurde ausgegeben.
 * Verbleibende Packungen: 7
 *
 * Eine Packung Ramen wurde ausgegeben.
 * Verbleibende Packungen: 6
 *
 * ...
 *
 * Verbleibende Packungen: 0
 *
 * CRITICAL ERROR: RamenNotFoundException
 *
 * "Hiroshi beantragt eine Gehaltserhöhung."
 *
 * BONUS:
 *
 * Lasst den Benutzer den ursprünglichen Bestand eingeben.
 *
 * Negative Bestände sind nicht erlaubt.
 *
 * =============================================================
 * LEVEL 3 - DER KAPUTTE LAUTSPRECHER
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Das Durchsagesystem der Kantine besitzt einen Bug.
 *
 * Jede Nachricht wird mehrfach wiederholt.
 *
 * Fragt den Benutzer:
 *
 * - Welche Nachricht soll ausgegeben werden?
 * - Wie oft soll sie wiederholt werden?
 *
 * Beispiel:
 *
 * Nachricht: Heute gibt es Sushi!
 * Wiederholungen: 3
 *
 * Durchsage 1: Heute gibt es Sushi!
 * Durchsage 2: Heute gibt es Sushi!
 * Durchsage 3: Heute gibt es Sushi!
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Die Personalabteilung hat sich beschwert."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * "Das Durchsagesystem befindet sich im Energiesparmodus."
 *
 * In diesem Fall erfolgt keine Durchsage.
 *
 * =============================================================
 * LEVEL 4 - WINDOWS XP WIRD NEU GESTARTET
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: While-Schleife und Scanner
 * Zeit: ca. 5 Minuten
 *
 * Der Bürocomputer von Takeshi benötigt einen Neustart.
 *
 * Fragt den Benutzer, in wie vielen Sekunden
 * der Neustart erfolgen soll.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Neustart in: 5 Sekunden
 * Neustart in: 4 Sekunden
 * Neustart in: 3 Sekunden
 * Neustart in: 2 Sekunden
 * Neustart in: 1 Sekunde
 *
 * SYSTEM REBOOT!
 *
 * Windows XP wird gestartet...
 *
 * ERROR: 847 Updates stehen zur Verfügung.
 *
 * "Geschätzte Installationsdauer: 37 Jahre."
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
 * In diesem Fall darf kein erfolgreicher Neustart
 * ausgegeben werden.
 *
 * =============================================================
 * LEVEL 5 - DIE JAVA-ZERTIFIZIERUNG
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Die IT-Abteilung möchte die Java-Kenntnisse
 * eines neuen Mitarbeiters erfassen.
 *
 * Die Punktzahl muss zwischen 0 und 100 liegen.
 *
 * Fragt den Benutzer nach seiner Punktzahl.
 *
 * Solange die Eingabe ungültig ist, muss erneut
 * nach der Punktzahl gefragt werden.
 *
 * Beispiel:
 *
 * Java-Kenntnisse: -50
 *
 * ERROR: Negative Programmierkenntnisse erkannt.
 *
 * Java-Kenntnisse: 9001
 *
 * ERROR: Du bist nicht der Erfinder von Java.
 *
 * Java-Kenntnisse: 75
 *
 * CERTIFICATION ACCEPTED!
 *
 * Gebt anschließend den entsprechenden Rang aus:
 *
 * 0:
 * "Geschäftsführung"
 *
 * 1 - 20:
 * "Hat Java installiert"
 *
 * 21 - 40:
 * "Junior Copy-Paste Engineer"
 *
 * 41 - 60:
 * "Professional StackOverflow Reader"
 *
 * 61 - 80:
 * "Java Developer"
 *
 * 81 - 99:
 * "Senior Debugging Samurai"
 *
 * 100:
 * "Yuki Nakamura"
 *
 * =============================================================
 * LEVEL 6 - DER ADMINISTRATOR-LOGIN
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Strings und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * Takeshi möchte sich an einem virtuellen
 * Java-Trainingssystem anmelden.
 *
 * Das fiktive Trainingspasswort lautet:
 *
 * Sushi1337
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
 * "Takeshi überprüft seinen Passwort-Post-it."
 *
 * Bei korrektem Passwort:
 *
 * ACCESS GRANTED!
 *
 * "Willkommen im Nippon Java Training Center."
 *
 * BONUS:
 *
 * Der Benutzer besitzt maximal drei Anmeldeversuche.
 *
 * Gebt nach jedem falschen Versuch aus,
 * wie viele Versuche noch vorhanden sind.
 *
 * Sind alle Versuche verbraucht:
 *
 * ACCOUNT LOCKED!
 *
 * "Bitte wenden Sie sich an die IT-Abteilung."
 * "Die IT-Abteilung befindet sich in der Mittagspause."
 *
 * =============================================================
 * LEVEL 7 - DAS BUDGET FÜR EINEN NEUEN DRUCKER
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Der Drucker der Personalabteilung ist seit 2007 defekt.
 *
 * Ein neuer Drucker kostet 50.000 Yen.
 *
 * Startbudget: 0 Yen
 *
 * Fragt den Benutzer wiederholt, wie viel Geld
 * die Geschäftsführung zur Verfügung stellt.
 *
 * Addiert jede gültige Zahlung zum Budget.
 *
 * Zahlungen müssen größer als 0 sein.
 *
 * Gebt nach jeder gültigen Zahlung aus:
 *
 * - Aktuelles Budget
 * - Noch benötigtes Geld (mindestens 0)
 *
 * Sobald mindestens 50.000 Yen vorhanden sind,
 * wird der Drucker gekauft.
 *
 * Zieht den Kaufpreis vom Budget ab.
 *
 * Beispiel:
 *
 * Budgetfreigabe: 20000
 * Aktuelles Budget: 20000 Yen
 * Fehlendes Budget: 30000 Yen
 *
 * Budgetfreigabe: 35000
 *
 * PRINTER PURCHASE SUCCESSFUL!
 *
 * Verbleibendes Budget: 5000 Yen
 *
 * Der neue Drucker:
 *
 * "Bitte Cyan nachfüllen."
 *
 * BONUS:
 *
 * Zählt, wie viele Budgetanfragen notwendig waren.
 *
 * =============================================================
 * LEVEL 8 - DIE MITARBEITERDATENBANK
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Mitarbeitern:
 *
 * Takeshi Tanaka
 * Yuki Nakamura
 * Hiroshi Sato
 * Akira Yamamoto
 * Kenji Suzuki
 * Professor Sushi Nakamoto
 *
 * Gebt sämtliche Mitarbeiter mithilfe einer for-Schleife aus.
 *
 * Beispiel:
 *
 * Mitarbeiter 1: Takeshi Tanaka
 * Mitarbeiter 2: Yuki Nakamura
 * Mitarbeiter 3: Hiroshi Sato
 * ...
 * Mitarbeiter 6: Professor Sushi Nakamoto
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jeden Mitarbeiter eine individuelle Meldung aus.
 *
 * Takeshi Tanaka:
 * "Hat sein Passwort vergessen."
 *
 * Yuki Nakamura:
 * "Hat sämtliche Bugs bereits behoben."
 *
 * Hiroshi Sato:
 * "Befindet sich in der Ramen-Abteilung."
 *
 * Akira Yamamoto:
 * "Hat Java mit JavaScript verwechselt."
 *
 * Kenji Suzuki:
 * "Hat das Meeting versehentlich für Sonntag geplant."
 *
 * Professor Sushi Nakamoto:
 * "Entwickelt Sushi-basierte künstliche Intelligenz."
 *
 * =============================================================
 * LEVEL 9 - DIE PERSONALABTEILUNG 2.0
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * Fragt den Benutzer, wie viele neue Mitarbeiter
 * registriert werden sollen.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt zwei String-Arrays mit dieser Größe:
 *
 * - Namen der Mitarbeiter
 * - Zugewiesene Abteilungen
 *
 * Fragt für jeden Mitarbeiter nach seinem Namen.
 *
 * Zeigt anschließend folgende Auswahl an:
 *
 * 1. IT-Abteilung
 * 2. Personalabteilung
 * 3. Buchhaltung
 * 4. Kantine
 * 5. Godzilla-Forschungsabteilung
 *
 * Ungültige Auswahlen müssen erneut abgefragt werden.
 *
 * Speichert den Namen und die Abteilung jeweils
 * am gleichen Index der beiden Arrays.
 *
 * Gebt am Ende sämtliche Mitarbeiter aus.
 *
 * Beispiel:
 *
 * ========================================
 *           EMPLOYEE DATABASE
 * ========================================
 *
 * Yuki Nakamura | IT-Abteilung
 * Hiroshi Sato  | Kantine
 * Godzilla      | Buchhaltung
 *
 * ========================================
 *
 * REGISTRATION COMPLETE!
 *
 * "Godzilla hat bereits eine Gehaltserhöhung beantragt."
 *
 * BONUS:
 *
 * Zählt, wie viele Mitarbeiter jeder Abteilung
 * zugewiesen wurden.
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: TAKESHI NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Takeshi ist nicht zu seinem Meeting erschienen.
 *
 * Die Personalabteilung möchte ihn in der
 * Mitarbeiterdatenbank suchen.
 *
 * Erstellt folgendes Array:
 *
 * Yuki Nakamura
 * Hiroshi Sato
 * Akira Yamamoto
 * Takeshi Tanaka
 * Kenji Suzuki
 * Godzilla
 *
 * Fragt den Benutzer, welcher Mitarbeiter gesucht werden soll.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchter Mitarbeiter: takeshi tanaka
 *
 * Mitarbeiter gefunden!
 * Name: Takeshi Tanaka
 * Array-Index: 3
 * Mitarbeiternummer: 4
 *
 * Wenn der Mitarbeiter nicht gefunden wurde:
 *
 * ERROR 404: Employee not found.
 *
 * "Bitte überprüfen Sie die Kantine."
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob der Mitarbeiter gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Mitarbeiter überprüft wurden.
 *
 * =============================================================
 * LEVEL 11 - DIE GROSSE SUSHI-STATISTIK
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Parallele Arrays und Berechnungen
 * Zeit: ca. 10-15 Minuten
 *
 * Die Kantine möchte wissen, welcher Mitarbeiter
 * beim virtuellen Sushi-Wettbewerb gewonnen hat.
 *
 * Erstellt zwei Arrays.
 *
 * Mitarbeiter:
 *
 * Takeshi
 * Yuki
 * Hiroshi
 * Akira
 * Godzilla
 *
 * Gesammelte Sushi-Punkte:
 *
 * 12, 8, 15, 5, 100
 *
 * Beide Arrays gehören zusammen.
 *
 * Der Mitarbeiter an Index 0 besitzt die Punktzahl
 * aus Index 0 des anderen Arrays.
 *
 * Gebt zunächst alle Mitarbeiter mit ihren Punkten aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamtanzahl aller Sushi-Punkte
 * - Durchschnittliche Punktzahl
 * - Höchste Punktzahl
 * - Niedrigste Punktzahl
 * - Name des Gewinners
 * - Name des Mitarbeiters mit den wenigsten Punkten
 *
 * Bei einem Gleichstand genügt jeweils der erste Mitarbeiter.
 *
 * Erwartetes Ergebnis:
 *
 * ========================================
 *             SUSHI REPORT
 * ========================================
 *
 * Teilnehmer: 5
 * Gesamtpunkte: 140
 * Durchschnitt: 28.0
 *
 * Gewinner: Godzilla
 * Punkte: 100
 *
 * Letzter Platz: Akira
 * Punkte: 5
 *
 * ========================================
 *
 * Hiroshi:
 * "Godzilla wurde nicht auf Cheating überprüft!"
 *
 * BONUS:
 *
 * Lasst den Benutzer die Punktzahlen selbst eingeben.
 *
 * Negative Werte müssen erneut abgefragt werden.
 *
 * =============================================================
 * LEVEL 12 - GODZILLA PASST NICHT INS ARRAY
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Die Mitarbeiterdatenbank besitzt sechs Plätze.
 *
 * Sämtliche Plätze sind bereits belegt:
 *
 * Takeshi Tanaka
 * Yuki Nakamura
 * Hiroshi Sato
 * Akira Yamamoto
 * Kenji Suzuki
 * Professor Sushi Nakamoto
 *
 * Plötzlich erscheint ein neuer Bewerber:
 *
 * Godzilla
 *
 * Berufserfahrung: mehrere Jahrzehnte
 * Gehaltsvorstellung: 500 Tonnen Sushi
 * Besondere Fähigkeiten: überzeugendes Auftreten
 *
 * Da Arrays eine feste Größe besitzen, kann Godzilla
 * nicht einfach angehängt werden.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert sämtliche bisherigen Mitarbeiter mithilfe
 * einer for-Schleife in das neue Array.
 *
 * Fügt Godzilla hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt alle Mitarbeiter und die neue Kapazität aus.
 *
 * Erwartetes Ergebnis:
 *
 * Alte Kapazität: 6
 * Neue Kapazität: 7
 *
 * Mitarbeiter 1: Takeshi Tanaka
 * Mitarbeiter 2: Yuki Nakamura
 * ...
 * Mitarbeiter 7: Godzilla
 *
 * MEMORY ALLOCATION SUCCESSFUL!
 *
 * "Die Personalabteilung benötigt einen größeren Bürostuhl."
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche Mitarbeiter
 * aufgenommen werden sollen.
 *
 * Erstellt ein entsprechend größeres Array und fragt
 * nach den Namen der neuen Mitarbeiter.
 *
 * =============================================================
 * LEVEL 13 - GODZILLA VS. DIE IT-ABTEILUNG
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Schleifen, Scanner, Bedingungen und Operatoren
 * Zeit: ca. 20-30 Minuten
 *
 * Entwickelt ein kleines rundenbasiertes Strategiespiel.
 *
 * Godzilla ist unzufrieden mit seinem Büroarbeitsplatz.
 *
 * Er hat kein WLAN, keinen ergonomischen Bürostuhl
 * und die Kantine hat kein Sushi mehr.
 *
 * Eure Aufgabe ist es, Godzillas Unzufriedenheit
 * auf 0 zu reduzieren, bevor euch die Ressourcen ausgehen.
 *
 * Das Spiel findet ausschließlich in einer fiktiven
 * Bürosimulation statt.
 *
 * -------------------------------------------------------------
 * CHARAKTERERSTELLUNG
 * -------------------------------------------------------------
 *
 * Fragt den Benutzer nach seinem Namen und seinem Beruf.
 *
 * 1. Java Developer
 * 2. Sushi-Meister
 * 3. Projektmanager
 *
 * JAVA DEVELOPER:
 *
 * Energiepunkte: 100
 * Budget: 5000 Yen
 * Problemlösungspunkte: 30
 * Ramen-Packungen: 3
 *
 * SUSHI-MEISTER:
 *
 * Energiepunkte: 120
 * Budget: 8000 Yen
 * Problemlösungspunkte: 20
 * Ramen-Packungen: 5
 *
 * PROJEKTMANAGER:
 *
 * Energiepunkte: 80
 * Budget: 15000 Yen
 * Problemlösungspunkte: 10
 * Ramen-Packungen: 2
 *
 * Speichert die maximalen Energiepunkte zusätzlich
 * in einer eigenen Variable.
 *
 * Ungültige Berufsauswahlen müssen erneut abgefragt werden.
 *
 * -------------------------------------------------------------
 * GODZILLA
 * -------------------------------------------------------------
 *
 * Unzufriedenheit: 150 Punkte
 *
 * -------------------------------------------------------------
 * SPIELMENÜ
 * -------------------------------------------------------------
 *
 * Solange der Spieler Energiepunkte besitzt,
 * Godzilla unzufrieden ist und der Spieler nicht
 * aufgegeben hat, erscheint folgendes Menü:
 *
 * ========================================
 *          GODZILLA OFFICE SIMULATOR
 * ========================================
 *
 * 1. Technisches Problem lösen
 * 2. Sushi bestellen
 * 3. Ramen essen
 * 4. Yuki um Hilfe bitten
 * 5. Meeting veranstalten
 * 6. Aktuellen Status anzeigen
 * 0. Kündigung einreichen
 *
 * ========================================
 *
 * OPTION 1 - TECHNISCHES PROBLEM LÖSEN
 *
 * Reduziert Godzillas Unzufriedenheit entsprechend
 * den Problemlösungspunkten des Spielers.
 *
 * Der Spieler verliert dabei 15 Energiepunkte.
 *
 * "Godzillas WLAN funktioniert wieder."
 *
 * -------------------------------------------------------------
 *
 * OPTION 2 - SUSHI BESTELLEN
 *
 * Eine Sushi-Lieferung kostet 2000 Yen.
 *
 * Wenn genügend Budget vorhanden ist:
 *
 * - Budget um 2000 Yen reduzieren
 * - Godzillas Unzufriedenheit um 40 Punkte reduzieren
 *
 * "Godzilla hat die Lieferung positiv bewertet."
 *
 * Bei zu wenig Budget erfolgt keine Aktion.
 *
 * -------------------------------------------------------------
 *
 * OPTION 3 - RAMEN ESSEN
 *
 * Wenn mindestens eine Ramen-Packung vorhanden ist
 * und der Spieler nicht die maximale Energie besitzt:
 *
 * - Energiepunkte um 30 erhöhen
 * - Ramen-Bestand um eins reduzieren
 *
 * Die maximalen Energiepunkte dürfen nicht
 * überschritten werden.
 *
 * Bei fehlenden Ramen oder voller Energie
 * erfolgt keine Aktion.
 *
 * -------------------------------------------------------------
 *
 * OPTION 4 - YUKI UM HILFE BITTEN
 *
 * Yuki kann pro Spiel genau einmal helfen.
 *
 * Beim ersten Aufruf:
 *
 * - Godzillas Unzufriedenheit um 60 Punkte reduzieren
 *
 * "Yuki hat sämtliche Support-Tickets geschlossen."
 *
 * Speichert mithilfe einer boolean-Variable,
 * dass Yuki bereits geholfen hat.
 *
 * Bei weiteren Aufrufen:
 *
 * ERROR: YukiUnavailableException
 *
 * "Yuki befindet sich bereits im nächsten Projekt."
 *
 * -------------------------------------------------------------
 *
 * OPTION 5 - MEETING VERANSTALTEN
 *
 * Der Spieler verliert zehn Energiepunkte.
 *
 * Godzillas Unzufriedenheit erhöht sich um zehn Punkte,
 * maximal jedoch auf 150.
 *
 * "Das Meeting hätte eine E-Mail sein können."
 *
 * -------------------------------------------------------------
 *
 * OPTION 6 - STATUS ANZEIGEN
 *
 * Gebt sämtliche aktuellen Spielwerte aus.
 *
 * Beispiel:
 *
 * ========================================
 *              OFFICE STATUS
 * ========================================
 *
 * Spieler: Takeshi Tanaka
 * Beruf: Java Developer
 * Energie: 85 / 100
 * Budget: 5000 Yen
 * Problemlösungspunkte: 30
 * Ramen: 3
 * Godzilla-Unzufriedenheit: 120
 * Yuki verfügbar: true
 *
 * ========================================
 *
 * Das Anzeigen des Status verändert keine Spielwerte.
 *
 * -------------------------------------------------------------
 *
 * OPTION 0 - KÜNDIGUNG EINREICHEN
 *
 * Beendet die Spielschleife.
 *
 * "Kündigung erfolgreich eingereicht."
 *
 * "Die Geschäftsführung sucht jetzt einen Praktikanten."
 *
 * -------------------------------------------------------------
 * SPIELENDE
 * -------------------------------------------------------------
 *
 * Wenn Godzillas Unzufriedenheit 0 erreicht:
 *
 * VICTORY!
 *
 * ACHIEVEMENT UNLOCKED: KAIJU CUSTOMER SUPPORT!
 *
 * "Godzilla hat eine Fünf-Sterne-Bewertung hinterlassen."
 *
 * Wenn der Spieler keine Energie mehr besitzt,
 * ohne Godzilla zufriedengestellt zu haben:
 *
 * GAME OVER!
 *
 * "Der Mitarbeiter wurde in die Kantine verschoben."
 *
 * Wenn der Spieler gekündigt hat:
 *
 * QUEST ABORTED!
 *
 * Energie, Budget, Ramen und Unzufriedenheit dürfen
 * niemals negativ werden.
 *
 * BONUS:
 *
 * Zählt zusätzlich:
 *
 * - Gelöste technische Probleme
 * - Bestellte Sushi-Lieferungen
 * - Verbrauchte Ramen-Packungen
 * - Veranstaltete Meetings
 * - Insgesamt ausgegebenes Geld
 *
 * Gebt am Ende eine vollständige Spielstatistik aus.
 *
 * =============================================================
 * LEVEL 14 - FINAL BOSS
 * NIPPON REACTOR OS: EMPLOYEE MANAGEMENT SYSTEM
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 60-120 Minuten oder länger
 *
 * Die Geschäftsführung benötigt eine neue Software
 * für die Verwaltung der Büroangestellten.
 *
 * Die bisherige Mitarbeiterdatenbank besteht aus:
 *
 * mitarbeiter_final_final_JAPAN_NEU_BACKUP_2003.xlsx
 *
 * Takeshi kennt das Passwort nicht mehr.
 * Hiroshi hat die Datei mit Ramen überschüttet.
 * Yuki besitzt das einzige funktionierende Backup.
 * Godzilla wurde versehentlich zum Geschäftsführer ernannt.
 *
 * Entwickelt ein vollständiges Personal- und
 * Ressourcenverwaltungssystem.
 *
 * -------------------------------------------------------------
 * STARTBEDINGUNGEN
 * -------------------------------------------------------------
 *
 * Mitarbeiterkapazität: 8
 * Registrierte Mitarbeiter: 5
 * Unternehmensbudget: 50000 Yen
 * Ramen-Bestand: 30
 * Vergangene Arbeitstage: 0
 * Abgeschlossene IT-Aufträge: 0
 * Insgesamt gelöste Support-Tickets: 0
 *
 * Erstellt folgende parallele Arrays:
 *
 * String-Array: Mitarbeiternamen
 * String-Array: Abteilungen
 * int-Array: Java-Kenntnisse
 * int-Array: Gelöste Support-Tickets
 *
 * Alle vier Arrays besitzen dieselbe Länge.
 *
 * Bereits registrierte Mitarbeiter:
 *
 * Name               Abteilung       Java   Tickets
 *
 * Takeshi Tanaka     IT                40      0
 * Yuki Nakamura      IT                95      0
 * Hiroshi Sato       Kantine           20      0
 * Akira Yamamoto     Personal          50      0
 * Kenji Suzuki       Buchhaltung       30      0
 *
 * ========================================
 *             NIPPON REACTOR OS
 * ========================================
 *
 *  1. Mitarbeiter anzeigen
 *  2. Mitarbeiter aufnehmen
 *  3. Mitarbeiter umbenennen
 *  4. Mitarbeiter suchen
 *  5. IT-Auftrag starten
 *  6. Mitarbeiter weiterbilden
 *  7. Ramen bestellen
 *  8. Büro erweitern
 *  9. Nächsten Arbeitstag starten
 * 10. Abteilungsstatistik anzeigen
 * 11. Unternehmensbericht anzeigen
 *  0. Programm beenden
 *
 * ========================================
 *
 * Das Menü soll so lange wiederholt werden,
 * bis der Benutzer die 0 eingibt.
 *
 * Sämtliche Werte müssen zwischen den einzelnen
 * Menüdurchläufen erhalten bleiben.
 *
 * -------------------------------------------------------------
 * OPTION 1 - MITARBEITER ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche registrierten Mitarbeiter aus.
 *
 * Beispiel:
 *
 * ID 1 | Takeshi Tanaka | IT | Java: 40 | Tickets: 0
 * ID 2 | Yuki Nakamura  | IT | Java: 95 | Tickets: 0
 * ID 3 | Hiroshi Sato   | Kantine | Java: 20 | Tickets: 0
 *
 * Freie Array-Plätze sollen nicht ausgegeben werden.
 *
 * -------------------------------------------------------------
 * OPTION 2 - MITARBEITER AUFNEHMEN
 * -------------------------------------------------------------
 *
 * Fragt nach folgenden Informationen:
 *
 * - Vollständiger Name
 * - Alter
 * - Java-Kenntnisse zwischen 0 und 100
 * - Hat die Bürosoftware-Schulung abgeschlossen? (boolean)
 * - Gewünschte Abteilung
 *
 * Erlaubte Abteilungen:
 *
 * IT
 * Personal
 * Buchhaltung
 * Kantine
 * Forschung
 *
 * Ein Mitarbeiter darf aufgenommen werden, wenn:
 *
 * - Der Name nicht leer ist.
 * - Der Name noch nicht vergeben wurde.
 * - Das Alter mindestens 18 beträgt.
 * - Die Java-Kenntnisse zwischen 0 und 100 liegen.
 * - Die Bürosoftware-Schulung abgeschlossen wurde.
 * - Die Abteilung gültig ist.
 * - Noch ein freier Platz im Array vorhanden ist.
 *
 * Überprüft mithilfe einer Schleife, ob der Name
 * bereits vergeben wurde.
 *
 * Groß- und Kleinschreibung spielen dabei keine Rolle.
 *
 * Speichert anschließend den Namen, die Abteilung
 * und die Java-Kenntnisse in den entsprechenden Arrays.
 *
 * Die Anzahl gelöster Tickets beginnt bei 0.
 *
 * Erhöht die Anzahl der registrierten Mitarbeiter.
 *
 * Alter und Schulungsstatus müssen nicht dauerhaft
 * gespeichert werden.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * NEW EMPLOYEE REGISTERED!
 *
 * Wenn Godzilla aufgenommen wird:
 *
 * "WARNUNG: Der Bürostuhl besitzt keine ausreichende Größe."
 *
 * -------------------------------------------------------------
 * OPTION 3 - MITARBEITER UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Mitarbeiter mit ihrer ID an.
 *
 * Fragt nach der ID und dem neuen Namen.
 *
 * Überprüft:
 *
 * - Existiert die ausgewählte ID?
 * - Ist der neue Name nicht leer?
 * - Ist der Name nicht bereits einem anderen
 *   Mitarbeiter zugeordnet?
 *
 * Überschreibt anschließend den bisherigen Namen.
 *
 * Beispiel:
 *
 * Hiroshi Sato
 *
 * wird zu:
 *
 * Professor Dr. Hiroshi Ramen Sato
 *
 * Abteilung, Java-Kenntnisse und Tickets
 * bleiben unverändert.
 *
 * -------------------------------------------------------------
 * OPTION 4 - MITARBEITER SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach dem Namen eines Mitarbeiters.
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
 * - Abteilung
 * - Java-Kenntnisse
 * - Gelöste Support-Tickets
 *
 * Wenn niemand gefunden wurde:
 *
 * ERROR 404: Employee not found.
 *
 * "Bitte überprüfen Sie den Sushi-Automaten."
 *
 * -------------------------------------------------------------
 * OPTION 5 - IT-AUFTRAG STARTEN
 * -------------------------------------------------------------
 *
 * Erstellt folgende virtuelle Büro-IT-Aufträge:
 *
 * ========================================
 *              SUPPORT TERMINAL
 * ========================================
 *
 * 1. Drucker neu verbinden
 *    Mindestkenntnisse: 10
 *    Belohnung: 500 Yen
 *    Ramen-Verbrauch: 1
 *    Gelöste Tickets: 1
 *
 * 2. Excel-Tabelle reparieren
 *    Mindestkenntnisse: 30
 *    Belohnung: 1500 Yen
 *    Ramen-Verbrauch: 2
 *    Gelöste Tickets: 3
 *
 * 3. Java-Anwendung debuggen
 *    Mindestkenntnisse: 50
 *    Belohnung: 3000 Yen
 *    Ramen-Verbrauch: 3
 *    Gelöste Tickets: 5
 *
 * 4. Kantinen-App entwickeln
 *    Mindestkenntnisse: 75
 *    Belohnung: 5000 Yen
 *    Ramen-Verbrauch: 5
 *    Gelöste Tickets: 10
 *
 * 5. Godzillas Buchhaltungssoftware entwickeln
 *    Mindestkenntnisse: 100
 *    Belohnung: 15000 Yen
 *    Ramen-Verbrauch: 10
 *    Gelöste Tickets: 25
 *
 * 0. Auftrag abbrechen
 *
 * ========================================
 *
 * Fragt den Benutzer:
 *
 * - Welcher Auftrag soll gestartet werden?
 * - Welcher Mitarbeiter soll ihn erledigen?
 *
 * Ein Auftrag ist nur erfolgreich, wenn:
 *
 * - Der Auftrag existiert.
 * - Der ausgewählte Mitarbeiter existiert.
 * - Die Java-Kenntnisse des Mitarbeiters ausreichen.
 * - Genügend Ramen vorhanden sind.
 *
 * Bei einem erfolgreichen Auftrag:
 *
 * - Belohnung zum Unternehmensbudget addieren
 * - Ramen-Bestand reduzieren
 * - Ticketanzahl des Mitarbeiters erhöhen
 * - Gesamte Anzahl gelöster Tickets erhöhen
 * - Abgeschlossene Aufträge um eins erhöhen
 *
 * Beispiel mit den Startwerten:
 *
 * Mitarbeiter: Yuki Nakamura
 * Auftrag: Kantinen-App entwickeln
 *
 * LOADING PROJECT...
 * CHECKING JAVA SKILLS...
 * COMPILING SOURCE CODE...
 *
 * BUILD SUCCESSFUL!
 *
 * Belohnung: 5000 Yen
 * Gelöste Tickets: 10
 * Verbrauchte Ramen: 5
 *
 * Neues Unternehmensbudget: 55000 Yen
 * Verbleibende Ramen: 25
 *
 * Bei einem fehlgeschlagenen Auftrag dürfen sich
 * keine Bestände oder Statistiken verändern.
 *
 * Aufträge dürfen wiederholt werden.
 * Jede Wiederholung gilt als neuer Auftrag.
 *
 * -------------------------------------------------------------
 * OPTION 6 - MITARBEITER WEITERBILDEN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Mitarbeiter mit ihren Java-Kenntnissen an.
 *
 * Fragt nach der ID des Mitarbeiters,
 * der weitergebildet werden soll.
 *
 * Eine Weiterbildung kostet 2000 Yen.
 *
 * Bei erfolgreicher Weiterbildung steigen die
 * Java-Kenntnisse um zehn Punkte.
 *
 * Die maximalen Java-Kenntnisse betragen 100.
 *
 * Voraussetzungen:
 *
 * - Der Mitarbeiter existiert.
 * - Mindestens 2000 Yen sind vorhanden.
 * - Die Java-Kenntnisse liegen unter 100.
 *
 * Bei erfolgreicher Weiterbildung:
 *
 * JAVA SKILL UPGRADE SUCCESSFUL!
 *
 * Bei maximalen Java-Kenntnissen:
 *
 * "ERROR: Dieser Mitarbeiter hat Java durchgespielt."
 *
 * -------------------------------------------------------------
 * OPTION 7 - RAMEN BESTELLEN
 * -------------------------------------------------------------
 *
 * Eine Packung Ramen kostet 500 Yen.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Die Anzahl muss größer als 0 sein.
 * Das Unternehmensbudget muss ausreichen.
 *
 * Bei erfolgreichem Kauf:
 *
 * - Unternehmensbudget reduzieren
 * - Ramen-Bestand erhöhen
 *
 * Beispiel:
 *
 * Gewünschte Packungen: 10
 * Gesamtkosten: 5000 Yen
 *
 * RAMEN DELIVERY SUCCESSFUL!
 *
 * Hiroshi:
 * "Die Zukunft des Unternehmens ist gesichert."
 *
 * -------------------------------------------------------------
 * OPTION 8 - BÜRO ERWEITERN
 * -------------------------------------------------------------
 *
 * Ein zusätzlicher Mitarbeiterplatz kostet 10000 Yen.
 *
 * Fragt den Benutzer, wie viele zusätzliche Plätze
 * benötigt werden.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Gesamtkosten.
 *
 * Wenn genügend Budget vorhanden ist:
 *
 * - Erstellt ein größeres String-Array für die Namen.
 * - Erstellt ein größeres String-Array für die Abteilungen.
 * - Erstellt ein größeres int-Array für die Java-Kenntnisse.
 * - Erstellt ein größeres int-Array für die Tickets.
 * - Kopiert sämtliche vorhandenen Informationen.
 * - Ersetzt die bisherigen Arrays.
 * - Zieht die Kosten vom Unternehmensbudget ab.
 *
 * Die Anzahl der registrierten Mitarbeiter verändert
 * sich durch die Erweiterung nicht.
 *
 * Sämtliche Mitarbeiter-Arrays müssen weiterhin
 * dieselbe Länge besitzen.
 *
 * OFFICE MEMORY ALLOCATION SUCCESSFUL!
 *
 * "Die Geschäftsführung hat einen weiteren Tisch genehmigt."
 *
 * -------------------------------------------------------------
 * OPTION 9 - NÄCHSTEN ARBEITSTAG STARTEN
 * -------------------------------------------------------------
 *
 * Jeder virtuelle Arbeitstag verbraucht Ressourcen.
 *
 * Pro Mitarbeiter wird eine Packung Ramen benötigt.
 *
 * Zusätzlich kostet jeder Arbeitstag 1000 Yen.
 *
 * Wenn keine Mitarbeiter registriert sind, kann
 * kein Arbeitstag gestartet werden.
 *
 * Überprüft, ob beide Bestände ausreichen.
 *
 * Wenn genügend Ressourcen vorhanden sind:
 *
 * - Ramen-Bestand reduzieren
 * - Unternehmensbudget reduzieren
 * - Anzahl der Arbeitstage um eins erhöhen
 *
 * Gebt mithilfe einer Schleife für jeden Mitarbeiter
 * eine individuelle Meldung aus.
 *
 * Takeshi Tanaka:
 * "Versucht sich anzumelden."
 *
 * Yuki Nakamura:
 * "Hat bereits sämtliche Aufgaben erledigt."
 *
 * Hiroshi Sato:
 * "Bereitet das Mittagessen vor."
 *
 * Akira Yamamoto:
 * "Hat ein Meeting über zukünftige Meetings geplant."
 *
 * Kenji Suzuki:
 * "Überprüft die Ramen-Ausgaben."
 *
 * Godzilla:
 * "Benötigt einen größeren Bildschirm."
 *
 * Für alle anderen Mitarbeiter genügt eine Standardmeldung.
 *
 * Beispiel mit den Startwerten:
 *
 * DAY 1 COMPLETED!
 *
 * Verbrauchte Ramen: 5
 * Verbleibende Ramen: 25
 * Verbleibendes Budget: 49000 Yen
 *
 * Wenn die Bestände nicht ausreichen, kann der
 * nächste Arbeitstag nicht gestartet werden.
 *
 * Sämtliche Werte bleiben in diesem Fall unverändert.
 *
 * Bei jedem fünften erfolgreich abgeschlossenen Arbeitstag:
 *
 * ACHIEVEMENT UNLOCKED: CORPORATE SAMURAI!
 *
 * Verwendet hierfür den Modulo-Operator.
 *
 * -------------------------------------------------------------
 * OPTION 10 - ABTEILUNGSSTATISTIK ANZEIGEN
 * -------------------------------------------------------------
 *
 * Erstellt ein String-Array mit den fünf Abteilungen:
 *
 * IT
 * Personal
 * Buchhaltung
 * Kantine
 * Forschung
 *
 * Zählt mithilfe von Schleifen, wie viele Mitarbeiter
 * jeder Abteilung angehören.
 *
 * Berechnet außerdem für jede Abteilung:
 *
 * - Anzahl der Mitarbeiter
 * - Durchschnittliche Java-Kenntnisse
 * - Insgesamt gelöste Support-Tickets
 *
 * Wenn eine Abteilung keine Mitarbeiter besitzt,
 * darf nicht durch 0 dividiert werden.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *            DEPARTMENT REPORT
 * ========================================
 *
 * IT:
 * Mitarbeiter: 2
 * Durchschnittliche Java-Kenntnisse: 67.5
 * Gelöste Tickets: 0
 *
 * Personal:
 * Mitarbeiter: 1
 * Durchschnittliche Java-Kenntnisse: 50.0
 * Gelöste Tickets: 0
 *
 * ...
 *
 * Forschung:
 * Mitarbeiter: 0
 * Keine Statistik verfügbar.
 *
 * ========================================
 *
 * Gebt zusätzlich aus, welche Abteilung die meisten
 * Mitarbeiter besitzt.
 *
 * Bei einem Gleichstand genügt die erste Abteilung.
 *
 * -------------------------------------------------------------
 * OPTION 11 - UNTERNEHMENSBERICHT ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Informationen aus.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *             COMPANY REPORT
 * ========================================
 *
 * Vergangene Arbeitstage: 0
 * Registrierte Mitarbeiter: 5
 * Mitarbeiterkapazität: 8
 * Freie Plätze: 3
 * Unternehmensbudget: 50000 Yen
 * Ramen-Bestand: 30
 * Abgeschlossene Aufträge: 0
 * Insgesamt gelöste Tickets: 0
 *
 * ========================================
 *
 * Berechnet zusätzlich:
 *
 * - Gesamte Java-Kenntnisse aller Mitarbeiter
 * - Durchschnittliche Java-Kenntnisse
 * - Mitarbeiter mit den höchsten Java-Kenntnissen
 * - Mitarbeiter mit den niedrigsten Java-Kenntnissen
 * - Mitarbeiter mit den meisten gelösten Tickets
 * - Anzahl der Mitarbeiter mit Java-Kenntnissen von 100
 *
 * Bei einem Gleichstand genügt jeweils der erste Mitarbeiter.
 *
 * Wenn keine Mitarbeiter registriert sind, darf
 * nicht durch 0 dividiert werden.
 *
 * Berechnet außerdem, wie viele vollständige Arbeitstage
 * mit den vorhandenen Ressourcen noch möglich wären.
 *
 * Berücksichtigt dabei sowohl den Ramen-Bestand
 * als auch das Unternehmensbudget.
 *
 * Der kleinere der beiden Werte entscheidet.
 *
 * Wenn keine Mitarbeiter registriert sind,
 * soll keine Arbeitstagberechnung durchgeführt werden.
 *
 * Bei weniger als 5000 Yen:
 *
 * "WARNUNG: Die Geschäftsführung entdeckt Sparmaßnahmen."
 *
 * Wenn nicht genügend Ramen für einen weiteren
 * Arbeitstag vorhanden sind:
 *
 * CRITICAL ERROR: RamenSupplyException
 *
 * Wenn keine freien Mitarbeiterplätze vorhanden sind:
 *
 * ERROR: EmployeeArrayFullException
 *
 * -------------------------------------------------------------
 * OPTION 0 - PROGRAMM BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet die Menüschleife.
 *
 * SHUTTING DOWN NIPPON REACTOR OS...
 * SAVING EMPLOYEE DATABASE...
 * BACKUP SUCCESSFUL...
 *
 * ERROR: Takeshi hat die Diskette falsch eingelegt.
 *
 * "Bitte wenden Sie sich an Ihren Systemadministrator."
 *
 * Systemadministrator: Godzilla
 *
 * =============================================================
 * BONUS 1 - DER SUSHI-AUTOMAT
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Produkten:
 *
 * Lachs-Nigiri
 * Thunfisch-Maki
 * Gurken-Maki
 * Ramen Premium Edition
 * Matcha-Tee
 * Magische Debugging-Gummiente
 *
 * Erstellt ein int-Array mit den Preisen:
 *
 * 500, 400, 300, 800, 200, 1500
 *
 * Erstellt ein weiteres int-Array mit den Lagerbeständen:
 *
 * 20, 15, 30, 10, 25, 5
 *
 * Ergänzt einen Menüpunkt für den Sushi-Automaten.
 *
 * Zeigt sämtliche Produkte mit Preis und Bestand an.
 *
 * Fragt den Benutzer:
 *
 * - Welches Produkt soll gekauft werden?
 * - Wie viele Einheiten sollen gekauft werden?
 *
 * Überprüft:
 *
 * - Existiert das Produkt?
 * - Ist die Menge größer als 0?
 * - Sind genügend Einheiten vorhanden?
 * - Reicht das Unternehmensbudget aus?
 *
 * Bei erfolgreichem Kauf:
 *
 * - Unternehmensbudget reduzieren
 * - Produktbestand reduzieren
 *
 * Die Produkte werden für diese Übung direkt ausgegeben
 * und verändern keine anderen Bestände.
 *
 * Wenn Thunfisch-Maki gekauft wird:
 *
 * "Günther beobachtet die Transaktion."
 *
 * =============================================================
 * BONUS 2 - GODZILLAS BÜROBEDARF
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Gegenständen:
 *
 * Bürostuhl XXL
 * Mechanische Tastatur XXL
 * Monitor mit 800 Zoll
 * Sushi-Automat
 * WLAN-Router
 * Quietscheente
 *
 * Erstellt ein boolean-Array mit derselben Länge.
 *
 * true  = Gegenstand wurde geliefert
 * false = Gegenstand fehlt noch
 *
 * Zu Beginn wurde noch kein Gegenstand geliefert.
 *
 * Ergänzt einen Menüpunkt zur Büroausstattung.
 *
 * Zeigt sämtliche Gegenstände mit ihrem Status an.
 *
 * Fragt, welcher Gegenstand geliefert werden soll.
 *
 * Überprüft die Auswahl.
 *
 * Ein Gegenstand darf nur einmal geliefert werden.
 *
 * Gebt anschließend aus:
 *
 * - Anzahl gelieferter Gegenstände
 * - Anzahl fehlender Gegenstände
 * - Namen aller fehlenden Gegenstände
 *
 * Wenn sämtliche Gegenstände geliefert wurden:
 *
 * ACHIEVEMENT UNLOCKED: GODZILLA HOME OFFICE!
 *
 * =============================================================
 * BONUS 3 - DAS GROSSE JAVA-QUIZ
 * =============================================================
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
 * 8. Wie heißt unsere Klasse für Benutzereingaben?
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
 * Gebt am Ende die erreichte Punktzahl aus.
 *
 * 8 Punkte:
 * "Legendary Java Samurai"
 *
 * 6 - 7 Punkte:
 * "Senior Sushi Developer"
 *
 * 4 - 5 Punkte:
 * "Junior Debugging Ninja"
 *
 * 2 - 3 Punkte:
 * "Professional Copy-Paste Engineer"
 *
 * 1 Punkt:
 * "Hat Java erfolgreich installiert"
 *
 * 0 Punkte:
 * "Beförderung in die Geschäftsführung"
 *
 * =============================================================
 * BONUS 4 - EIN MITARBEITER KÜNDIGT
 * =============================================================
 *
 * Ergänzt einen Menüpunkt, über den ein Mitarbeiter
 * aus der Datenbank entfernt werden kann.
 *
 * Fragt nach der ID des Mitarbeiters.
 *
 * Überprüft, ob die ID gültig ist.
 *
 * Verschiebt anschließend alle nachfolgenden
 * Array-Elemente um einen Platz nach links.
 *
 * Setzt den letzten zuvor belegten Platz zurück:
 *
 * Name: null
 * Abteilung: null
 * Java-Kenntnisse: 0
 * Gelöste Tickets: 0
 *
 * Reduziert die Anzahl der registrierten Mitarbeiter.
 *
 * Achtet darauf, dass sämtliche parallelen Arrays
 * gemeinsam verschoben werden.
 *
 * Die historische Gesamtanzahl gelöster Tickets
 * bleibt erhalten.
 *
 * Die Statistik der aktuell registrierten Mitarbeiter
 * muss jedoch neu berechnet werden.
 *
 * EMPLOYEE SUCCESSFULLY UNINSTALLED!
 *
 * "Die Kündigung wurde als neues Support-Ticket erfasst."
 *
 * =============================================================
 * BONUS 5 - DER MEETING-SIMULATOR
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Meeting-Themen:
 *
 * Warum funktioniert der Drucker nicht?
 * Planung zukünftiger Meetings
 * Optimierung der Ramen-Beschaffung
 * Einführung von künstlicher Intelligenz
 * Godzillas Gehaltsverhandlung
 * Warum benötigt die IT-Abteilung ein Budget?
 *
 * Fragt den Benutzer, wie viele Meetings stattfinden sollen.
 *
 * Die Anzahl muss zwischen 1 und der Länge
 * des Arrays liegen.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Gebt anschließend die entsprechende Anzahl
 * an Meeting-Themen mithilfe einer Schleife aus.
 *
 * Jedes Meeting dauert 60 virtuelle Minuten.
 *
 * Berechnet:
 *
 * - Gesamte Meeting-Zeit
 * - Gesamte Meeting-Zeit in Stunden
 *
 * BONUS:
 *
 * Ein Meeting kostet das Unternehmen 2000 Yen.
 *
 * Überprüft vor Beginn, ob das Budget für alle
 * ausgewählten Meetings ausreicht.
 *
 * Bei ausreichendem Budget werden die Kosten abgezogen.
 *
 * Andernfalls finden keine Meetings statt.
 *
 * "Die Produktivität wurde erfolgreich reduziert."
 *
 * =============================================================
 * BONUS 6 - DER SUPPORT-TICKET-AUTOMAT
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Tickets:
 *
 * Drucker funktioniert nicht
 * Passwort vergessen
 * Maus nicht angeschlossen
 * Excel-Datei verschwunden
 * Java kompiliert nicht
 * Godzilla hat die Tastatur gegessen
 *
 * Erstellt ein boolean-Array für den Bearbeitungsstatus.
 *
 * true  = Ticket wurde gelöst
 * false = Ticket ist noch offen
 *
 * Ergänzt ein Untermenü:
 *
 * 1. Alle Tickets anzeigen
 * 2. Offene Tickets anzeigen
 * 3. Ticket schließen
 * 4. Ticket erneut öffnen
 * 5. Ticketstatistik anzeigen
 * 0. Zurück zum Hauptmenü
 *
 * Das Untermenü soll ebenfalls wiederholt werden.
 *
 * Beim Schließen eines bereits geschlossenen Tickets
 * soll eine Fehlermeldung erscheinen.
 *
 * Beim Öffnen eines bereits offenen Tickets
 * soll ebenfalls eine Fehlermeldung erscheinen.
 *
 * Berechnet in der Statistik:
 *
 * - Anzahl aller Tickets
 * - Anzahl offener Tickets
 * - Anzahl geschlossener Tickets
 * - Prozentualer Anteil geschlossener Tickets
 *
 * Diese Ticketliste ist unabhängig von den
 * IT-Aufträgen des Hauptprogramms.
 *
 * Wenn sämtliche Tickets geschlossen wurden:
 *
 * ACHIEVEMENT UNLOCKED: IMPOSSIBLE IT DEPARTMENT!
 *
 * "Takeshi hat bereits ein neues Ticket erstellt."
 *
 * =============================================================
 * BONUS 7 - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt beim Anzeigen des Unternehmensberichts
 * folgende Erfolge:
 *
 * Mindestens zehn abgeschlossene IT-Aufträge:
 *
 * ACHIEVEMENT: Professional Debugging Samurai
 *
 * Mindestens zehn registrierte Mitarbeiter:
 *
 * ACHIEVEMENT: Office Expansion Pack
 *
 * Mindestens 100 Packungen Ramen:
 *
 * ACHIEVEMENT: Ramen Infrastructure Engineer
 *
 * Mindestens 100000 Yen:
 *
 * ACHIEVEMENT: Corporate Capitalist
 *
 * Mindestens 20 abgeschlossene Arbeitstage:
 *
 * ACHIEVEMENT: Office Survivor
 *
 * Mindestens drei Mitarbeiter mit Java-Kenntnissen von 100:
 *
 * ACHIEVEMENT: Order of the Java Samurai
 *
 * Mindestens 100 gelöste Support-Tickets:
 *
 * ACHIEVEMENT: Legendary IT Support
 *
 * Kein Budget und keine Ramen:
 *
 * ACHIEVEMENT: Management Successfully Implemented
 *
 * =============================================================
 * BONUS 8 - DAS GROSSE SOFTWARE-UPDATE
 * =============================================================
 *
 * Ergänzt einen Menüpunkt:
 *
 * "Nippon Office OS 2.0 installieren"
 *
 * Das Update der fiktiven Bürosoftware ist nur möglich, wenn:
 *
 * - Mindestens zehn Mitarbeiter registriert sind.
 * - Mindestens 20 Arbeitstage abgeschlossen wurden.
 * - Mindestens zehn IT-Aufträge abgeschlossen wurden.
 * - Mindestens 100 Support-Tickets gelöst wurden.
 * - Mindestens drei Mitarbeiter Java-Kenntnisse von 100 besitzen.
 * - Mindestens 30000 Yen vorhanden sind.
 * - Das Update noch nicht installiert wurde.
 *
 * Wenn eine Voraussetzung nicht erfüllt ist,
 * gebt eine entsprechende Fehlermeldung aus.
 *
 * Bei erfolgreichem Update:
 *
 * - 30000 Yen vom Budget abziehen
 * - Eine boolean-Variable auf true setzen,
 *   die speichert, dass das Update installiert wurde
 *
 * Das Update darf nur einmal erfolgreich installiert werden.
 *
 * Erstellt ein String-Array mit folgenden Systemmeldungen:
 *
 * INITIALIZING OFFICE UPDATE...
 * CHECKING JAVA VERSION...
 * INSTALLING RAMEN DRIVER...
 * UPDATING SUSHI DATABASE...
 * REMOVING INTERNET EXPLORER...
 * INSTALLING GODZILLA COMPATIBILITY PATCH...
 * COMPILING SOURCE CODE...
 * BUILD SUCCESSFUL!
 *
 * Gebt sämtliche Meldungen mithilfe einer Schleife aus.
 *
 * OPTIONAL:
 *
 * Verwendet Thread.sleep(1000) und try-catch,
 * damit zwischen den Meldungen ungefähr
 * eine Sekunde vergeht.
 *
 * Bei einer Unterbrechung wird nur die Animation
 * abgebrochen. Der gespeicherte Update-Erfolg bleibt erhalten.
 *
 * Nach vollständiger Animation:
 *
 * ========================================
 *             UPDATE COMPLETE
 * ========================================
 *
 * NIPPON OFFICE OS 2.0 SUCCESSFULLY INSTALLED!
 *
 * Takeshi kann sich endlich anmelden.
 * Yuki hat endlich Feierabend.
 * Hiroshi erhält einen neuen Ramen-Automaten.
 * Godzilla bekommt einen ergonomischen Bürostuhl.
 *
 * Der Drucker verlangt weiterhin Cyan.
 *
 * ========================================
 *
 * =============================================================
 * BONUS 9 - SECRET ENDING
 * =============================================================
 *
 * Voraussetzung: BONUS 8 wurde umgesetzt.
 *
 * Wenn folgende Bedingungen gleichzeitig erfüllt sind:
 *
 * - Nippon Office OS 2.0 wurde installiert.
 * - Godzilla ist registrierter Mitarbeiter.
 * - Günther ist registrierter Mitarbeiter.
 * - Mindestens 200000 Yen sind vorhanden.
 * - Mindestens 200 Packungen Ramen sind vorhanden.
 *
 * Erscheint beim Unternehmensbericht folgende Meldung:
 *
 * ========================================
 *           SECRET ENDING UNLOCKED
 * ========================================
 *
 * Godzilla wurde zum Geschäftsführer ernannt.
 *
 * Günther hat sämtliche Unternehmensanteile erworben.
 *
 * Takeshi wurde zum persönlichen Assistenten
 * von Günther befördert.
 *
 * Yuki gründet ein eigenes Softwareunternehmen.
 *
 * Hiroshi eröffnet eine internationale Ramen-Kette.
 *
 * Die bisherige Bürosoftware wurde ersetzt durch:
 *
 * CATZILLA OS 1.0
 *
 * Sämtliche Meetings wurden abgeschafft.
 *
 * Die Unternehmenswährung wurde auf
 * Thunfischdosen umgestellt.
 *
 * Günther:
 *
 * "Japan war erst der Anfang."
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
 * - Künstliche Intelligenz
 * - Quantencomputer
 * - Japanischkenntnisse
 * - Administratorrechte von Godzilla
 * - 30 Jahre Berufserfahrung in der IT
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * die erwarteten Datentypen eingibt.
 *
 * Achtet auf die nextLine()-Falle nach Zahleneingaben
 * und boolean-Eingaben.
 *
 * Schließt euren Scanner am Ende des Programms.
 *
 * Sämtliche Preise, Punktzahlen, Verbrauchswerte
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
 * Hiroshi:
 *
 * while (true) {
 *     System.out.println("Ramen!");
 * }
 *
 * Yuki:
 *
 * "HIROSHI! WO IST DIE ABBRUCHBEDINGUNG?"
 *
 * Hiroshi:
 *
 * "Welche Abbruchbedingung?"
 *
 * =============================================================
 *
 * Die vier größten Feinde der japanischen IT-Abteilung:
 *
 * 1. NullPointerException
 * 2. ArrayIndexOutOfBoundsException
 * 3. Endlosschleifen
 * 4. Drucker
 *
 * =============================================================
 */
}
