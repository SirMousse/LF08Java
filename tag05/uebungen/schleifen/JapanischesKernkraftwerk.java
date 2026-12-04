package tag05.uebungen.schleifen;
import java.util.Scanner;
public class JapanischesKernkraftwerk {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
         * =====================================================
         *       JAPAN NUCLEAR POWER PLANT – REACTOR 404
         *            THE RISE OF THE RADIOACTIVE CAT
         * =====================================================
         *
         * Bearbeitungszeit: 45 Minuten
         *
         * Willkommen im fiktiven japanischen Kernkraftwerk
         * Neko Industries.
         *
         * Wir schreiben das Jahr 2089.
         *
         * Das Kraftwerk wurde vollständig automatisiert.
         * Die gesamte Software stammt von einem Praktikanten,
         * der seine Java-Prüfung mit 51 % bestanden hat.
         *
         * Seit dem letzten Update gibt es kleinere Probleme:
         *
         * - Die Überwachungsroboter verlangen Urlaub.
         * - Der Getränkeautomat besitzt Administratorrechte.
         * - Godzilla wurde als externer Mitarbeiter registriert.
         * - Die Dokumentation besteht aus drei Anime-Folgen.
         *
         * Günther wurde zum Sicherheitsdirektor ernannt.
         * Sein Gehalt beträgt 400 Dosen Thunfisch pro Monat.
         *
         * Deine Mission:
         *
         * Entwickle ein Überwachungssystem für die Anlage.
         *
         * Deine Werkzeuge:
         *
         * Variablen, Bedingungen, Arrays und Schleifen.
         *
         * Alle Werte sind fiktive Simulationswerte.
         *
         * GANBATTE, DEVELOPER!
         */


        // =====================================================
        // LEVEL 1 – SYSTEM BOOT: TOKYO DRIFT EDITION
        // Schwierigkeit: ★☆☆☆☆ | 3 Minuten
        // =====================================================

        System.out.println("\n=== SYSTEMSTART ===");

