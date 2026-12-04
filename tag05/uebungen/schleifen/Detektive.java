package tag05.uebungen.schleifen;

import java.util.Scanner;

public class Detektive {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
         * =====================================================
         *       DETECTIVE AGENCY 404 – THE MISSING SEMICOLON
         *                  CSI: JAVA EDITION
         * =====================================================
         *
         * Bearbeitungszeit: 45 Minuten
         *
         * Es ist eine regnerische Nacht in London.
         *
         * Um Punkt Mitternacht wurde das wertvollste Artefakt
         * des britischen Informatikmuseums gestohlen:
         *
         * DAS GOLDENE SEMIKOLON
         *
         * Seit seinem Verschwinden funktionieren weltweit
         * zahlreiche Java-Programme nicht mehr.
         *
         * Die Polizei steht vor einem Rätsel.
         * Scotland Yard hat bereits versucht, den Computer
         * aus- und wieder einzuschalten.
         *
         * Ohne Erfolg.
         *
         * Deshalb wurde die Detektei 404 beauftragt.
         *
         * Dein Ermittlerteam:
         *
         * Sherlock Holmes:
         * Hochintelligent, aber unerträglich arrogant.
         *
         * Dr. Watson:
         * Schreibt sämtliche Dokumentationen.
         *
         * Günther:
         * Polizeikater, Abteilung organisierte Futterkriminalität.
         *
         * Seine bisherigen Ermittlungserfolge:
         *
         * - 47 verschwundene Thunfischdosen gefunden.
         * - Alle 47 anschließend selbst gegessen.
         * - Ermittlungen gegen sich selbst eingestellt.
         *
         * Deine Mission:
         *
         * Sammle Hinweise, untersuche Verdächtige und löse
         * den größten Kriminalfall der Java-Geschichte.
         *
         * ELEMENTAR, MEIN LIEBER SCANNER!
         */


        // =====================================================
        // LEVEL 1 – CSI: CRIME SCENE INITIALIZATION
        // Schwierigkeit: ★☆☆☆☆ | 3 Minuten
        // =====================================================

        System.out.println("\n=== EINSATZBEGINN ===");

