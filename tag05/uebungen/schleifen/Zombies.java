package tag05.uebungen.schleifen;
import java.util.Scanner;

public class Zombies {
    

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
         * =====================================================
         *       ZOMBIE APOCALYPSE – HUMANITY NOT FOUND
         * =====================================================
         *
         * Bearbeitungszeit: 45 Minuten
         *
         * Wir schreiben das Jahr 2042.
         * Ein Windows-Update hat 95 % der Menschheit in
         * Zombies verwandelt.
         *
         * Microsoft bezeichnet das Problem als Feature.
         * Ein Neustart hat leider nicht geholfen.
         *
         * Du bist der letzte Java-Entwickler im Bunker 404.
         * Entwickle ein System, das das Überleben der
         * Menschheit sicherstellt.
         *
         * Günther, die Katze des Bunkers, besitzt Adminrechte
         * und kontrolliert sämtliche Thunfischvorräte.
         *
         * Deine Waffen:
         * Variablen, Bedingungen, Arrays und Schleifen.
         *
         * Möge der Compiler mit dir sein!
         */


        // =====================================================
        // LEVEL 1 – THE FINAL COUNTDOWN
        // Schwierigkeit: ★☆☆☆☆ | 3 Minuten
        // =====================================================

        System.out.println("\n=== NOTFALLSYSTEM ===");

