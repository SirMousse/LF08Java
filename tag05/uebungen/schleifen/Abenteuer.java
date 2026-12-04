package tag05.uebungen.schleifen;
import java.util.Scanner;
public class Abenteuer {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
         * =====================================================
         *         DER TEMPEL DES VERLORENEN SEMIKOLONS
         * =====================================================
         *
         * Bearbeitungszeit: 45 Minuten
         *
         * Tief im Dschungel liegt ein uralter Tempel.
         * Der Legende nach befindet sich dort das mächtigste
         * Artefakt der Informatikgeschichte:
         *
         * DAS GOLDENE SEMIKOLON
         *
         * Wer es besitzt, kann angeblich Java-Code schreiben,
         * der bereits beim ersten Versuch funktioniert.
         *
         * Seit Jahrhunderten versuchen Abenteurer,
         * dieses Artefakt zu finden.
         *
         * Die meisten scheiterten an Fallen, Monstern
         * oder falsch gesetzten geschweiften Klammern.
         *
         * Dein treuer Begleiter ist Günther, eine Katze
         * mit 0 Motivation und 100 Punkten Selbstbewusstsein.
         *
         * Deine Ausrüstung:
         *
         * - Ein Laptop mit 12 % Akku
         * - Ein rostiges Schwert
         * - Eine fragwürdige Schatzkarte
         * - Java-Grundkenntnisse
         * - Günther (nicht freiwillig)
         *
         * Deine Mission:
         * Betritt den Tempel und finde das goldene Semikolon!
         */


        // =====================================================
        // LEVEL 1 – FLUCHT VOR DER RIESIGEN STEINKUGEL
        // Schwierigkeit: ★☆☆☆☆ | 3 Minuten
        // =====================================================

        System.out.println("\n=== DIE FLUCHT BEGINNT ===");

