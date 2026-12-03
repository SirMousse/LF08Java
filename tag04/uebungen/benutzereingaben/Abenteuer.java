package tag04.uebungen.benutzereingaben;

public class Abenteuer {
    /*
 * =============================================================
 * ÜBUNG: THE LEGEND OF NULLPOINTER - DAS JAVA-ABENTEUER
 * Ein textbasiertes Mini-Rollenspiel
 * =============================================================
 *
 * BEARBEITUNGSZEIT: 30 Minuten
 *
 * LERNZIELE:
 *
 * - Benutzereingaben mit Scanner
 * - Variablen und Datentypen
 * - Rechenoperatoren
 * - Vergleichsoperatoren
 * - if, else if und else
 * - Logische Operatoren (&&, ||, !)
 * - Stringvergleiche
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Du erwachst in einer dunklen Taverne.
 *
 * Du weißt nicht, wie du hierhergekommen bist.
 * Dein Kopf schmerzt.
 * Dein Inventar ist leer.
 * Dein letzter Git-Commit war ein Fehler.
 *
 * Ein mysteriöser alter Mann sitzt neben dir.
 *
 * "Endlich bist du wach, Abenteurer!"
 *
 * "Das Königreich NullPointer wurde vom bösen Zauberer
 *  Lord Exception übernommen. Er hat sämtliche
 *  Entwickler entführt und zwingt sie, Internet Explorer
 *  zu warten."
 *
 * "Nur du kannst uns retten!"
 *
 * Der alte Mann überreicht dir einen rostigen Scanner.
 *
 * "Mit diesem magischen Artefakt kannst du Entscheidungen
 *  treffen und dein eigenes Schicksal bestimmen."
 *
 * Deine Mission:
 *
 * Erstelle ein textbasiertes Abenteuerspiel, in dem der
 * Spieler durch seine Eingaben den Verlauf der Geschichte
 * beeinflusst.
 *
 * =============================================================
 * AUFGABE 1 - CHARAKTER ERSTELLEN (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Abenteuer.
 *
 * Erstellt einen Scanner und fragt den Spieler nach:
 *
 * - Name des Helden             (String)
 * - Alter                       (int)
 * - Charakterklasse             (String)
 *
 * Folgende Charakterklassen stehen zur Verfügung:
 *
 * - Krieger
 * - Magier
 * - Schurke
 *
 * Jeder Held beginnt mit:
 *
 * - 100 Lebenspunkten          (int)
 * - 50 Goldstücken             (double)
 * - Keinem Schlüssel           (boolean)
 * - Keinem Schatz              (boolean)
 *
 * Abhängig von der Charakterklasse erhält der Spieler
 * unterschiedliche Ausrüstung und Angriffspunkte.
 *
 * -------------------------------------------------------------
 * Klasse       Waffe                  Angriffspunkte
 * -------------------------------------------------------------
 * Krieger      Rostiges Schwert       30
 * Magier       USB-Zauberstab         40
 * Schurke      Mechanische Tastatur   20
 * -------------------------------------------------------------
 *
 * Verwendet Bedingungen und equalsIgnoreCase().
 *
 * Bei einer unbekannten Klasse erhält der Spieler:
 *
 * Klasse: Praktikant
 * Waffe:  Gummiente
 * Angriffspunkte: 10
 *
 * Ausgabe:
 *
 * "Unbekannte Klasse. Du wurdest zum Praktikanten befördert."
 *
 * =============================================================
 * AUFGABE 2 - DIE KREUZUNG (5 Minuten)
 * =============================================================
 *
 * Der Held verlässt die Taverne und erreicht eine Kreuzung.
 *
 * Gebt folgende Auswahlmöglichkeiten aus:
 *
 * 1. Den dunklen Wald betreten
 * 2. Die verlassene Höhle erkunden
 * 3. Die verdächtige Taverne besuchen
 *
 * Fragt den Spieler, welchen Weg er wählen möchte.
 *
 * Speichert die Entscheidung als int.
 *
 * Je nach Entscheidung passiert etwas anderes.
 *
 * -------------------------------------------------------------
 * WEG 1 - DER DUNKLE WALD
 * -------------------------------------------------------------
 *
 * Du begegnest einem wütenden Wildschwein.
 *
 * Das Wildschwein trägt ein T-Shirt mit der Aufschrift:
 *
 * "I hate Java."
 *
 * Du verlierst 20 Lebenspunkte, findest aber
 * 30 Goldstücke und einen geheimnisvollen Schlüssel.
 *
 * -------------------------------------------------------------
 * WEG 2 - DIE VERLASSENE HÖHLE
 * -------------------------------------------------------------
 *
 * Du findest eine Schatztruhe.
 *
 * Leider befindet sich darin kein Schatz,
 * sondern ein wütender Hamster.
 *
 * Der Hamster beißt dich.
 *
 * Du verlierst 10 Lebenspunkte, findest aber
 * unter der Truhe 50 Goldstücke.
 *
 * -------------------------------------------------------------
 * WEG 3 - DIE VERDÄCHTIGE TAVERNE
 * -------------------------------------------------------------
 *
 * Du bestellst ein magisches Getränk.
 *
 * Der Wirt behauptet, es sei ein Heiltrank.
 * Es schmeckt verdächtig nach Energy-Drink.
 *
 * Du verlierst 15 Goldstücke und erhältst
 * 20 zusätzliche Lebenspunkte.
 *
 * Deine Lebenspunkte dürfen maximal 100 betragen.
 *
 * -------------------------------------------------------------
 * UNGÜLTIGE AUSWAHL
 * -------------------------------------------------------------
 *
 * Du läufst gegen einen Baum.
 *
 * Du verlierst 5 Lebenspunkte.
 *
 * "ERROR 404: Weg nicht gefunden."
 *
 * Gebt nach dem Ereignis die aktuellen Lebenspunkte
 * und das aktuelle Gold aus.
 *
 * =============================================================
 * AUFGABE 3 - DER MYSTERIÖSE HÄNDLER (5 Minuten)
 * =============================================================
 *
 * Auf deinem weiteren Weg begegnest du einem Händler.
 *
 * Er trägt einen langen Mantel und flüstert:
 *
 * "Pssst ... möchtest du mehr RAM kaufen?"
 *
 * Gebt folgendes Sortiment aus:
 *
 * -------------------------------------------------------------
 * Nr.  Gegenstand                  Preis
 * -------------------------------------------------------------
 * 1    Heiltrank                   20 Gold
 * 2    Legendäres Schwert          40 Gold
 * 3    Magischer Schlüssel         30 Gold
 * 4    Nichts kaufen                0 Gold
 * -------------------------------------------------------------
 *
 * Fragt den Spieler, was er kaufen möchte.
 *
 * Überprüft, ob der Spieler genügend Gold besitzt.
 *
 * Bei einem erfolgreichen Kauf wird der Preis
 * vom aktuellen Gold abgezogen.
 *
 * Die Gegenstände haben folgende Auswirkungen:
 *
 * Heiltrank:
 * +30 Lebenspunkte, maximal jedoch 100.
 *
 * Legendäres Schwert:
 * +30 Angriffspunkte.
 * Der Name der aktuellen Waffe wird geändert.
 *
 * Magischer Schlüssel:
 * Der Spieler besitzt jetzt einen Schlüssel.
 *
 * Nichts kaufen:
 * Keine Veränderung.
 *
 * Bei zu wenig Gold erscheint:
 *
 * "ERROR 402: Dein Geldbeutel ist eine NullPointerException."
 *
 * Bei einer ungültigen Auswahl erscheint:
 *
 * "ERROR 404: Gegenstand nicht gefunden."
 *
 * Der Spieler darf nur einen Gegenstand auswählen.
 *
 * =============================================================
 * AUFGABE 4 - DER BOSSFIGHT (5 Minuten)
 * =============================================================
 *
 * Du erreichst das Schloss von Lord Exception.
 *
 * Vor dem Eingang steht ein gigantischer Troll.
 *
 * Der Troll besitzt 60 Lebenspunkte und trägt
 * eine Rüstung aus alten Windows-Updates.
 *
 * Er ruft:
 *
 * "Du kannst nicht vorbei!"
 *
 * Der Spieler hat drei Möglichkeiten:
 *
 * 1. Den Troll angreifen
 * 2. Den Troll bestechen
 * 3. Den Troll mit einem Passwort verwirren
 *
 * -------------------------------------------------------------
 * OPTION 1 - ANGREIFEN
 * -------------------------------------------------------------
 *
 * Wenn der Spieler mindestens 60 Angriffspunkte besitzt,
 * besiegt er den Troll ohne Schaden.
 *
 * Andernfalls verliert der Spieler 40 Lebenspunkte,
 * kann aber trotzdem am Troll vorbeilaufen,
 * sofern er noch Lebenspunkte besitzt.
 *
 * -------------------------------------------------------------
 * OPTION 2 - BESTECHEN
 * -------------------------------------------------------------
 *
 * Der Troll verlangt 40 Goldstücke.
 *
 * Wenn der Spieler genügend Gold besitzt, werden
 * 40 Goldstücke abgezogen und der Troll lässt ihn vorbei.
 *
 * Andernfalls bleibt der Weg versperrt.
 *
 * Ausgabe bei erfolgreicher Bestechung:
 *
 * "Der Troll hat deine Transaktion akzeptiert."
 * "Korruption erfolgreich installiert."
 *
 * -------------------------------------------------------------
 * OPTION 3 - DAS PASSWORT
 * -------------------------------------------------------------
 *
 * Fragt den Spieler nach einem geheimen Passwort.
 *
 * Das korrekte Passwort lautet:
 *
 * sudo
 *
 * Bei einem korrekten Passwort lässt der Troll
 * den Spieler passieren.
 *
 * Ausgabe:
 *
 * "sudo erfolgreich!"
 * "Troll.exe wurde beendet."
 *
 * Bei einem falschen Passwort bleibt der Weg versperrt.
 *
 * ACHTUNG:
 *
 * Nach nextInt() befindet sich möglicherweise noch
 * ein Zeilenrest im Scanner.
 *
 * Denkt an die nextLine()-Falle!
 *
 * -------------------------------------------------------------
 *
 * Speichert in einer boolean-Variable, ob der Spieler
 * am Troll vorbeigekommen ist.
 *
 * Eine ungültige Auswahl lässt den Weg versperrt.
 *
 * Wenn die Lebenspunkte auf 0 oder darunter fallen,
 * ist das Abenteuer sofort beendet.
 *
 * =============================================================
 * AUFGABE 5 - DIE GEHEIMNISVOLLE SCHATZKAMMER (5 Minuten)
 * =============================================================
 *
 * Wenn der Spieler den Troll überwunden hat und noch
 * lebt, erreicht er die Schatzkammer.
 *
 * In der Mitte des Raumes steht eine goldene Truhe.
 *
 * Über der Truhe befindet sich eine Inschrift:
 *
 * "Wer mich öffnen will, benötigt einen Schlüssel.
 *  Gewalt ist keine Lösung.
 *  Außer bei einem Drucker."
 *
 * Fragt den Spieler:
 *
 * Möchtest du die Schatztruhe öffnen? true/false
 *
 * Die Schatztruhe kann nur geöffnet werden, wenn:
 *
 * - Der Spieler sie öffnen möchte.
 * - Der Spieler einen Schlüssel besitzt.
 * - Der Spieler noch Lebenspunkte besitzt.
 *
 * Verwendet logische Operatoren.
 *
 * Wenn alle Bedingungen erfüllt sind:
 *
 * Der Spieler erhält 100 Goldstücke.
 * Der Spieler besitzt jetzt den legendären Schatz.
 *
 * Ausgabe:
 *
 * "LEGENDARY LOOT UNLOCKED!"
 *
 * In der Truhe befinden sich:
 *
 * - 100 Goldstücke
 * - Ein lebenslanger StackOverflow-Premiumzugang
 * - Das legendäre Artefakt: Fehlerfreier Java-Code
 *
 * Wenn der Spieler keinen Schlüssel besitzt:
 *
 * "ACCESS DENIED: Schlüssel erforderlich."
 *
 * Wenn der Spieler die Truhe nicht öffnen möchte:
 *
 * "Du lässt den Schatz zurück."
 * "Eine interessante finanzielle Entscheidung."
 *
 * =============================================================
 * AUFGABE 6 - DAS ENDE DES ABENTEUERS (5 Minuten)
 * =============================================================
 *
 * Bestimmt abhängig vom Zustand des Spielers,
 * welches Ende er erreicht hat.
 *
 * ENDE 1 - GAME OVER
 *
 * Wenn der Spieler keine Lebenspunkte mehr besitzt:
 *
 * "GAME OVER!"
 * "Dein Abenteuer wurde unerwartet beendet."
 * "Process finished with exit code 1."
 *
 * ENDE 2 - DAS LEGENDÄRE ENDE
 *
 * Wenn der Spieler noch lebt und den Schatz besitzt:
 *
 * "HERZLICHEN GLÜCKWUNSCH!"
 * "Du bist der legendäre Held von NullPointer!"
 *
 * ENDE 3 - DAS NORMALE ENDE
 *
 * Wenn der Spieler noch lebt und den Troll überwunden,
 * aber den Schatz nicht erhalten hat:
 *
 * "Du hast das Abenteuer überlebt."
 * "Leider hast du den legendären Schatz nicht gefunden."
 *
 * ENDE 4 - DAS PRAKTIKANTEN-ENDE
 *
 * Wenn der Spieler noch lebt, aber nicht am Troll
 * vorbeigekommen ist:
 *
 * "Du kehrst zur Taverne zurück."
 * "Ab morgen arbeitest du im IT-Support."
 *
 * Gebt anschließend einen Abschlussbericht aus.
 *
 * =============================================================
 * BEISPIEL EINES VOLLSTÄNDIGEN SPIELABLAUFS
 * =============================================================
 *
 *          THE LEGEND OF NULLPOINTER
 *               VERSION 1.0.0
 *
 * [OK] Spielwelt geladen
 * [OK] Drachen installiert
 * [OK] Bugs erfolgreich verteilt
 *
 * Wie lautet dein Name? Sir Java
 * Wie alt bist du? 25
 * Welche Klasse möchtest du spielen? Krieger
 *
 * Willkommen, Sir Java!
 *
 * Lebenspunkte: 100
 * Gold: 50
 * Waffe: Rostiges Schwert
 * Angriffspunkte: 30
 *
 * Du erreichst eine Kreuzung.
 *
 * 1. Dunkler Wald
 * 2. Verlassene Höhle
 * 3. Verdächtige Taverne
 *
 * Deine Entscheidung: 1
 *
 * Ein Wildschwein greift dich an!
 *
 * -20 Lebenspunkte
 * +30 Gold
 * Schlüssel gefunden!
 *
 * Du begegnest einem Händler.
 *
 * 1. Heiltrank            20 Gold
 * 2. Legendäres Schwert   40 Gold
 * 3. Magischer Schlüssel  30 Gold
 * 4. Nichts kaufen
 *
 * Deine Entscheidung: 2
 *
 * Legendäres Schwert gekauft!
 * +30 Angriffspunkte
 *
 * Du begegnest einem Troll.
 *
 * 1. Angreifen
 * 2. Bestechen
 * 3. Passwort eingeben
 *
 * Deine Entscheidung: 1
 *
 * Du besiegst den Troll!
 *
 * Möchtest du die Schatztruhe öffnen? true
 *
 * LEGENDARY LOOT UNLOCKED!
 * +100 Gold
 *
 * =============================================================
 *                     ABSCHLUSSBERICHT
 * =============================================================
 *
 * Name:              Sir Java
 * Alter:             25
 * Klasse:            Krieger
 * Waffe:             Legendäres Schwert
 * Lebenspunkte:      80
 * Angriffspunkte:    60
 * Gold:              140.0
 * Schlüssel:         true
 * Troll überwunden:  true
 * Schatz gefunden:    true
 *
 * STATUS: LEGENDÄRER HELD
 *
 * Du hast das Königreich NullPointer gerettet!
 *
 * Deine Belohnung:
 *
 * Ein neuer Jira-Task mit höchster Priorität.
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TESTFALL 1 - DER LEGENDÄRE KRIEGER
 *
 * Klasse: Krieger
 * Weg: 1
 * Einkauf: 2
 * Bossfight: 1
 * Schatztruhe öffnen: true
 *
 * Erwartung:
 * 80 Lebenspunkte, 140 Gold, Schatz gefunden.
 *
 * TESTFALL 2 - DER FRIEDLICHE MAGIER
 *
 * Klasse: Magier
 * Weg: 2
 * Einkauf: 3
 * Bossfight: 2
 * Schatztruhe öffnen: true
 *
 * Erwartung:
 * 90 Lebenspunkte, 130 Gold, Schatz gefunden.
 *
 * TESTFALL 3 - DER HACKER
 *
 * Klasse: Schurke
 * Weg: 1
 * Einkauf: 4
 * Bossfight: 3
 * Passwort: sudo
 * Schatztruhe öffnen: true
 *
 * Erwartung:
 * 80 Lebenspunkte, 180 Gold, Schatz gefunden.
 *
 * TESTFALL 4 - FALSCHES PASSWORT
 *
 * Bossfight: 3
 * Passwort: admin123
 *
 * Erwartung:
 * Weg versperrt, Praktikanten-Ende.
 *
 * TESTFALL 5 - KEIN SCHLÜSSEL
 *
 * Klasse: Magier
 * Weg: 2
 * Einkauf: 2
 * Bossfight: 1
 * Schatztruhe öffnen: true
 *
 * Erwartung:
 * Troll besiegt, aber Schatztruhe bleibt geschlossen.
 *
 * =============================================================
 * BONUS 1 - DER VERFLUCHTE NAME
 * =============================================================
 *
 * Wenn der Spieler "Lord Exception" heißt, erscheint:
 *
 * "WARNUNG: Der Endgegner hat sich selbst eingeloggt."
 * "Das Entwicklerteam ist verwirrt."
 *
 * Wenn der Spieler "Günther" heißt, erscheint:
 *
 * "Katze erkannt."
 * "Weltherrschaft wird vorbereitet."
 *
 * Günther erhält zusätzlich 50 Goldstücke.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * =============================================================
 * BONUS 2 - DAS GEHEIME RÄTSEL
 * =============================================================
 *
 * Vor der Schatzkammer erscheint eine sprechende Gummiente.
 *
 * Sie stellt folgende Frage:
 *
 * "Was ist schwerer?"
 *
 * 1. Ein Kilogramm Gold
 * 2. Ein Kilogramm Federn
 * 3. Beides ist gleich schwer
 * 4. Java verstehen
 *
 * Bei Antwort 3 erhält der Spieler 20 Goldstücke.
 *
 * Bei Antwort 4 erscheint:
 *
 * "Emotional korrekt. Physikalisch leider falsch."
 *
 * =============================================================
 * BONUS 3 - DER SCHWIERIGKEITSGRAD
 * =============================================================
 *
 * Fragt den Spieler zu Beginn nach dem Schwierigkeitsgrad.
 *
 * 1. Einfach
 * 2. Normal
 * 3. Schwer
 * 4. Java Enterprise Edition
 *
 * Abhängig von der Auswahl ändern sich die Startwerte.
 *
 * -------------------------------------------------------------
 * Schwierigkeit          Lebenspunkte       Gold
 * -------------------------------------------------------------
 * Einfach                100                100
 * Normal                 100                 50
 * Schwer                  60                 25
 * Java Enterprise         30                  0
 * -------------------------------------------------------------
 *
 * Bei einer ungültigen Auswahl wird Normal verwendet.
 *
 * =============================================================
 * BONUS 4 - DAS PERSÖNLICHE HELDENMOTTO
 * =============================================================
 *
 * Fragt den Spieler am Ende nach seinem Heldenmotto.
 *
 * Das Motto darf aus mehreren Wörtern bestehen.
 *
 * Beispiel:
 *
 * "Ich habe keine Bugs, nur überraschende Features."
 *
 * Verwendet nextLine() und gebt das Motto im
 * Abschlussbericht aus.
 *
 * =============================================================
 * BONUS 5 - DAS ALTERNATIVE ENDE
 * =============================================================
 *
 * Wenn der Spieler den Schatz gefunden hat UND
 * mindestens 150 Goldstücke besitzt, erhält er
 * ein zusätzliches Ende.
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * Du kaufst das Königreich NullPointer.
 * Du entlässt Lord Exception.
 * Du führst die Vier-Tage-Woche ein.
 * Du verbietest Meetings vor 10 Uhr.
 *
 * Alle Entwickler feiern dich.
 *
 * =============================================================
 * HINWEISE
 * =============================================================
 *
 * Ihr benötigt ausschließlich bisher behandelte Themen:
 *
 * - Scanner
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Stringvergleiche
 *
 * Ihr benötigt KEINE Arrays.
 * Ihr benötigt KEINE Schleifen.
 * Ihr benötigt KEINE selbst geschriebenen Methoden.
 * Ihr benötigt KEINE Zufallszahlen.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Eine Exception-Behandlung ist noch nicht erforderlich.
 *
 * Achtet darauf, dass Änderungen an Lebenspunkten,
 * Gold und Ausrüstung dauerhaft in den entsprechenden
 * Variablen gespeichert werden.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG, ABENTEURER!
 * =============================================================
 *
 * Möge euer Code kompilieren.
 * Mögen eure Variablen niemals uninitialisiert sein.
 * Mögen eure Bedingungen niemals versehentlich true sein.
 *
 * Und denkt immer daran:
 *
 * Der wahre Endgegner ist nicht Lord Exception.
 *
 * Es ist das fehlende Semikolon.
 *
 * =============================================================
 */
}