        /*
         * Das mobile Ermittlerterminal wird gestartet.
         *
         * Sherlock hat darauf bestanden, dass der Start
         * besonders dramatisch aussieht.
         *
         * Watson hätte lieber eine schnellere SSD gekauft.
         *
         * Aufgaben:
         *
         * 1. Erstelle eine while-Schleife.
         * 2. Zähle von 5 bis 1 herunter.
         * 3. Gib anschließend eine Startmeldung aus.
         *
         * Erwartete Ausgabe:
         *
         * Ermittlungen beginnen in: 5
         * Ermittlungen beginnen in: 4
         * Ermittlungen beginnen in: 3
         * Ermittlungen beginnen in: 2
         * Ermittlungen beginnen in: 1
         *
         * DETECTIVE MODE ACTIVATED!
         *
         * Lade Fingerabdruckdatenbank ...
         * Lade kriminalistische Fachkenntnisse ...
         * Lade dramatische Hintergrundmusik ...
         *
         * Lade Günthers Motivation ...
         *
         * ERROR: MOTIVATION NOT FOUND
         *
         * Günther schläft auf der Beweismittelkiste.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 2 – DIE GEHEIME ERMITTLUNGSAKTE
        // Schwierigkeit: ★★☆☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== ZUGANG ZUR FALLAKTE ===");

        /*
         * Die Ermittlungsakte wurde verschlüsselt.
         *
         * Der zuständige Polizeibeamte hat den Zugangscode
         * auf einen Zettel geschrieben.
         *
         * Der Zettel klebt direkt am Monitor.
         *
         * Der korrekte Zugangscode lautet 221.
         *
         * Sherlock-Holmes-Fans wissen natürlich, warum.
         *
         * Aufgaben:
         *
         * 1. Frage den Benutzer nach dem Zugangscode.
         * 2. Verwende eine do-while-Schleife.
         * 3. Wiederhole die Abfrage bei falschem Code.
         * 4. Zähle die Anzahl der benötigten Versuche.
         * 5. Gib bei erfolgreicher Eingabe die Versuche aus.
         * 6. Bei mehr als 3 Versuchen erscheint eine Warnung.
         *
         * Beispiel:
         *
         * Zugangscode: 1234
         * ACCESS DENIED!
         *
         * Zugangscode: 007
         * Falsche Abteilung, Mr. Bond.
         *
         * Zugangscode: 221
         * FALLAKTE GEÖFFNET!
         *
         * Benötigte Versuche: 3
         *
         * Warnung bei mehr als 3 Versuchen:
         *
         * Sherlock: Faszinierend.
         * Sherlock: Du kannst nicht einmal einen Zettel lesen.
         *
         * Watson dokumentiert die peinliche Situation.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 3 – THE USUAL SUSPECTS
        // Schwierigkeit: ★★☆☆☆ | 7 Minuten
        // =====================================================

        System.out.println("\n=== VERDÄCHTIGENDATENBANK ===");

        /*
         * Mehrere Personen wurden in der Nähe des Museums
         * beobachtet.
         *
         * Die Polizei benötigt eine digitale Übersicht.
         *
         * Die bisherige Datenbank bestand aus Haftnotizen.
         * Günther hat sämtliche Haftnotizen vom Tisch geworfen.
         *
         * Aufgaben:
         *
         * 1. Frage nach der Anzahl der Verdächtigen.
         * 2. Erlaube ausschließlich Werte zwischen 1 und 15.
         * 3. Wiederhole die Abfrage bei ungültiger Anzahl.
         * 4. Erstelle ein String-Array für die Namen.
         * 5. Erstelle ein zweites String-Array für die Alibis.
         * 6. Befülle beide Arrays mit einer for-Schleife.
         * 7. Gib alle Verdächtigen mit ihren Alibis aus.
         *
         * Erlaubte Alibistatus:
         *
         * Bestaetigt
         * Unklar
         * Widerlegt
         *
         * Ungültige Angaben müssen erneut eingegeben werden.
         * Ignoriere dabei Groß- und Kleinschreibung.
         *
         * Beispiel:
         *
         * Anzahl der Verdächtigen: 6
         *
         * Verdächtiger 1: Moriarty
         * Alibi: Widerlegt
         *
         * Verdächtiger 2: Dr. Watson
         * Alibi: Bestaetigt
         *
         * Verdächtiger 3: Butler James
         * Alibi: Unklar
         *
         * Verdächtiger 4: Günther
         * Alibi: Widerlegt
         *
         * Verdächtiger 5: Professor Byte
         * Alibi: Unklar
         *
         * Verdächtiger 6: Inspector Lestrade
         * Alibi: Bestaetigt
         *
         * === VERDÄCHTIGENLISTE ===
         *
         * Moriarty - Widerlegt
         * Dr. Watson - Bestaetigt
         * Butler James - Unklar
         * Günther - Widerlegt
         * Professor Byte - Unklar
         * Inspector Lestrade - Bestaetigt
         *
         * DATENBANK ERFOLGREICH ERSTELLT!
         *
         * Günthers ursprüngliches Alibi:
         *
         * "Ich habe geschlafen."
         *
         * Gegenfrage:
         *
         * "Wo?"
         *
         * Günther:
         *
         * "Überall."
         *
         * Tipp:
         * Beide Arrays verwenden denselben Index.
         * Denke an den Zeilenumbruch nach nextInt().
         *
         * WICHTIG:
         * Beide Arrays werden in späteren Leveln benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 4 – AUF DER SPUR DES MASTERMIND
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== FAHNDUNGSABGLEICH ===");

        /*
         * Sherlock vermutet, dass sein Erzfeind Moriarty
         * etwas mit dem verschwundenen Semikolon zu tun hat.
         *
         * Watson vermutet, dass Sherlock grundsätzlich
         * immer Moriarty verdächtigt.
         *
         * Aufgaben:
         *
         * 1. Durchsuche das Namensarray aus Level 3.
         * 2. Gib jeden überprüften Namen aus.
         * 3. Suche nach "Moriarty".
         * 4. Ignoriere Groß- und Kleinschreibung.
         * 5. Gib bei einem Treffer auch den Alibistatus aus.
         * 6. Beende die Suche sofort mit break.
         * 7. Speichere den Treffer in einer boolean-Variable.
         * 8. Gib eine Meldung aus, falls Moriarty nicht
         *    in der Verdächtigenliste gefunden wurde.
         *
         * Beispiel:
         *
         * Überprüfe: Dr. Watson
         * Überprüfe: Butler James
         * Überprüfe: Moriarty
         *
         * !!! FAHNDUNGSTREFFER !!!
         *
         * Name: Moriarty
         * Alibi: Widerlegt
         *
         * Sherlock: Ich wusste es!
         *
         * Watson: Du hast noch überhaupt keine Beweise.
         *
         * Sherlock: Details, Watson. Details.
         *
         * Falls Moriarty nicht gefunden wurde:
         *
         * MORIARTY_NOT_FOUND_EXCEPTION
         *
         * Weitere Ermittlungen erforderlich.
         *
         * Günther empfiehlt, zunächst die Küche zu durchsuchen.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 5 – SUSPICION CALCULATOR 9000
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== VERDACHTSANALYSE ===");

        /*
         * Sherlock hat ein mathematisches System entwickelt,
         * um die Verdächtigen zu priorisieren.
         *
         * Watson nennt es wissenschaftlich fragwürdig.
         * Sherlock nennt es künstliche Intelligenz.
         *
         * Folgende fiktive Verdachtspunkte gelten:
         *
         * Bestaetigtes Alibi:  0 Punkte
         * Unklares Alibi:     20 Punkte
         * Widerlegtes Alibi:  40 Punkte
         *
         * Sonderregeln:
         *
         * Moriarty erhält 30 zusätzliche Verdachtspunkte.
         *
         * Günther erhält 50 zusätzliche Verdachtspunkte,
         * weil er auf sämtlichen Überwachungsvideos
         * verdächtig zufrieden aussieht.
         *
         * Personen mit bestätigtem Alibi werden vollständig
         * übersprungen. Diese Regel hat Vorrang.
         *
         *
         * AUFGABEN:
         *
         * 1. Durchlaufe beide Arrays mit einer for-Schleife.
         * 2. Überspringe bestätigte Alibis mit continue.
         * 3. Berechne die Verdachtspunkte jeder übrigen Person.
         * 4. Berücksichtige die Sonderregeln.
         * 5. Ignoriere Groß- und Kleinschreibung.
         * 6. Berechne die Summe aller Verdachtspunkte.
         * 7. Zähle die weiterhin verdächtigen Personen.
         * 8. Zähle die entlasteten Personen.
         * 9. Ermittle die Person mit dem höchsten Punktestand.
         *
         * Bei einem Gleichstand gewinnt der erste Eintrag.
         *
         * Falls alle Personen entlastet wurden, existiert
         * kein Hauptverdächtiger.
         *
         *
         * BEISPIELAUSGABE:
         *
         * Moriarty: 70 Verdachtspunkte
         * Dr. Watson wird übersprungen.
         * Butler James: 20 Verdachtspunkte
         * Günther: 90 Verdachtspunkte
         * Professor Byte: 20 Verdachtspunkte
         * Inspector Lestrade wird übersprungen.
         *
         * Weiterhin verdächtig: 4
         * Entlastete Personen: 2
         * Gesamtverdacht: 200 Punkte
         *
         * Hauptverdächtiger: Günther
         * Verdachtspunkte: 90
         *
         * Günther: Ich möchte meinen Anwalt sprechen.
         *
         * Sherlock: Du bist eine Katze.
         *
         * Günther: Dann meinen Tierarzt.
         *
         * ACHTUNG:
         * Verdachtspunkte sind keine Schuldbeweise.
         * Die tatsächliche Auflösung erfolgt in Level 7.
         *
         * WICHTIG:
         * Speichere den Hauptverdächtigen und die Anzahl
         * der weiterhin verdächtigen Personen.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 6 – ERMITTLUNGEN GEGEN DIE ZEIT
        // Schwierigkeit: ★★★★☆ | 8 Minuten
        // =====================================================

        System.out.println("\n=== DETECTIVE SURVIVAL SIMULATOR ===");

        /*
         * Die Ermittlungen laufen auf Hochtouren.
         *
         * Sherlock weigert sich zu schlafen.
         * Watson schreibt seit Stunden Berichte.
         * Günther hat bereits vier Mittagsschläfchen gemacht.
         *
         * Das Ermittlerteam startet mit:
         *
         * Konzentration: 100 Punkte
         * Budget:        150 Euro
         * Hinweise:        0
         *
         * Jede Ermittlungsstunde kostet:
         *
         * - 5 Konzentrationspunkte
         * - 3 Euro pro weiterhin verdächtiger Person
         *
         * Außerdem wird pro erfolgreicher Stunde
         * ein neuer Hinweis gesammelt.
         *
         *
         * ZUSÄTZLICHE EREIGNISSE:
         *
         * Jede zweite Stunde:
         *
         * Sherlock findet einen zusätzlichen Hinweis.
         *
         * Jede dritte Stunde:
         *
         * Watson kauft Kaffee für das gesamte Team.
         *
         * Kosten: 5 Euro
         * Konzentration: +15 Punkte
         *
         * Jede fünfte Stunde:
         *
         * Günther bestellt Thunfisch auf Firmenkosten.
         *
         * Zusätzliche Kosten: 10 Euro
         *
         * Mehrere Ereignisse können gleichzeitig auftreten.
         *
         *
         * AUFGABEN:
         *
         * 1. Erstelle Variablen für Konzentration, Budget
         *    und gesammelte Hinweise.
         * 2. Frage nach der Anzahl der Ermittlungsstunden.
         * 3. Erlaube ausschließlich Werte zwischen 1 und 48.
         * 4. Verwende eine for-Schleife.
         * 5. Berechne die vollständigen Kosten jeder Stunde.
         * 6. Prüfe VOR dem Bezahlen, ob genügend Budget da ist.
         * 7. Ziehe bei ausreichendem Budget die Kosten ab.
         * 8. Berücksichtige zuerst den möglichen Kaffee.
         * 9. Begrenze die Konzentration auf maximal 100.
         * 10. Ziehe die 5 Konzentrationspunkte ab.
         * 11. Sammle die Hinweise der erfolgreichen Stunde.
         * 12. Gib nach jeder Stunde alle drei Werte aus.
         * 13. Zähle die erfolgreich absolvierten Stunden.
         * 14. Beende die Ermittlungen mit break, wenn
         *     das Budget nicht ausreicht oder die
         *     Konzentration 0 erreicht.
         *
         * Eine Stunde mit 0 Konzentration gilt nicht
         * als erfolgreich und liefert keine Hinweise.
         *
         * Budget und Konzentration dürfen niemals
         * negativ werden.
         *
         * Tipp:
         * Verwende den Modulo-Operator (%).
         *
         *
         * BEISPIEL BEI 4 VERDÄCHTIGEN:
         *
         * Grundkosten pro Stunde: 12 Euro
         *
         * Stunde 1
         * Konzentration: 95
         * Budget: 138 Euro
         * Hinweise: 1
         *
         * Stunde 2
         * Sherlock findet einen zusätzlichen Hinweis!
         * Konzentration: 90
         * Budget: 126 Euro
         * Hinweise: 3
         *
         * Stunde 3
         * KAFFEE-POWER ACTIVATED!
         * Konzentration: 95
         * Budget: 109 Euro
         * Hinweise: 4
         *
         * Stunde 4
         * Konzentration: 90
         * Budget: 97 Euro
         * Hinweise: 6
         *
         * Stunde 5
         * Günther hat Thunfisch bestellt!
         * Konzentration: 85
         * Budget: 75 Euro
         * Hinweise: 7
         *
         * ... usw.
         *
         * Falls das Budget nicht ausreicht:
         *
         * INSUFFICIENT_FUNDS_EXCEPTION
         *
         * Sherlock muss erstmals eine Steuererklärung machen.
         *
         * Falls die Konzentration 0 erreicht:
         *
         * BRAIN_NOT_RESPONDING
         *
         * Watson empfiehlt acht Stunden Schlaf.
         * Sherlock empfiehlt einen Espresso.
         *
         *
         * === ABSCHLIESSENDER ERMITTLUNGSBERICHT ===
         *
         * Erfolgreiche Ermittlungsstunden: ...
         * Verbleibendes Budget: ...
         * Verbleibende Konzentration: ...
         * Gesammelte Hinweise: ...
         *
         * WICHTIG:
         * Diese Werte werden in Level 7 benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 7 – FINAL CASE: MURDER ON THE JAVA EXPRESS
        // Schwierigkeit: ★★★★★ | 12 Minuten
        // =====================================================

        System.out.println("\n=== TATORTUNTERSUCHUNG ===");

        /*
         * Sherlock hat herausgefunden, dass das Semikolon
         * möglicherweise in einer alten Villa versteckt wurde.
         *
         * Die Villa gehört einem ehemaligen Java-Entwickler,
         * der inzwischen ausschließlich Python programmiert.
         *
         * Sherlock hält das bereits für verdächtig.
         *
         * Die Villa besteht aus 5 Stockwerken
         * mit jeweils 5 Räumen.
         *
         * Insgesamt gibt es 25 Räume.
         *
         * Jeder Raum muss systematisch untersucht werden.
         *
         *
         * TATORTKARTE:
         *
         * Stockwerk 1, Raum 2:
         * Fingerabdruck von Moriarty
         *
         * Stockwerk 1, Raum 4:
         * Leere Thunfischdose
         *
         * Stockwerk 2, Raum 1:
         * Überwachungsvideo von Günther
         *
         * Stockwerk 2, Raum 3:
         * Falscher Hinweis
         *
         * Stockwerk 3, Raum 2:
         * Fingerabdruck von Günther
         *
         * Stockwerk 3, Raum 5:
         * Überwachungsvideo von Moriarty
         *
         * Stockwerk 4, Raum 1:
         * Falscher Hinweis
         *
         * Stockwerk 4, Raum 4:
         * Geheimes Notizbuch von Moriarty
         *
         * Stockwerk 5, Raum 2:
         * Günthers private Toilette
         *
         * Stockwerk 5, Raum 5:
         * Das goldene Semikolon
         *
         * Alle anderen Räume enthalten keine Hinweise.
         *
         *
         * BEWEISPUNKTE:
         *
         * Fingerabdruck:          15 Beweispunkte
         * Überwachungsvideo:      30 Beweispunkte
         * Geheimes Notizbuch:     40 Beweispunkte
         * Leere Thunfischdose:     5 Beweispunkte für Günther
         * Falscher Hinweis:       0 Beweispunkte
         *
         * Das goldene Semikolon bestätigt den Fundort,
         * liefert aber keine zusätzlichen Beweispunkte
         * gegen eine bestimmte Person.
         *
         *
         * AUFGABEN:
         *
         * 1. Verwende zwei verschachtelte for-Schleifen.
         * 2. Durchlaufe alle Stockwerke und Räume.
         * 3. Gib beim Betreten eines Stockwerks eine Meldung aus.
         * 4. Untersuche jeden Raum mithilfe von Bedingungen.
         * 5. Zähle alle gefundenen Fingerabdrücke.
         * 6. Zähle alle gefundenen Überwachungsvideos.
         * 7. Zähle alle falschen Hinweise.
         * 8. Zähle alle Räume ohne Hinweise.
         * 9. Zähle alle gefundenen Beweismittel.
         * 10. Berechne getrennte Beweispunkte für Moriarty
         *     und Günther.
         * 11. Überspringe Günthers Toilette mit continue.
         * 12. Zähle die übersprungenen Räume.
         * 13. Speichere in einer boolean-Variable, ob das
         *     goldene Semikolon gefunden wurde.
         *
         * Als Beweismittel zählen:
         *
         * Fingerabdrücke, Überwachungsvideos, Notizbuch
         * und Thunfischdose.
         *
         * Falsche Hinweise und das gestohlene Semikolon
         * werden separat gezählt beziehungsweise gespeichert.
         *
         *
         * INDIVIDUELLE MELDUNGEN:
         *
         * Fingerabdruck:
         *
         * FINGERPRINT DETECTED!
         * Sherlock betrachtet den Abdruck dramatisch
         * durch seine Lupe.
         *
         * Überwachungsvideo:
         *
         * CCTV FOOTAGE FOUND!
         * Bildqualität: ungefähr drei Pixel.
         *
         * Sherlock erkennt trotzdem jedes Detail.
         *
         * Thunfischdose:
         *
         * SUSPICIOUS TUNA CAN DETECTED!
         *
         * Günther: Die wurde mir untergeschoben.
         *
         * Falscher Hinweis:
         *
         * RED HERRING DETECTED!
         *
         * Watson: Das ist eine Einkaufsliste.
         * Sherlock: Eine sehr verdächtige Einkaufsliste.
         *
         * Geheimes Notizbuch:
         *
         * SECRET DOCUMENT FOUND!
         *
         * Inhalt:
         *
         * "Montag: Weltherrschaft planen."
         * "Dienstag: Semikolon stehlen."
         * "Mittwoch: Zahnarzttermin."
         *
         * Günthers Toilette:
         *
         * ACCESS DENIED!
         * Polizeiliche Ermittlungen haben Grenzen.
         *
         * Goldenes Semikolon:
         *
         * !!! STOLEN ARTIFACT RECOVERED !!!
         *
         * Das goldene Semikolon wurde gefunden!
         *
         * Weltweit verschwinden plötzlich 47 Millionen
         * Compiler-Fehlermeldungen.
         *
         *
         * === ABSCHLIESSENDER TATORTBERICHT ===
         *
         * Räume insgesamt: 25
         * Untersuchte Räume: 24
         * Räume ohne Hinweise: 15
         * Fingerabdrücke: 2
         * Überwachungsvideos: 2
         * Falsche Hinweise: 2
         * Gefundene Beweismittel: 6
         * Übersprungene Räume: 1
         * Goldenes Semikolon gefunden: true
         *
         * Beweispunkte Moriarty: 85
         * Beweispunkte Günther: 50
         *
         *
         * DIE FALLAUFLÖSUNG:
         *
         * Vergleiche die Beweispunkte beider Personen.
         *
         * Der Fall gilt innerhalb dieser Spielsimulation
         * als gelöst, wenn:
         *
         * - Das goldene Semikolon gefunden wurde.
         * - Eine Person mindestens 70 Beweispunkte besitzt.
         * - Diese Person mehr Beweispunkte als die andere hat.
         *
         * Bei einem Gleichstand oder zu wenigen Beweispunkten
         * bleibt der Fall ungelöst.
         *
         * Die Verdachtspunkte aus Level 5 dürfen nicht
         * als Beweispunkte verwendet werden.
         *
         *
         * ERWARTETE FALLAUFLÖSUNG:
         *
         * =========================================
         *             CASE CLOSED
         * =========================================
         *
         * Täter: Moriarty
         *
         * Motiv:
         * Er wollte Java-Entwickler dazu zwingen,
         * auf Python umzusteigen.
         *
         * Sherlock: Elementar, mein lieber Watson.
         *
         * Watson: Du hast dafür 45 Minuten gebraucht.
         *
         * Sherlock: Dramaturgische Gründe.
         *
         * Günther wird im Semikolon-Fall entlastet.
         *
         * Gegen ihn laufen allerdings weiterhin Ermittlungen
         * wegen verschwundener Thunfischdosen.
         *
         *
         * BERECHNE DEINEN FINALEN DETECTIVE-SCORE:
         *
         * Gesammelte Hinweise aus Level 6 * 10
         * + verbleibendes Budget
         * + verbleibende Konzentration
         * + sämtliche Beweispunkte
         * + 500 Bonuspunkte bei gelöstem Fall
         *
         *
         * BEWERTUNG:
         *
         * Ab 900 Punkten:
         * SHERLOCK HOLMES – MASTER DETECTIVE
         *
         * Ab 700 Punkten:
         * SCOTLAND YARD ELITE
         *
         * Ab 400 Punkten:
         * ERFAHRENER PRIVATDETEKTIV
         *
         * Unter 400 Punkten:
         * PRAKTIKANT MIT LUPE
         *
         * Gib nur die jeweils passende Bewertung aus.
         *
         * Falls der Fall ungelöst bleibt:
         *
         * COLD CASE – WEITERE ERMITTLUNGEN ERFORDERLICH!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // BONUSLEVEL – COLD CASE: THE RETURN OF MORIARTY
        // Schwierigkeit: ★★★★★★
        // =====================================================

        /*
         * Du hast alle Hauptaufgaben abgeschlossen?
         *
         * Dann entwickle ein vollständiges interaktives
         * Ermittlungsprogramm für die Detektei 404.
         *
         * === DETECTIVE OPERATING SYSTEM ===
         *
         * [1] Verdächtige anzeigen
         * [2] Verdächtigen suchen
         * [3] Alibi überprüfen
         * [4] Beweismittel analysieren
         * [5] Ermittlungsbudget anzeigen
         * [6] Kaffee trinken
         * [7] Günther befragen
         * [8] Geheime Akten untersuchen
         * [9] Ermittlungsbericht anzeigen
         * [0] Ermittlungen beenden
         *
         * Deine Auswahl:
         *
         *
         * ALLGEMEINE ANFORDERUNGEN:
         *
         * - Das Menü wird nach jeder Aktion erneut angezeigt.
         * - Verwende Schleifen und Bedingungen.
         * - Verwende die bisherigen Arrays und Variablen.
         * - Fange ungültige Menünummern ab.
         * - Änderungen bleiben während der Laufzeit erhalten.
         * - Das Budget darf niemals negativ werden.
         * - Konzentration liegt zwischen 0 und 100.
         * - Nur die Auswahl 0 beendet das Programm.
         *
         *
         * FUNKTION 2 – VERDÄCHTIGEN SUCHEN:
         *
         * Frage nach einem beliebigen Namen.
         *
         * Durchsuche das Namensarray.
         * Ignoriere Groß- und Kleinschreibung.
         * Gib bei einem Treffer den aktuellen Alibistatus aus.
         * Beende die Suche mit break.
         *
         * Falls die Person nicht gefunden wird:
         *
         * SUSPECT_NOT_FOUND_EXCEPTION
         *
         * Sherlock empfiehlt, die Person zu erfinden.
         * Watson lehnt diesen Vorschlag ab.
         *
         *
         * FUNKTION 3 – ALIBI ÜBERPRÜFEN:
         *
         * Eine Alibiüberprüfung kostet 10 Euro.
         *
         * Frage nach dem Namen einer Person.
         * Suche die Person im Array.
         *
         * Erstelle ein zusätzliches boolean-Array,
         * das speichert, welche Alibis bereits überprüft wurden.
         *
         * false = noch nicht überprüft
         * true  = bereits überprüft
         *
         * Prüfe vor der Überprüfung:
         *
         * - Existiert die Person?
         * - Wurde das Alibi bereits überprüft?
         * - Ist genügend Budget vorhanden?
         *
         * Bei einer erfolgreichen Überprüfung:
         *
         * - Ziehe 10 Euro vom Budget ab.
         * - Markiere das Alibi als überprüft.
         * - Frage nach dem neuen Alibistatus.
         * - Erlaube nur die drei bekannten Alibistatus.
         * - Aktualisiere das Alibi im String-Array.
         * - Berechne die Verdachtspunkte erneut.
         *
         * Jede Person darf nur einmal überprüft werden.
         *
         * Sherlock: Vertrauen ist gut.
         * Watson: Dokumentation ist besser.
         *
         *
         * FUNKTION 4 – BEWEISMITTEL ANALYSIEREN:
         *
         * Das Labor besitzt sechs Beweismittel aus Level 7.
         *
         * Erstelle ein String-Array mit folgenden Einträgen:
         *
         * 1. Fingerabdruck Moriarty
         * 2. Thunfischdose
         * 3. Überwachungsvideo Günther
         * 4. Fingerabdruck Günther
         * 5. Überwachungsvideo Moriarty
         * 6. Notizbuch Moriarty
         *
         * Erstelle zusätzlich ein boolean-Array,
         * das den Analysestatus jedes Beweismittels speichert.
         *
         * Eine Laboranalyse kostet 5 Euro.
         *
         * Zeige alle Beweismittel mit Nummer und Status an.
         * Frage nach der Nummer des gewünschten Beweismittels.
         *
         * Prüfe:
         *
         * - Ist die Nummer gültig?
         * - Wurde das Beweismittel bereits analysiert?
         * - Ist genügend Budget vorhanden?
         *
         * Bei erfolgreicher Analyse:
         *
         * - Ziehe 5 Euro ab.
         * - Markiere das Beweismittel als analysiert.
         * - Erhöhe die Anzahl analysierter Beweismittel.
         *
         * Die ursprünglichen Beweispunkte ändern sich nicht.
         *
         * Sobald alle sechs Beweismittel analysiert wurden:
         *
         * ACHIEVEMENT UNLOCKED!
         * "CSI: Compiler Scene Investigation"
         *
         *
         * FUNKTION 6 – KAFFEE TRINKEN:
         *
         * Ein Kaffee kostet 3 Euro.
         *
         * Ein Kaffee regeneriert 20 Konzentrationspunkte.
         *
         * Prüfe, ob genügend Budget vorhanden ist.
         * Begrenze die Konzentration auf maximal 100.
         *
         * Bei voller Konzentration wird kein Kaffee gekauft.
         *
         * Watson: Du solltest weniger Kaffee trinken.
         *
         * Sherlock: Ich habe deine Aussage ignoriert.
         *
         *
         * FUNKTION 7 – GÜNTHER BEFRAGEN:
         *
         * Günther beantwortet Fragen ausschließlich
         * gegen Bezahlung in Thunfisch.
         *
         * Du besitzt zu Beginn 10 Dosen Thunfisch.
         *
         * Jede Befragung kostet eine Dose.
         *
         * Bei jeder erfolgreichen Befragung steigt
         * Günthers Kooperationsbereitschaft um 10 Punkte.
         *
         * Maximale Kooperationsbereitschaft: 100 Punkte
         *
         * Ab 30 Punkten:
         *
         * Günther gibt zu, am Tatort gewesen zu sein.
         *
         * Ab 60 Punkten:
         *
         * Günther gibt zu, die Thunfischdose geöffnet zu haben.
         *
         * Ab 90 Punkten:
         *
         * Günther verrät, dass Moriarty das Semikolon
         * in die Villa gebracht hat.
         *
         * Diese Aussage verändert die Beweispunkte nicht.
         *
         * Beim erstmaligen Erreichen von 100 Punkten:
         *
         * ACHIEVEMENT UNLOCKED!
         * "The Cat Who Knew Too Much"
         *
         * Günther verlangt Aufnahme ins Zeugenschutzprogramm.
         *
         * Bevorzugter Aufenthaltsort:
         * Eine Villa mit beheiztem Sofa.
         *
         *
         * FUNKTION 8 – GEHEIME AKTEN UNTERSUCHEN:
         *
         * Im Keller befinden sich 10 alte Ermittlungsakten.
         *
         * Erstelle ein int-Array mit folgenden Aktenwerten:
         *
         * 10, 0, 25, 0, 15, 50, 0, 20, 0, 30
         *
         * Jeder positive Wert entspricht Erfahrungspunkten.
         *
         * Ein Wert von 0 bedeutet:
         * Die Akte enthält nur Günthers Urlaubsfotos.
         *
         * Erstelle zusätzlich ein boolean-Array,
         * das bereits untersuchte Akten speichert.
         *
         * Frage nach einer Aktennummer zwischen 1 und 10.
         *
         * Prüfe, ob die Akte bereits untersucht wurde.
         *
         * Bei einer neuen Akte:
         *
         * - Markiere die Akte als untersucht.
         * - Addiere ihre Erfahrungspunkte.
         * - Erhöhe die Anzahl untersuchter Akten.
         *
         * Bei 0 Erfahrungspunkten:
         *
         * USELESS_INFORMATION_EXCEPTION
         *
         * Günther am Strand.
         * Günther auf dem Sofa.
         * Günther vor einem leeren Futternapf.
         *
         * Eine Akte darf nur einmal Punkte liefern.
         *
         * Sobald alle zehn Akten untersucht wurden:
         *
         * ACHIEVEMENT UNLOCKED!
         * "The X-Files: Java Edition"
         *
         * Erwartete gesamte Erfahrungspunkte: 150
         *
         *
         * FUNKTION 9 – ERMITTLUNGSBERICHT:
         *
         * Gib folgende Informationen aus:
         *
         * - Anzahl registrierter Verdächtiger
         * - Anzahl weiterhin verdächtiger Personen
         * - Anzahl überprüfter Alibis
         * - Aktueller Hauptverdächtiger
         * - Verbleibendes Budget
         * - Aktuelle Konzentration
         * - Analysierte Beweismittel
         * - Untersuchte geheime Akten
         * - Gesammelte Erfahrungspunkte
         * - Verbleibende Thunfischdosen
         * - Günthers Kooperationsbereitschaft
         * - Status des Hauptfalls
         *
         *
         * GEHEIMES ACHIEVEMENT – THE PERFECT DETECTIVE:
         *
         * Wenn gleichzeitig folgende Bedingungen erfüllt sind:
         *
         * - Der Hauptfall wurde gelöst.
         * - Alle Alibis wurden überprüft.
         * - Alle sechs Beweismittel wurden analysiert.
         * - Alle zehn geheimen Akten wurden untersucht.
         * - Günthers Kooperationsbereitschaft beträgt 100.
         *
         * Dann erscheint einmalig:
         *
         * ACHIEVEMENT UNLOCKED!
         *
         * "THE WORLD'S GREATEST JAVA DETECTIVE"
         *
         * Sherlock überreicht dir seine legendäre Lupe.
         * Watson überreicht dir 800 Seiten Dokumentation.
         * Günther überreicht dir seinen leeren Futternapf.
         *
         * Tipp:
         * Plane dein Budget bereits in Level 6 sorgfältig,
         * wenn du dieses Achievement erreichen möchtest.
         *
         *
         * BEIM BEENDEN DES PROGRAMMS:
         *
         * Speichere Ermittlungsakten ...
         * Speichere Beweismittel ...
         * Speichere Verdächtigenliste ...
         * Speichere Günthers Zeugenaussage ...
         *
         * ERROR: CAT_TESTIMONY_NOT_SERIALIZABLE
         *
         * Günther verweigert die Unterschrift.
         *
         * Ermittlungen beendet.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // ENDE DER ERMITTLUNGEN
        // =====================================================

        scanner.close();

        /*
         * =====================================================
         * ERLAUBTE DETEKTIVFÄHIGKEITEN
         * =====================================================
         *
         * - Variablen und Datentypen
         * - Scanner
         * - Rechenoperatoren
         * - Modulo
         * - Vergleichsoperatoren
         * - Logische Operatoren
         * - if / else if / else
         * - Arrays
         * - boolean-Variablen
         * - while-Schleifen
         * - do-while-Schleifen
         * - for-Schleifen
         * - for-each-Schleifen
         * - break und continue
         * - Verschachtelte Schleifen
         *
         * NICHT ERFORDERLICH:
         *
         * - ArrayLists
         * - Eigene Methoden
         * - Objektorientierte Programmierung
         * - Zusätzliche Bibliotheken
         * - Ein Kriminologiestudium
         * - Eine echte Polizeimarke
         * - Eine Lupe mit Bluetooth
         * - Ein DNA-Labor im Keller
         * - Eine dramatische Geige
         * - Ein Doktortitel in angewandter Katzenpsychologie
         *
         * =====================================================
         * SHERLOCKS CODE-REVIEW
         * =====================================================
         *
         * Saubere Einrückungen:       +10 Detektivpunkte
         * Sinnvolle Variablennamen:   +10 Detektivpunkte
         * Funktionierende Schleifen:  +20 Detektivpunkte
         * Fehlendes Semikolon:        Neuer Kriminalfall
         * Negativer Array-Index:      Tatortabsperrung
         * Endlosschleife:             Lebenslange Ermittlungen
         * Scanner nicht geschlossen: Beweismittelverlust
         * Günther verdächtigt:        Anwalt eingeschaltet
         *
         * =====================================================
         * ACHIEVEMENTS FÜR ENTWICKLER
         * =====================================================
         *
         * "Elementary, My Dear Java"
         * Erste funktionierende Schleife.
         *
         * "The Password of the Baskervilles"
         * Erfolgreiche Eingabevalidierung.
         *
         * "A Study in Arrays"
         * Verdächtigendatenbank erfolgreich erstellt.
         *
         * "The Sign of the Break"
         * break korrekt eingesetzt.
         *
         * "The Adventure of the Missing Continue"
         * continue korrekt eingesetzt.
         *
         * "The Hound of the Infinite Loop"
         * Versehentlich eine Endlosschleife erstellt.
         *
         * "The Final Loop"
         * Verschachtelte Schleifen gemeistert.
         *
         * "Sherlock Codes"
         * Alle Hauptlevel erfolgreich abgeschlossen.
         *
         * "The Reichenbach Runtime"
         * Einen Programmabsturz erfolgreich behoben.
         *
         * "The Three Question Marks"
         * Drei Fehlermeldungen gleichzeitig verstanden.
         *
         * "Detective Conan: Compiler Edition"
         * Bonuslevel erfolgreich abgeschlossen.
         *
         * =====================================================
         *
         * DIE DREI ??? UND DAS VERFLUCHTE ARRAY
         *
         * Justus Jonas:
         * "Wir müssen die Schleife logisch analysieren."
         *
         * Peter Shaw:
         * "Können wir nicht einfach wegrennen?"
         *
         * Bob Andrews:
         * "Laut meiner Recherche fehlt ein Semikolon."
         *
         * Günther:
         * "Laut meiner Recherche fehlt Thunfisch."
         *
         * =====================================================
         *
         * Herzlichen Glückwunsch, Detektiv!
         *
         * Du hast Verdächtige überprüft.
         * Du hast Beweismittel gesammelt.
         * Du hast das goldene Semikolon gefunden.
         *
         * Doch der schwierigste Fall bleibt ungelöst:
         *
         * Warum funktioniert der Code des Kollegen,
         * obwohl deiner exakt genauso aussieht?
         *
         * Sherlock: Unmöglich.
         *
         * Watson: Vielleicht unterschiedliche Java-Versionen?
         *
         * Günther: Vielleicht seid ihr einfach inkompetent.
         *
         * =====================================================
         *
         *                   CASE CLOSED
         *
         *              THE MISSING SEMICOLON
         *
         *                   THE END
         *
         *              Fortsetzung folgt in:
         *
         *          THE CURSE OF THE NULL POINTER
         *
         * =====================================================
         */

    }
}