        /*
         * Du hast versehentlich einen goldenen Thunfisch
         * von einem Altar genommen.
         *
         * Eine riesige Steinkugel rollt auf dich zu.
         * Du hast noch fünf Sekunden Zeit.
         *
         * Aufgaben:
         *
         * 1. Erstelle eine while-Schleife.
         * 2. Zähle von 5 bis 1 herunter.
         * 3. Gib nach der Schleife eine Erfolgsmeldung aus.
         *
         * Erwartete Ausgabe:
         *
         * Steinkugel erreicht dich in: 5
         * Steinkugel erreicht dich in: 4
         * Steinkugel erreicht dich in: 3
         * Steinkugel erreicht dich in: 2
         * Steinkugel erreicht dich in: 1
         *
         * DU BIST ENTKOMMEN!
         *
         * Günther hat sich keinen Millimeter bewegt.
         * Die Steinkugel ist freiwillig ausgewichen.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 2 – DAS RÄTSEL DER ANTIKEN TÜR
        // Schwierigkeit: ★★☆☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== DIE VERSIEGELTE TEMPELTÜR ===");

        /*
         * Eine gewaltige Steintür versperrt den Eingang.
         *
         * Auf der Tür befindet sich folgende Inschrift:
         *
         * "Was ist die Antwort auf das Leben,
         *  das Universum und den ganzen Rest?"
         *
         * Die richtige Antwort lautet natürlich 42.
         *
         * Aufgaben:
         *
         * 1. Frage den Benutzer nach einer Zahl.
         * 2. Verwende eine do-while-Schleife.
         * 3. Wiederhole die Abfrage, bis 42 eingegeben wurde.
         * 4. Zähle die Anzahl der benötigten Versuche.
         * 5. Gib nach erfolgreicher Eingabe die Versuche aus.
         * 6. Bei mehr als 3 Versuchen soll eine zusätzliche
         *    Beleidigung durch die magische Tür erscheinen.
         *
         * Beispiel:
         *
         * Deine Antwort: 7
         * Falsch! Die Tür bleibt geschlossen.
         *
         * Deine Antwort: 404
         * ANSWER NOT FOUND!
         *
         * Deine Antwort: 42
         * Die antike Tür öffnet sich.
         * Benötigte Versuche: 3
         *
         * Warnung bei mehr als 3 Versuchen:
         *
         * Tür: Ich bin seit 4000 Jahren hier.
         * Tür: Du bist bisher mein dümmster Besucher.
         *
         * Günther hat währenddessen einen Mittagsschlaf gemacht.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 3 – INVENTORY MANAGEMENT SYSTEM
        // Schwierigkeit: ★★☆☆☆ | 7 Minuten
        // =====================================================

        System.out.println("\n=== DEIN ABENTEURER-INVENTAR ===");

        /*
         * Hinter der Tür befindet sich eine Ausrüstungskammer.
         *
         * Du darfst Gegenstände für dein Abenteuer mitnehmen.
         *
         * Dein Rucksack wurde von einem Spieleentwickler
         * programmiert und besitzt deshalb eine begrenzte
         * Anzahl an Inventarplätzen.
         *
         * Aufgaben:
         *
         * 1. Frage nach der gewünschten Anzahl an Gegenständen.
         * 2. Erlaube ausschließlich Werte zwischen 1 und 10.
         * 3. Wiederhole die Abfrage bei ungültiger Anzahl.
         * 4. Erstelle ein String-Array mit passender Größe.
         * 5. Frage mithilfe einer for-Schleife alle Gegenstände ab.
         * 6. Speichere die Gegenstände im Array.
         * 7. Gib das Inventar mit einer for-each-Schleife aus.
         *
         * Beispiel:
         *
         * Anzahl der Gegenstände: 6
         *
         * Gegenstand 1: Schwert
         * Gegenstand 2: Heiltrank
         * Gegenstand 3: Verfluchter Ring
         * Gegenstand 4: Fackel
         * Gegenstand 5: Thunfisch
         * Gegenstand 6: Seil
         *
         * === DEIN INVENTAR ===
         *
         * Schwert
         * Heiltrank
         * Verfluchter Ring
         * Fackel
         * Thunfisch
         * Seil
         *
         * Inventar erfolgreich befüllt!
         *
         * Günther hat ausschließlich Interesse an Slot 5.
         *
         * Tipp:
         * Denke an den Zeilenumbruch nach nextInt().
         *
         * WICHTIG:
         * Das Inventar wird in den nächsten Leveln benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 4 – CURSED ITEM DETECTED
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== MAGISCHE INVENTARKONTROLLE ===");

        /*
         * Ein alter Zauberer warnt dich vor verfluchten
         * Gegenständen.
         *
         * Besonders gefährlich ist der Gegenstand
         * "Verfluchter Ring".
         *
         * Der letzte Besitzer hat versucht, damit einen
         * Drucker unter Linux einzurichten.
         *
         * Er wurde nie wieder gesehen.
         *
         * Aufgaben:
         *
         * 1. Durchsuche dein Inventar aus Level 3.
         * 2. Gib jeden überprüften Gegenstand aus.
         * 3. Ignoriere Groß- und Kleinschreibung.
         * 4. Gib einen Alarm aus, wenn der verfluchte Ring
         *    gefunden wird.
         * 5. Beende die Suche sofort mit break.
         * 6. Gib Entwarnung, falls kein Ring gefunden wurde.
         *
         * Verwende zusätzlich eine boolean-Variable.
         *
         * Beispiel:
         *
         * Überprüfe: Schwert
         * Überprüfe: Heiltrank
         * Überprüfe: Verfluchter Ring
         *
         * !!! VERFLUCHTER GEGENSTAND ENTDECKT !!!
         *
         * CURSED_ITEM_EXCEPTION
         *
         * Zauberer: Wer nimmt so etwas freiwillig mit?
         * Günther: Anfänger.
         *
         * Falls kein Ring gefunden wurde:
         *
         * Inventar ist frei von dunkler Magie.
         * Windows Defender vergibt 5 von 5 Sternen.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 5 – LOOT, GOLD UND FRAGWÜRDIGE GESCHÄFTE
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== DER HÄNDLER DES VERTRAUENS ===");

        /*
         * Ein mysteriöser Händler erscheint.
         *
         * Er trägt einen langen Mantel und behauptet,
         * sämtliche Gegenstände seien völlig legal erworben.
         *
         * Er möchte dein Inventar bewerten.
         *
         * Gegenstandswerte:
         *
         * Schwert:          50 Gold
         * Heiltrank:        20 Gold
         * Fackel:           10 Gold
         * Seil:             15 Gold
         * Thunfisch:       100 Gold
         * Verfluchter Ring: unverkäuflich
         * Alles andere:     5 Gold
         *
         * Günther hat den Thunfischpreis persönlich festgelegt.
         *
         * Aufgaben:
         *
         * 1. Verwende eine for-each-Schleife.
         * 2. Überspringe verfluchte Ringe mit continue.
         * 3. Ermittle den Wert jedes Gegenstandes.
         * 4. Ignoriere Groß- und Kleinschreibung.
         * 5. Berechne den Gesamtwert des Inventars.
         * 6. Zähle die handelbaren Gegenstände.
         * 7. Zähle die unverkäuflichen Gegenstände.
         *
         * Beispiel:
         *
         * Schwert: 50 Gold
         * Heiltrank: 20 Gold
         * Verfluchter Ring wird übersprungen!
         * Fackel: 10 Gold
         * Thunfisch: 100 Gold
         * Seil: 15 Gold
         *
         * Handelbare Gegenstände: 5
         * Unverkäufliche Gegenstände: 1
         * Gesamtwert: 195 Gold
         *
         * Händler: Für den Thunfisch biete ich 100 Gold.
         * Günther: Für diese Beleidigung verlange ich 200.
         *
         * WICHTIG:
         * Die Gegenstände werden nur bewertet, nicht verkauft.
         * Der Gesamtwert wird später für die Endwertung benötigt.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 6 – SURVIVAL MODE: DIE VERFLUCHTE WÜSTE
        // Schwierigkeit: ★★★★☆ | 8 Minuten
        // =====================================================

        System.out.println("\n=== DIE REISE DURCH DIE WÜSTE ===");

        /*
         * Um den Tempel zu erreichen, musst du eine
         * gefährliche Wüste durchqueren.
         *
         * Du startest mit folgenden Werten:
         *
         * Lebenspunkte: 100
         * Wasservorrat:  50 Liter
         *
         * Pro Reisetag werden 4 Liter Wasser benötigt.
         *
         * Zusätzliche Ereignisse:
         *
         * Jeden dritten Tag:
         * Ein Sandsturm verursacht 15 Schadenspunkte.
         *
         * Jeden fünften Tag:
         * Günther verbraucht zusätzlich 3 Liter Wasser,
         * um sich ein luxuriöses Katzenbad zu gönnen.
         *
         * Treffen beide Ereignisse am selben Tag ein,
         * müssen beide berücksichtigt werden.
         *
         * Aufgaben:
         *
         * 1. Erstelle Variablen für Lebenspunkte und Wasser.
         * 2. Frage nach der Anzahl der geplanten Reisetage.
         * 3. Erlaube ausschließlich Werte zwischen 1 und 30.
         * 4. Simuliere die Reise mithilfe einer for-Schleife.
         * 5. Berechne den vollständigen täglichen Wasserbedarf.
         * 6. Prüfe VOR dem Verbrauch, ob genügend Wasser da ist.
         * 7. Ziehe den Wasserverbrauch vom Vorrat ab.
         * 8. Berücksichtige den Schaden durch Sandstürme.
         * 9. Gib nach jedem Tag Wasser und Lebenspunkte aus.
         * 10. Beende die Reise mit break, wenn nicht genügend
         *     Wasser vorhanden ist oder die Lebenspunkte 0
         *     erreichen.
         * 11. Zähle die erfolgreich überlebten Reisetage.
         *
         * Ein Tag gilt nur dann als überlebt, wenn du am
         * Ende des Tages noch Lebenspunkte besitzt.
         *
         * Wasser und Lebenspunkte dürfen niemals negativ sein.
         *
         * Tipp: Modulo (%)
         *
         * Beispiel:
         *
         * Tag 1 | Wasser: 46 | LP: 100
         * Tag 2 | Wasser: 42 | LP: 100
         *
         * SANDSTURM! Du verlierst 15 Lebenspunkte.
         * Tag 3 | Wasser: 38 | LP: 85
         *
         * Tag 4 | Wasser: 34 | LP: 85
         *
         * Günther hat ein Schaumbad genommen!
         * Tag 5 | Wasser: 27 | LP: 85
         *
         * SANDSTURM! Du verlierst 15 Lebenspunkte.
         * Tag 6 | Wasser: 23 | LP: 70
         *
         * ... usw.
         *
         * === REISEBERICHT ===
         *
         * Überlebte Tage: ...
         * Verbleibendes Wasser: ...
         * Verbleibende Lebenspunkte: ...
         *
         * Günther bewertet die Reise mit 1 von 5 Sternen.
         * Begründung: Zu viel Sand, zu wenig Thunfisch.
         *
         * WICHTIG:
         * Die Lebenspunkte werden im nächsten Level benötigt.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 7 – FINAL BOSS: DER TEMPEL DER ENDLOSSCHLEIFEN
        // Schwierigkeit: ★★★★★ | 12 Minuten
        // =====================================================

        System.out.println("\n=== DER VERLORENE TEMPEL ===");

        /*
         * Du hast den legendären Tempel erreicht.
         *
         * Der Tempel wurde von einem antiken Entwickler
         * entworfen, der keine Dokumentation hinterlassen hat.
         *
         * Der Tempel besteht aus 4 Ebenen mit je 5 Kammern.
         * Insgesamt gibt es 20 Kammern.
         *
         * Falls du keine Lebenspunkte mehr besitzt, darfst du
         * den Tempel nicht betreten.
         *
         * In diesem Fall erscheint:
         *
         * GAME OVER!
         * Günther sucht sich einen neuen Praktikanten.
         *
         *
         * TEMPELKARTE:
         *
         * Ebene 1, Kammer 2: Pfeilfalle
         * Ebene 1, Kammer 4: Schatztruhe
         * Ebene 2, Kammer 3: Skelett
         * Ebene 2, Kammer 5: Heilbrunnen
         * Ebene 3, Kammer 1: Pfeilfalle
         * Ebene 3, Kammer 4: Schatztruhe
         * Ebene 4, Kammer 2: Günthers Privatkammer
         * Ebene 4, Kammer 5: Endgegner
         *
         * Alle anderen Kammern sind leer und sicher.
         *
         *
         * EREIGNISSE:
         *
         * Pfeilfalle:
         * -10 Lebenspunkte
         *
         * Skelett:
         * -20 Lebenspunkte
         * +30 Gold
         *
         * Schatztruhe:
         * +50 Gold
         *
         * Heilbrunnen:
         * +25 Lebenspunkte, maximal jedoch 100
         *
         * Günthers Privatkammer:
         * Betreten strengstens verboten!
         * Überspringe die Kammer mit continue.
         *
         * Endgegner:
         * -30 Lebenspunkte
         * Bei erfolgreichem Überleben erhältst du 200 Gold
         * und das goldene Semikolon.
         *
         *
         * AUFGABEN:
         *
         * 1. Verwende zwei verschachtelte for-Schleifen.
         * 2. Durchlaufe alle Ebenen und Kammern.
         * 3. Gib beim Betreten einer Ebene eine Meldung aus.
         * 4. Verarbeite die Ereignisse mithilfe von Bedingungen.
         * 5. Aktualisiere Lebenspunkte und gefundenes Gold.
         * 6. Zähle die tatsächlich betretenen Kammern.
         * 7. Zähle die ausgelösten Fallen.
         * 8. Zähle die besiegten Gegner.
         * 9. Zähle die gefundenen Schatztruhen.
         * 10. Überspringe Günthers Kammer mit continue.
         * 11. Beende die gesamte Erkundung, sobald deine
         *     Lebenspunkte 0 erreichen.
         * 12. Verwende eine boolean-Variable, um zu speichern,
         *     ob das goldene Semikolon gefunden wurde.
         *
         * Gold und besiegte Gegner werden nur gutgeschrieben,
         * wenn du die jeweilige Begegnung überlebst.
         *
         * Lebenspunkte dürfen weder negativ noch größer
         * als 100 werden.
         *
         * ACHTUNG:
         * Ein break beendet nur die aktuelle Schleife!
         *
         * Überlege, wie du auch die äußere Schleife
         * beenden kannst, wenn der Spieler stirbt.
         *
         *
         * BEISPIELAUSGABE:
         *
         * Betrete Ebene 1
         *
         * Ebene 1 | Kammer 1: Sicher
         *
         * Ebene 1 | Kammer 2: PFEILFALLE!
         * Du verlierst 10 Lebenspunkte.
         *
         * Ebene 1 | Kammer 3: Sicher
         *
         * Ebene 1 | Kammer 4: SCHATZTRUHE!
         * Du erhältst 50 Gold.
         *
         * Ebene 1 | Kammer 5: Sicher
         *
         * ... usw.
         *
         * Ebene 4 | Kammer 2: ACCESS DENIED!
         * Günther hat diesen Bereich gesperrt.
         *
         * Ebene 4 | Kammer 5:
         *
         * !!! FINAL BOSS ENTDECKT !!!
         *
         * Der Wächter der fehlenden Semikolons erscheint.
         *
         * Boss: Dein Code kompiliert nicht!
         * Du: Bei mir funktioniert es aber!
         *
         * Du verlierst 30 Lebenspunkte.
         *
         * Bei erfolgreichem Überleben:
         *
         * BOSS BESIEGT!
         * Du erhältst 200 Gold.
         * Das goldene Semikolon wurde gefunden!
         *
         * ACHIEVEMENT UNLOCKED!
         * "The Last Java Bender"
         *
         *
         * === ABSCHLIESSENDER ABENTEUERBERICHT ===
         *
         * Betretene Kammern: ...
         * Ausgelöste Fallen: ...
         * Besiegte Gegner: ...
         * Gefundene Schatztruhen: ...
         * Gefundenes Gold: ...
         * Verbleibende Lebenspunkte: ...
         * Goldenes Semikolon gefunden: ...
         *
         *
         * BERECHNE DEINEN FINALEN SCORE:
         *
         * Inventarwert aus Level 5
         * + gefundenes Gold
         * + verbleibende Lebenspunkte
         * + 500 Bonuspunkte, falls das Semikolon gefunden wurde
         *
         *
         * BEWERTUNG:
         *
         * Ab 1000 Punkten:
         * LEGENDÄRER ABENTEURER
         *
         * Ab 700 Punkten:
         * ERFAHRENER SCHATZJÄGER
         *
         * Ab 400 Punkten:
         * SOLIDER DUNGEON-PRAKTIKANT
         *
         * Unter 400 Punkten:
         * NPC MIT ENTWICKLUNGSPOTENZIAL
         *
         * Falls du gestorben bist:
         * GAME OVER – unabhängig vom erreichten Score.
         *
         * Günther erhält selbstverständlich sämtliche Schätze.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // BONUSLEVEL – NEW GAME PLUS: RPG NIGHTMARE MODE
        // Schwierigkeit: ★★★★★★
        // =====================================================

        /*
         * Du hast noch Zeit?
         *
         * Dann entwickle ein interaktives Abenteuer-Menü.
         *
         * === ADVENTURE OPERATING SYSTEM ===
         *
         * [1] Inventar anzeigen
         * [2] Charakterstatus anzeigen
         * [3] Beim Händler einen Heiltrank kaufen
         * [4] Heiltrank benutzen
         * [5] Gegen ein Monster kämpfen
         * [6] Günther füttern
         * [0] Abenteuer beenden
         *
         * Deine Auswahl:
         *
         *
         * ALLGEMEINE ANFORDERUNGEN:
         *
         * - Das Menü wird nach jeder Aktion erneut angezeigt.
         * - Verwende eine Schleife und Bedingungen.
         * - Fange ungültige Menünummern ab.
         * - Verwende die bisherigen Lebenspunkte und Goldwerte.
         * - Starte mit 0 zusätzlichen Heiltränken.
         * - Gold und Heiltränke dürfen niemals negativ werden.
         * - Lebenspunkte dürfen maximal 100 betragen.
         * - Das Programm endet bei Auswahl 0 oder beim Tod.
         *
         *
         * FUNKTION 3 – HEILTRANK KAUFEN:
         *
         * Ein Heiltrank kostet 20 Gold.
         *
         * Prüfe, ob genügend Gold vorhanden ist.
         * Ziehe das Gold ab und erhöhe die Anzahl der Tränke.
         *
         * Händler: Keine Rückgabe. Keine Garantie.
         * Händler: Möglicherweise Nebenwirkungen.
         *
         *
         * FUNKTION 4 – HEILTRANK BENUTZEN:
         *
         * Ein Heiltrank regeneriert 30 Lebenspunkte.
         * Dabei wird ein Heiltrank verbraucht.
         *
         * Prüfe vorher, ob ein Heiltrank vorhanden ist.
         * Bei vollen Lebenspunkten wird kein Trank verbraucht.
         *
         *
         * FUNKTION 5 – MONSTERKAMPF:
         *
         * Ein Goblin erscheint.
         *
         * Goblin-Lebenspunkte: 60
         * Dein Angriff:        20 Schaden
         * Goblin-Angriff:      10 Schaden
         *
         * Verwende eine zusätzliche while-Schleife.
         *
         * In jeder Kampfrunde greifst du zuerst an.
         * Der Goblin greift nur an, wenn er noch lebt.
         *
         * Gib nach jeder Runde die Lebenspunkte aus.
         *
         * Der Kampf endet, sobald einer von euch
         * keine Lebenspunkte mehr besitzt.
         *
         * Bei einem Sieg erhältst du 50 Gold.
         *
         * Beispiel:
         *
         * === KAMPF GEGEN GOBLIN ===
         *
         * Runde 1
         * Du verursachst 20 Schaden.
         * Goblin verursacht 10 Schaden.
         *
         * Deine LP: 90
         * Goblin LP: 40
         *
         * Runde 2
         * Deine LP: 80
         * Goblin LP: 20
         *
         * Runde 3
         * Goblin LP: 0
         *
         * GOBLIN BESIEGT!
         * Du erhältst 50 Gold.
         *
         * Goblin.exe wurde erfolgreich beendet.
         *
         *
         * FUNKTION 6 – GÜNTHER FÜTTERN:
         *
         * Eine Dose Thunfisch kostet 15 Gold.
         *
         * Prüfe, ob genügend Gold vorhanden ist.
         * Zähle die erfolgreichen Fütterungen.
         *
         * Nach fünf erfolgreichen Fütterungen erscheint
         * einmalig das geheime Achievement:
         *
         * ACHIEVEMENT UNLOCKED!
         * "The Legendary Can Opener"
         *
         * Günther hat dich als Haustier akzeptiert.
         * Deine Abenteuerkarriere ist damit offiziell beendet.
         * Das Menü darf trotzdem weiter benutzt werden.
         *
         *
         * BEIM BEENDEN:
         *
         * Speichere Charakterdaten ...
         * Speichere Inventar ...
         * Speichere Spielstand ...
         *
         * ERROR: Günther sitzt auf der Tastatur.
         *
         * Spielstand möglicherweise gespeichert.
         * Viel Glück beim nächsten Start.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // ENDE DES ABENTEUERS
        // =====================================================

        scanner.close();

        /*
         * =====================================================
         * ERLAUBTE FÄHIGKEITEN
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
         * - Eine RTX 5090
         * - Mikrotransaktionen
         * - Ein Battle Pass
         * - Drei kostenpflichtige DLCs
         * - Ein Ubisoft-Konto
         *
         * =====================================================
         * ACHIEVEMENTS FÜR ENTWICKLER
         * =====================================================
         *
         * "Hello Dungeon"
         * Erste funktionierende Schleife.
         *
         * "Password Wizard"
         * Erfolgreiche Eingabevalidierung.
         *
         * "Array Archaeologist"
         * Funktionierendes Inventar.
         *
         * "Break the System"
         * break korrekt eingesetzt.
         *
         * "Skip Happens"
         * continue korrekt eingesetzt.
         *
         * "Loopception"
         * Verschachtelte Schleifen erfolgreich verwendet.
         *
         * "It Works on My Machine"
         * Das Programm funktioniert nur auf deinem Rechner.
         *
         * "The Chosen One"
         * Das gesamte Programm funktioniert fehlerfrei.
         *
         * =====================================================
         *
         * Viel Erfolg, Abenteurer!
         *
         * Mögen deine Lebenspunkte niemals 0 erreichen,
         * deine Arrays niemals außerhalb ihrer Grenzen liegen
         * und deine Schleifen niemals unendlich laufen.
         *
         * Günther glaubt nicht an dich.
         *
         * Aber der Compiler gibt dir zumindest eine Chance.
         *
         * =====================================================
         */

    }
}