        /*
         * Eine Zombiehorde nähert sich dem Bunker.
         * Die Eingangstür muss verriegelt werden.
         *
         * Aufgabe:
         * Erstelle eine while-Schleife, die von 5 bis 1
         * herunterzählt.
         *
         * Erwartete Ausgabe:
         *
         * Verriegelung in: 5
         * Verriegelung in: 4
         * Verriegelung in: 3
         * Verriegelung in: 2
         * Verriegelung in: 1
         * BUNKER VERRIEGELT!
         * ERROR: Günther sitzt noch draußen.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 2 – ACCESS DENIED: BRAIN NOT FOUND
        // Schwierigkeit: ★★☆☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== BUNKER LOGIN ===");

        /*
         * Das Sicherheitssystem verlangt einen Zugangscode.
         * Der korrekte Code lautet 404.
         *
         * Zombies versuchen ständig, sich einzuloggen.
         * Leider besitzen sie weniger RAM als ein Toaster.
         *
         * Aufgaben:
         *
         * 1. Frage den Benutzer nach dem Sicherheitscode.
         * 2. Verwende eine do-while-Schleife.
         * 3. Wiederhole die Abfrage bei falschem Code.
         * 4. Zähle die Anzahl der Anmeldeversuche.
         * 5. Gib bei erfolgreicher Anmeldung die Versuche aus.
         * 6. Bei mehr als 3 Versuchen erscheint eine Warnung.
         *
         * Beispiel:
         *
         * Sicherheitscode: 123
         * Zugriff verweigert! Gehirn nicht gefunden.
         *
         * Sicherheitscode: 404
         * Zugriff gewährt!
         * Benötigte Versuche: 2
         *
         * Warnung bei mehr als 3 Versuchen:
         * Selbst ein Zombie wäre schneller gewesen!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 3 – SURVIVOR DATABASE
        // Schwierigkeit: ★★☆☆☆ | 7 Minuten
        // =====================================================

        System.out.println("\n=== BEWOHNERREGISTRIERUNG ===");

        /*
         * Neue Überlebende haben den Bunker erreicht.
         * Die alte Bewohnerdatenbank wurde mit Excel 2003
         * verwaltet und ist überraschenderweise abgestürzt.
         *
         * Aufgaben:
         *
         * 1. Frage nach der Anzahl der neuen Bewohner.
         * 2. Erlaube nur Zahlen größer als 0.
         * 3. Wiederhole die Abfrage bei ungültiger Anzahl.
         * 4. Erstelle ein String-Array mit passender Größe.
         * 5. Befülle das Array mithilfe einer for-Schleife.
         * 6. Gib alle Namen mit einer for-each-Schleife aus.
         *
         * Beispiel:
         *
         * Anzahl der Bewohner: 5
         *
         * Name von Bewohner 1: Joel
         * Name von Bewohner 2: Ben
         * Name von Bewohner 3: Zombie
         * Name von Bewohner 4: Sigi
         * Name von Bewohner 5: Günther
         *
         * === BEWOHNERLISTE ===
         *
         * Joel wurde registriert.
         * Ben wurde registriert.
         * Zombie wurde registriert.
         * Sigi wurde registriert.
         * Günther wurde registriert.
         *
         * Datenbank erfolgreich gespeichert!
         * Der Datenschutzbeauftragte wurde leider gefressen.
         *
         * Tipp:
         * Denke an den Zeilenumbruch nach nextInt().
         *
         * WICHTIG:
         * Das Array wird in den nächsten Leveln benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 4 – ZOMBIE.EXE HAS STOPPED WORKING
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== INFEKTIONSSCAN ===");

        /*
         * Einer der Bewohner könnte ein Zombie sein.
         *
         * Glücklicherweise sind Zombies nicht besonders
         * kreativ und registrieren sich mit dem Namen "Zombie".
         *
         * Aufgaben:
         *
         * 1. Durchsuche das Array aus Level 3.
         * 2. Gib jeden überprüften Bewohner aus.
         * 3. Ignoriere Groß- und Kleinschreibung.
         * 4. Gib einen Alarm aus, wenn ein Zombie gefunden wird.
         * 5. Beende die Suche sofort mit break.
         * 6. Falls kein Zombie gefunden wurde, gib Entwarnung.
         *
         * Verwende für die Entwarnung eine boolean-Variable.
         *
         * Beispiel:
         *
         * Überprüfe: Joel
         * Überprüfe: Ben
         * Überprüfe: Zombie
         *
         * !!! ZOMBIE ENTDECKT !!!
         * Antivirus konnte das Problem nicht beheben.
         * Haben Sie versucht, den Zombie neu zu starten?
         *
         * Falls kein Zombie gefunden wurde:
         *
         * Keine Zombies gefunden!
         * Windows Defender ist ausnahmsweise zufrieden.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 5 – BRAIN FOOD DELIVERY SERVICE
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== ESSENSVERTEILUNG ===");

        /*
         * Es ist Mittagspause im Bunker.
         *
         * Für die Essensverteilung gelten folgende Regeln:
         *
         * Mensch:  2 Essensrationen
         * Zombie:  0 Essensrationen
         * Günther: 10 Essensrationen
         *
         * Günther hat diese Regeln selbst festgelegt.
         * Beschwerden können bei Günther eingereicht werden.
         *
         * Aufgaben:
         *
         * 1. Verwende eine for-each-Schleife.
         * 2. Überspringe Zombies mithilfe von continue.
         * 3. Berücksichtige Günthers Sonderbehandlung.
         * 4. Zähle alle versorgten Bewohner.
         * 5. Zähle alle übersprungenen Zombies.
         * 6. Berechne den gesamten Tagesverbrauch.
         *
         * Beispiel:
         *
         * Joel erhält 2 Rationen.
         * Ben erhält 2 Rationen.
         * Zombie wird übersprungen! Kein Gehirn im Angebot.
         * Sigi erhält 2 Rationen.
         * Günther erhält 10 Rationen.
         *
         * Versorgte Bewohner: 4
         * Übersprungene Zombies: 1
         * Tagesverbrauch: 16 Rationen
         *
         * Günther bewertet den Service mit 1 von 5 Sternen.
         *
         * WICHTIG:
         * Der Tagesverbrauch wird in Level 6 benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 6 – OUT OF FOOD EXCEPTION
        // Schwierigkeit: ★★★★☆ | 8 Minuten
        // =====================================================

        System.out.println("\n=== ÜBERLEBENSSIMULATION ===");

        /*
         * Der Bunker besitzt 100 Essensrationen.
         *
         * Leider liefert Amazon nicht mehr.
         * Der Lieferfahrer wurde zum Zombie befördert.
         *
         * Simuliere, wie lange der Bunker überleben kann.
         *
         * Aufgaben:
         *
         * 1. Erstelle eine Variable für 100 Essensrationen.
         * 2. Frage nach der Anzahl der zu simulierenden Tage.
         * 3. Erlaube ausschließlich Werte von 1 bis 30.
         * 4. Simuliere die Tage mithilfe einer for-Schleife.
         * 5. Verwende den Tagesverbrauch aus Level 5.
         * 6. Ziehe den Verbrauch täglich vom Vorrat ab.
         * 7. Gib nach jedem Tag den Restbestand aus.
         * 8. Prüfe VOR dem Abziehen, ob genug Essen da ist.
         * 9. Beende die Simulation mit break, wenn das Essen
         *    nicht mehr ausreicht.
         * 10. Zähle die erfolgreich versorgten Tage.
         *
         * Zusätzliche Schwierigkeit:
         *
         * An jedem dritten Tag stiehlt Günther zusätzlich
         * 5 Essensrationen.
         *
         * Berücksichtige diese 5 Rationen bereits bei der
         * Prüfung, ob genügend Nahrung vorhanden ist.
         *
         * Tipp: Modulo (%)
         *
         * Beispiel bei 16 Rationen Tagesverbrauch:
         *
         * Tag 1 | Restbestand: 84
         * Tag 2 | Restbestand: 68
         * Tag 3 | Restbestand: 47
         * WARNUNG: Günther hat 5 Rationen gestohlen!
         * Tag 4 | Restbestand: 31
         * Tag 5 | Restbestand: 15
         *
         * Tag 6: Nicht genügend Nahrung vorhanden!
         * OUT_OF_FOOD_EXCEPTION
         *
         * Erfolgreich versorgte Tage: 5
         * Verbleibende Rationen: 15
         *
         * Günther eröffnet einen Thunfisch-Schwarzmarkt.
         *
         * ACHTUNG:
         * Der Vorrat darf niemals negativ werden!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 7 – FINAL BOSS: ZOMBIE SECURITY PROTOCOL
        // Schwierigkeit: ★★★★★ | 12 Minuten
        // =====================================================

        System.out.println("\n=== BUNKER SECURITY SCAN ===");

        /*
         * Der Bewegungsmelder hat verdächtige Aktivitäten
         * festgestellt.
         *
         * Der Bunker besteht aus 4 Etagen mit je 5 Räumen.
         * Alle 20 Räume müssen überprüft werden.
         *
         * Bekannte Gefahren:
         *
         * Etage 1, Raum 3: Defekte Kaffeemaschine
         * Etage 2, Raum 4: Zombie
         * Etage 3, Raum 2: Zombie
         * Etage 4, Raum 5: Günthers Thunfischbunker
         *
         * Alle anderen Räume sind sicher.
         *
         * Aufgaben:
         *
         * 1. Verwende zwei verschachtelte for-Schleifen.
         * 2. Durchlaufe alle Etagen und Räume.
         * 3. Gib beim Betreten einer Etage eine Meldung aus.
         * 4. Überprüfe jeden Raum mithilfe von Bedingungen.
         * 5. Zähle die sicheren Räume.
         * 6. Zähle die gefundenen Zombies.
         * 7. Zähle die technischen Defekte.
         * 8. Überspringe Günthers Raum mit continue.
         * 9. Zähle auch die übersprungenen Räume.
         * 10. Berechne die Sicherheitsquote in Prozent.
         *
         * Beispiel:
         *
         * Betrete Etage 1
         *
         * Etage 1 | Raum 1: Sicher
         * Etage 1 | Raum 2: Sicher
         * Etage 1 | Raum 3: KAFFEEMASCHINE DEFEKT!
         * Etage 1 | Raum 4: Sicher
         * Etage 1 | Raum 5: Sicher
         *
         * Betrete Etage 2
         *
         * Etage 2 | Raum 1: Sicher
         * Etage 2 | Raum 2: Sicher
         * Etage 2 | Raum 3: Sicher
         * Etage 2 | Raum 4: ZOMBIE ENTDECKT!
         * Etage 2 | Raum 5: Sicher
         *
         * ... usw.
         *
         * Etage 4 | Raum 5: ACCESS DENIED!
         * Administrator Günther verweigert den Zugriff.
         *
         * === SICHERHEITSBERICHT ===
         *
         * Räume insgesamt: 20
         * Sichere Räume: 16
         * Gefundene Zombies: 2
         * Technische Defekte: 1
         * Übersprungene Räume: 1
         * Sicherheitsquote: 80.0 %
         *
         * Bewerte anschließend die Sicherheitsquote:
         *
         * Ab 90 %:
         * Bunker sicher. GG WP!
         *
         * Ab 70 %:
         * Bunker bedingt sicher. Patch erforderlich.
         *
         * Unter 70 %:
         * GAME OVER. Please insert coin.
         *
         * Die Sicherheitsquote bezieht sich auf alle Räume,
         * auch auf übersprungene Räume.
         *
         * Hinweis:
         * Achte bei der Berechnung auf die Datentypen.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // BONUSLEVEL – NIGHTMARE MODE
        // Schwierigkeit: ★★★★★★
        // =====================================================

        /*
         * Nur für Entwickler, die den Endgegner bereits
         * besiegt haben und noch genügend Lebenspunkte besitzen.
         *
         * Entwickle ein interaktives Bunker-Menü.
         *
         * === BUNKER 404 OPERATING SYSTEM ===
         *
         * [1] Bewohner anzeigen
         * [2] Zombies suchen
         * [3] Essen verteilen
         * [4] Vorräte anzeigen
         * [5] Günther füttern
         * [0] System herunterfahren
         *
         * Deine Auswahl:
         *
         * Anforderungen:
         *
         * - Das Menü wird nach jeder Aktion erneut angezeigt.
         * - Verwende die bisherigen Arrays und Variablen.
         * - Ungültige Menünummern werden abgefangen.
         * - Bereits verbrauchte Vorräte bleiben verbraucht.
         * - Günther füttern kostet 10 Rationen.
         * - Der Vorrat darf niemals negativ werden.
         * - Nur die Auswahl 0 beendet das Programm.
         *
         * SECRET ACHIEVEMENT:
         *
         * Wenn Günther fünfmal erfolgreich über das Menü
         * gefüttert wurde, erscheint einmalig:
         *
         * ACHIEVEMENT UNLOCKED!
         * Certified Cat Servant – Legendary Edition
         *
         * Beim Beenden des Programms:
         *
         * System wird heruntergefahren ...
         * Speichere Überlebensdaten ...
         * Speichere Günthers Beschwerden ...
         * ERROR: Nicht genügend Speicherplatz.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // ENDE DER MISSION
        // =====================================================

        scanner.close();

        /*
         * Erlaubte Hilfsmittel:
         *
         * - Variablen und Datentypen
         * - Scanner
         * - if / else if / else
         * - Arrays
         * - while
         * - do-while
         * - for
         * - for-each
         * - break
         * - continue
         * - Verschachtelte Schleifen
         *
         * Nicht erforderlich:
         *
         * - ArrayLists
         * - Eigene Methoden
         * - Objektorientierte Programmierung
         * - Schwarze Magie
         * - Ein Informatikstudium
         * - Ein Pakt mit dem Java-Compiler
         *
         * =====================================================
         *
         * Die Menschheit zählt auf dich.
         *
         * Günther nicht.
         * Günther hat dich bereits abgeschrieben.
         *
         * =====================================================
         */

    }
}