        /*
         * Der zentrale Überwachungscomputer wird gestartet.
         *
         * Das Betriebssystem benötigt fünf Startschritte.
         * Laut Hersteller ist das ein Hochleistungscomputer.
         * Laut Günther ist es eine beheizbare Sitzfläche.
         *
         * Aufgaben:
         *
         * 1. Verwende eine while-Schleife.
         * 2. Zähle von 5 bis 1 herunter.
         * 3. Gib nach der Schleife eine Startmeldung aus.
         *
         * Erwartete Ausgabe:
         *
         * Systemstart in: 5
         * Systemstart in: 4
         * Systemstart in: 3
         * Systemstart in: 2
         * Systemstart in: 1
         *
         * NEKO INDUSTRIES OS ONLINE!
         *
         * Lade Sicherheitssoftware ...
         * Lade Überwachungssoftware ...
         * Lade Günthers Katzenvideos ...
         *
         * WARNUNG: 98 % des Speichers sind belegt.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 2 – ACCESS DENIED, SENPAI!
        // Schwierigkeit: ★★☆☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== PERSONALAUTHENTIFIZIERUNG ===");

        /*
         * Der Kontrollraum ist passwortgeschützt.
         *
         * Das Passwort lautet "Neko404".
         *
         * Leider versuchen die Wartungsroboter ständig,
         * sich mit dem Passwort "1234" anzumelden.
         *
         * Aufgaben:
         *
         * 1. Frage den Benutzer nach dem Passwort.
         * 2. Verwende eine do-while-Schleife.
         * 3. Wiederhole die Abfrage bei falschem Passwort.
         * 4. Ignoriere Groß- und Kleinschreibung.
         * 5. Zähle die Anmeldeversuche.
         * 6. Gib nach erfolgreicher Anmeldung die Versuche aus.
         * 7. Bei mehr als 3 Versuchen erscheint eine Warnung.
         *
         * Beispiel:
         *
         * Passwort: Godzilla
         * ACCESS DENIED!
         * Riesenechsen besitzen keine Zugangsberechtigung.
         *
         * Passwort: Anime
         * Falsch! Das ist kein Streamingdienst.
         *
         * Passwort: Neko404
         * Zugang gewährt!
         * Benötigte Versuche: 3
         *
         * Warnung bei mehr als 3 Versuchen:
         *
         * Günther-san ist von deinen IT-Kenntnissen enttäuscht.
         * Bitte überreiche eine schriftliche Entschuldigung
         * und zwei Dosen Thunfisch.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 3 – ROBOTERREGISTRIERUNG
        // Schwierigkeit: ★★☆☆☆ | 7 Minuten
        // =====================================================

        System.out.println("\n=== ROBOTERDATENBANK ===");

        /*
         * Das Kraftwerk besitzt eine Flotte von Robotern,
         * die für allgemeine Inspektionsaufgaben zuständig sind.
         *
         * Leider hat ein Update die Datenbank gelöscht.
         *
         * Der Hersteller empfiehlt einen Neustart.
         * Der Neustart empfiehlt einen neuen Hersteller.
         *
         * Aufgaben:
         *
         * 1. Frage nach der Anzahl der Roboter.
         * 2. Erlaube ausschließlich Werte zwischen 1 und 20.
         * 3. Wiederhole die Abfrage bei ungültiger Anzahl.
         * 4. Erstelle ein String-Array mit passender Größe.
         * 5. Frage alle Roboternamen mit einer for-Schleife ab.
         * 6. Speichere die Namen im Array.
         * 7. Gib alle Namen mit einer for-each-Schleife aus.
         *
         * Beispiel:
         *
         * Anzahl der Roboter: 6
         *
         * Name von Roboter 1: R2D2
         * Name von Roboter 2: Gundam
         * Name von Roboter 3: Godzilla
         * Name von Roboter 4: Wall-E
         * Name von Roboter 5: Terminator
         * Name von Roboter 6: Günther
         *
         * === REGISTRIERTE EINHEITEN ===
         *
         * R2D2 wurde registriert.
         * Gundam wurde registriert.
         * Godzilla wurde registriert.
         * Wall-E wurde registriert.
         * Terminator wurde registriert.
         * Günther wurde registriert.
         *
         * Personalabteilung: Sieht alles korrekt aus.
         *
         * Tipp:
         * Denke an den Zeilenumbruch nach nextInt().
         *
         * WICHTIG:
         * Das Array wird in den nächsten Leveln benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 4 – GODZILLA DETECTION SYSTEM
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== IDENTITÄTSPRÜFUNG ===");

        /*
         * Die Personalabteilung hat versehentlich Godzilla
         * als Wartungsroboter eingestellt.
         *
         * Im Bewerbungsgespräch überzeugte er durch
         * Durchsetzungsvermögen und ausgezeichnete Präsenz.
         *
         * Aufgaben:
         *
         * 1. Durchsuche das Array aus Level 3.
         * 2. Gib jede überprüfte Einheit aus.
         * 3. Ignoriere Groß- und Kleinschreibung.
         * 4. Gib einen Alarm aus, wenn Godzilla gefunden wird.
         * 5. Beende die Suche sofort mit break.
         * 6. Gib Entwarnung, falls Godzilla nicht gefunden wurde.
         *
         * Verwende zusätzlich eine boolean-Variable.
         *
         * Beispiel:
         *
         * Überprüfe: R2D2
         * Überprüfe: Gundam
         * Überprüfe: Godzilla
         *
         * !!! GODZILLA ENTDECKT !!!
         *
         * GIANT_LIZARD_EXCEPTION
         *
         * Mitarbeitergröße überschreitet die Türhöhe.
         * Die Personalabteilung wird informiert.
         *
         * Günther: Endlich ein angemessener Kratzbaum.
         *
         * Falls Godzilla nicht gefunden wurde:
         *
         * Keine überdimensionalen Echsen registriert.
         * Tokio kann beruhigt weiterarbeiten.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 5 – ROBOTER-AKKUMANAGEMENT
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== LADESTATION DER ROBOTER ===");

        /*
         * Die registrierten Roboter benötigen Energie.
         *
         * Für diese Spielsimulation gelten folgende
         * frei erfundene Akku-Einheiten pro Tag:
         *
         * Normaler Roboter:  5 Energiepunkte
         * R2D2:              3 Energiepunkte
         * Gundam:           15 Energiepunkte
         * Wall-E:            2 Energiepunkte
         * Terminator:       10 Energiepunkte
         * Günther:          20 Energiepunkte
         * Godzilla:          0 Energiepunkte
         *
         * Günther betreibt mit seinen Energiepunkten
         * ausschließlich eine elektrische Heizdecke.
         *
         * Godzilla passt nicht in die Ladestation.
         *
         * Aufgaben:
         *
         * 1. Verwende eine for-each-Schleife.
         * 2. Überspringe Godzilla mithilfe von continue.
         * 3. Berücksichtige alle Sonderregeln.
         * 4. Ignoriere Groß- und Kleinschreibung.
         * 5. Zähle die versorgten Einheiten.
         * 6. Zähle die übersprungenen Einheiten.
         * 7. Berechne den gesamten täglichen Energiebedarf.
         *
         * Beispiel:
         *
         * R2D2 erhält 3 Energiepunkte.
         * Gundam erhält 15 Energiepunkte.
         * Godzilla wird übersprungen!
         * Wall-E erhält 2 Energiepunkte.
         * Terminator erhält 10 Energiepunkte.
         * Günther erhält 20 Energiepunkte.
         *
         * Versorgte Einheiten: 5
         * Übersprungene Einheiten: 1
         * Tagesbedarf: 50 Energiepunkte
         *
         * Terminator: I'll be back.
         * Günther: Bring Thunfisch mit.
         *
         * WICHTIG:
         * Der Tagesbedarf wird in Level 6 benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 6 – ENERGY MANAGEMENT: ANIME OVERLOAD
        // Schwierigkeit: ★★★★☆ | 8 Minuten
        // =====================================================

        System.out.println("\n=== AKKUVORRATSSIMULATION ===");

        /*
         * Die Roboterflotte besitzt einen gemeinsamen,
         * virtuellen Vorrat von 500 Energiepunkten.
         *
         * Dieser Vorrat dient ausschließlich der Versorgung
         * der Roboter in unserer Spielsimulation.
         *
         * Leider gibt es zusätzliche Verbraucher:
         *
         * Jeden dritten Tag:
         *
         * Die Roboter veranstalten einen Anime-Marathon.
         * Zusätzlicher Verbrauch: 10 Energiepunkte.
         *
         * Jeden fünften Tag:
         *
         * Günther aktiviert seine Luxus-Massage-Heizdecke.
         * Zusätzlicher Verbrauch: 20 Energiepunkte.
         *
         * Treffen beide Ereignisse am selben Tag ein,
         * müssen beide berücksichtigt werden.
         *
         * Aufgaben:
         *
         * 1. Erstelle eine Variable für 500 Energiepunkte.
         * 2. Frage nach der Anzahl der zu simulierenden Tage.
         * 3. Erlaube ausschließlich Werte zwischen 1 und 30.
         * 4. Verwende eine for-Schleife.
         * 5. Verwende den Tagesbedarf aus Level 5.
         * 6. Berechne den vollständigen Tagesverbrauch.
         * 7. Prüfe VOR dem Abziehen, ob genügend Energie
         *    vorhanden ist.
         * 8. Ziehe den Verbrauch vom virtuellen Vorrat ab.
         * 9. Gib nach jedem Tag den Restbestand aus.
         * 10. Beende die Simulation mit break, wenn nicht
         *     genügend Energie vorhanden ist.
         * 11. Zähle die erfolgreich versorgten Tage.
         *
         * Tipp:
         * Modulo (%) könnte bei den Ereignissen helfen.
         *
         * Beispiel bei 50 Energiepunkten Tagesbedarf:
         *
         * Tag 1 | Restenergie: 450
         * Tag 2 | Restenergie: 400
         *
         * ANIME-MARATHON!
         * Tag 3 | Restenergie: 340
         *
         * Tag 4 | Restenergie: 290
         *
         * Günthers Luxus-Heizdecke wurde aktiviert!
         * Tag 5 | Restenergie: 220
         *
         * ANIME-MARATHON!
         * Tag 6 | Restenergie: 160
         *
         * Tag 7 | Restenergie: 110
         * Tag 8 | Restenergie: 60
         *
         * ANIME-MARATHON!
         * Tag 9 | Restenergie: 0
         *
         * Tag 10: Nicht genügend Energie vorhanden!
         *
         * BATTERY_OUT_OF_STOCK_EXCEPTION
         *
         * Erfolgreich versorgte Tage: 9
         * Verbleibende Energiepunkte: 0
         *
         * Die Roboter wechseln in den Energiesparmodus.
         * Günther wechselt in den Beschwerdemodus.
         *
         * ACHTUNG:
         * Der virtuelle Vorrat darf niemals negativ werden!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 7 – FINAL BOSS: NEKO INDUSTRIES SECURITY SCAN
        // Schwierigkeit: ★★★★★ | 12 Minuten
        // =====================================================

        System.out.println("\n=== DIGITALE ANLAGENINSPEKTION ===");

        /*
         * Das digitale Gebäudemodell muss überprüft werden.
         *
         * Die Anlage besteht in unserer Simulation aus
         * 5 Gebäuden mit jeweils 6 Inspektionsbereichen.
         *
         * Insgesamt gibt es 30 Bereiche.
         *
         * Die Inspektionssoftware soll ausschließlich
         * Meldungen ausgeben und Statistiken erstellen.
         *
         * Es werden keine echten Anlagen gesteuert.
         *
         *
         * BEKANNTE EREIGNISSE:
         *
         * Gebäude 1, Bereich 3:
         * Kaffeeautomat defekt
         *
         * Gebäude 2, Bereich 4:
         * Überwachungsroboter offline
         *
         * Gebäude 2, Bereich 6:
         * Sensorfehler im digitalen Gebäudemodell
         *
         * Gebäude 3, Bereich 2:
         * Godzilla gesichtet
         *
         * Gebäude 3, Bereich 5:
         * Überwachungsroboter offline
         *
         * Gebäude 4, Bereich 1:
         * Sensorfehler im digitalen Gebäudemodell
         *
         * Gebäude 4, Bereich 4:
         * Gundam steckt im Aufzug fest
         *
         * Gebäude 5, Bereich 3:
         * Kaffeeautomat defekt
         *
         * Gebäude 5, Bereich 6:
         * Günthers privates Thunfischlager
         *
         * Alle anderen Bereiche gelten als unauffällig.
         *
         *
         * AUFGABEN:
         *
         * 1. Verwende zwei verschachtelte for-Schleifen.
         * 2. Durchlaufe alle Gebäude und Bereiche.
         * 3. Gib beim Betreten eines Gebäudes eine Meldung aus.
         * 4. Überprüfe jeden Bereich mit Bedingungen.
         * 5. Zähle alle unauffälligen Bereiche.
         * 6. Zähle alle defekten Kaffeeautomaten.
         * 7. Zähle alle ausgefallenen Roboter.
         * 8. Zähle alle Sensorfehler.
         * 9. Zähle alle Godzilla-Sichtungen.
         * 10. Zähle alle blockierten Aufzüge.
         * 11. Überspringe Günthers Lager mit continue.
         * 12. Zähle auch die übersprungenen Bereiche.
         * 13. Berechne den Anteil unauffälliger Bereiche
         *     in Prozent, bezogen auf alle 30 Bereiche.
         *
         *
         * INDIVIDUELLE MELDUNGEN:
         *
         * Kaffeeautomat defekt:
         *
         * COFFEE_NOT_FOUND_EXCEPTION
         * Produktivität der IT-Abteilung sinkt auf 0 %.
         *
         * Roboter offline:
         *
         * ROBOT_OFFLINE!
         * Vermutlich hat er innerlich gekündigt.
         *
         * Sensorfehler:
         *
         * SENSOR_ERROR!
         * Das digitale Gebäudemodell benötigt eine Prüfung.
         *
         * Godzilla:
         *
         * GODZILLA DETECTED!
         * Mitarbeiter des Monats wurde gesichtet.
         *
         * Blockierter Aufzug:
         *
         * GUNDAM_STUCK_EXCEPTION
         * Maximale Aufzugskapazität leicht überschritten.
         *
         * Günthers Lager:
         *
         * ACCESS DENIED!
         * Zutritt ausschließlich für Katzen mit Doktortitel.
         *
         *
         * BEISPIELAUSGABE:
         *
         * Betrete Gebäude 1
         *
         * Gebäude 1 | Bereich 1: Unauffällig
         * Gebäude 1 | Bereich 2: Unauffällig
         * Gebäude 1 | Bereich 3: KAFFEEAUTOMAT DEFEKT!
         * Gebäude 1 | Bereich 4: Unauffällig
         * Gebäude 1 | Bereich 5: Unauffällig
         * Gebäude 1 | Bereich 6: Unauffällig
         *
         * Betrete Gebäude 2
         *
         * ... usw.
         *
         * === ABSCHLIESSENDER INSPEKTIONSBERICHT ===
         *
         * Bereiche insgesamt: 30
         * Unauffällige Bereiche: 21
         * Defekte Kaffeeautomaten: 2
         * Ausgefallene Roboter: 2
         * Sensorfehler: 2
         * Godzilla-Sichtungen: 1
         * Blockierte Aufzüge: 1
         * Übersprungene Bereiche: 1
         *
         * Unauffällige Bereiche: 70.0 %
         *
         *
         * ZUSÄTZLICHE HERAUSFORDERUNG:
         *
         * Berechne einen fiktiven Chaos-Score.
         *
         * Defekter Kaffeeautomat:  20 Chaospunkte
         * Ausgefallener Roboter:   10 Chaospunkte
         * Sensorfehler:            15 Chaospunkte
         * Godzilla-Sichtung:       50 Chaospunkte
         * Blockierter Aufzug:       5 Chaospunkte
         *
         * Günthers Lager wird nicht bewertet.
         * Der Sicherheitsdirektor hat das verboten.
         *
         * Erwarteter Chaos-Score: 145 Punkte
         *
         *
         * BEWERTUNG DES CHAOS-SCORES:
         *
         * Unter 50 Punkten:
         * NORMALER ARBEITSTAG
         *
         * Ab 50 Punkten:
         * IT-SUPPORT WIRD BENÖTIGT
         *
         * Ab 100 Punkten:
         * TYPISCHER MONTAG BEI NEKO INDUSTRIES
         *
         * Ab 150 Punkten:
         * ANIME FINAL SEASON
         *
         * Gib die jeweils passende Bewertung aus.
         *
         * Hinweis:
         * Achte auf die Reihenfolge deiner Bedingungen
         * und auf die Datentypen bei der Prozentberechnung.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // BONUSLEVEL – NIGHTMARE MODE: GODZILLA VS. GÜNTHER
        // Schwierigkeit: ★★★★★★
        // =====================================================

        /*
         * Du hast alle Aufgaben erfolgreich abgeschlossen?
         *
         * Dann entwickle ein interaktives Verwaltungsmenü
         * für die Roboter und das digitale Gebäudemodell.
         *
         * === NEKO INDUSTRIES OPERATING SYSTEM ===
         *
         * [1] Roboter anzeigen
         * [2] Nach Godzilla suchen
         * [3] Roboter mit Energie versorgen
         * [4] Virtuellen Energievorrat anzeigen
         * [5] Günther füttern
         * [6] Roboter-Turnier starten
         * [7] Kaffeeautomaten reparieren
         * [0] Verwaltungsprogramm beenden
         *
         * Deine Auswahl:
         *
         *
         * ALLGEMEINE ANFORDERUNGEN:
         *
         * - Das Menü wird nach jeder Aktion erneut angezeigt.
         * - Verwende eine Schleife und Bedingungen.
         * - Fange ungültige Menünummern ab.
         * - Verwende die bisherigen Arrays und Variablen.
         * - Bereits verbrauchte Energie bleibt verbraucht.
         * - Der virtuelle Vorrat darf niemals negativ werden.
         * - Nur die Auswahl 0 beendet das Programm.
         *
         *
         * FUNKTION 3 – ROBOTER VERSORGEN:
         *
         * Verwende den Tagesbedarf aus Level 5.
         * Ziehe diesen vom virtuellen Energievorrat ab,
         * sofern genügend Energiepunkte vorhanden sind.
         *
         *
         * FUNKTION 5 – GÜNTHER FÜTTERN:
         *
         * Günther besitzt einen Vorrat von 20 Dosen Thunfisch.
         *
         * Pro Fütterung werden 2 Dosen verbraucht.
         *
         * Prüfe, ob genügend Thunfisch vorhanden ist.
         * Zähle die erfolgreichen Fütterungen.
         *
         * Nach fünf erfolgreichen Fütterungen erscheint
         * einmalig das geheime Achievement:
         *
         * ACHIEVEMENT UNLOCKED!
         * "Günther-san's Loyal Servant"
         *
         * Günther verbeugt sich respektvoll.
         *
         * Nein, natürlich nicht.
         * Günther verlangt weitere zwei Dosen.
         *
         *
         * FUNKTION 6 – ROBOTER-TURNIER:
         *
         * Gundam und Godzilla treten in einem virtuellen
         * Videospiel gegeneinander an.
         *
         * Gundam:
         * Lebenspunkte: 100
         * Angriff:       25
         *
         * Godzilla:
         * Lebenspunkte: 150
         * Angriff:       15
         *
         * Verwende eine zusätzliche while-Schleife.
         *
         * - Zähle die Kampfrunden.
         * - Gundam greift zuerst an.
         * - Godzilla greift nur an, wenn er noch lebt.
         * - Gib nach jeder Runde die Lebenspunkte aus.
         * - Beende den Kampf, sobald eine Spielfigur
         *   keine Lebenspunkte mehr besitzt.
         * - Lebenspunkte dürfen nicht negativ werden.
         * - Gib anschließend den Gewinner aus.
         * - Bei einem neuen Turnier werden die Lebenspunkte
         *   beider Spielfiguren zurückgesetzt.
         *
         * Beispiel:
         *
         * === TOKYO ROBOT CHAMPIONSHIP ===
         *
         * Runde 1
         * Gundam verursacht 25 Schaden.
         * Godzilla verursacht 15 Schaden.
         *
         * Gundam LP: 85
         * Godzilla LP: 125
         *
         * Runde 2
         * Gundam LP: 70
         * Godzilla LP: 100
         *
         * ... usw.
         *
         * Erwarteter Gewinner: Gundam
         * Benötigte Runden: 6
         *
         * Günther gewinnt trotzdem den Publikumspreis.
         *
         *
         * FUNKTION 7 – KAFFEEAUTOMATEN REPARIEREN:
         *
         * Bei jeder Auswahl wird ein defekter Kaffeeautomat
         * aus dem Inspektionsbericht als repariert markiert.
         *
         * Reduziere die Anzahl defekter Kaffeeautomaten.
         * Erhöhe die Anzahl unauffälliger Bereiche.
         * Reduziere den Chaos-Score um 20 Punkte.
         *
         * Prüfe vorher, ob überhaupt noch ein defekter
         * Kaffeeautomat vorhanden ist.
         *
         * Sobald der letzte Kaffeeautomat repariert wurde:
         *
         * ACHIEVEMENT UNLOCKED!
         * "The True Hero of IT"
         *
         * Die Produktivität der IT-Abteilung steigt auf 100 %.
         * Die Entwickler beginnen sofort eine Kaffeepause.
         *
         *
         * BEIM BEENDEN DES PROGRAMMS:
         *
         * Verwaltungssoftware wird beendet ...
         * Speichere Roboterdaten ...
         * Speichere Inspektionsbericht ...
         * Speichere Günthers Gehaltsforderungen ...
         *
         * ERROR: INTEGER OVERFLOW
         *
         * Günthers Gehaltsforderungen sind zu hoch.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // ENDE DER ARBEITSSCHICHT
        // =====================================================

        scanner.close();

        /*
         * =====================================================
         * ERLAUBTE ENTWICKLERFÄHIGKEITEN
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
         * - Ein Studium der Kernphysik
         * - Ein eigener Gundam
         * - Japanischkenntnisse auf N1-Niveau
         * - 48 Folgen Anime als Vorbereitung
         * - Ein Shinkansen als Fluchtfahrzeug
         *
         * =====================================================
         * GÜNTHERS MITARBEITERBEWERTUNG
         * =====================================================
         *
         * Saubere Einrückungen:       +10 Sozialpunkte
         * Sinnvolle Variablennamen:   +10 Sozialpunkte
         * Funktionierende Schleifen:  +20 Sozialpunkte
         * Fehlendes Semikolon:        -10 Sozialpunkte
         * Negativer Array-Index:      -20 Sozialpunkte
         * Endlosschleife:             48 Stunden Überstunden
         * Thunfisch vergessen:        Fristlose Kündigung
         *
         * =====================================================
         * ACHIEVEMENTS
         * =====================================================
         *
         * "Hello Tokyo"
         * Erste funktionierende Schleife.
         *
         * "Notice Me, Scanner-Senpai"
         * Erfolgreiche Benutzereingabe.
         *
         * "Array no Jutsu"
         * Erfolgreiche Roboterregistrierung.
         *
         * "Godzilla Hunter"
         * break korrekt eingesetzt.
         *
         * "Nothing Personal, Kid"
         * continue korrekt eingesetzt.
         *
         * "Unlimited Loop Works"
         * Verschachtelte Schleifen gemeistert.
         *
         * "One Punch Programmer"
         * Alle Aufgaben beim ersten Versuch gelöst.
         *
         * "Ultra Instinct Developer"
         * Bonuslevel erfolgreich abgeschlossen.
         *
         * =====================================================
         *
         * Vielen Dank für deine Arbeit bei Neko Industries.
         *
         * Deine Schicht ist beendet.
         * Deine Überstunden wurden nicht gespeichert.
         * Deine Gehaltserhöhung befindet sich im Spamordner.
         *
         * Günther wurde zum CEO befördert.
         *
         * ARIGATO, DEVELOPER-SAN!
         *
         * =====================================================
         */

    }
}


