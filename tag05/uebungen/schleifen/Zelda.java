package tag05.uebungen.schleifen;


import java.util.Scanner;

public class Zelda {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
         * =====================================================
         *          THE LEGEND OF ZELDA – BREATH OF THE LOOP
         *                 TEARS OF THE COMPILER
         * =====================================================
         *
         * Bearbeitungszeit: 45 Minuten
         *
         * Nach 100 Jahren erwacht Link im Schrein des Lebens.
         *
         * Eine mysteriöse Stimme spricht zu ihm:
         *
         * "Link ... erwache ... Hyrule braucht dich ..."
         *
         * Link öffnet die Augen.
         *
         * Vor ihm liegt ein Laptop mit installiertem IntelliJ.
         *
         * Zelda hat während seiner Abwesenheit das gesamte
         * Königreich digitalisiert.
         *
         * Leider wurde Ganondorf zum Systemadministrator.
         *
         * Die aktuelle Situation:
         *
         * - Das Master-Schwert benötigt ein Firmware-Update.
         * - Die Krogs haben 900 Support-Tickets eröffnet.
         * - Die Bokblins betreiben einen Discord-Server.
         * - Die Schreine befinden sich im Wartungsmodus.
         * - Epona wurde durch einen E-Scooter ersetzt.
         *
         * Günther, der legendäre Kater von Hyrule,
         * besitzt inzwischen sämtliche Futtergeschäfte.
         *
         * Das Triforce besteht neuerdings aus:
         *
         * - Mut
         * - Weisheit
         * - Funktionierenden Schleifen
         *
         * Deine Mission:
         *
         * Rette Hyrule, besiege Ganondorf und verhindere,
         * dass Günther ein kostenpflichtiges Abo einführt.
         *
         * IT'S DANGEROUS TO GO ALONE!
         * TAKE THIS SCANNER!
         */


        // =====================================================
        // LEVEL 1 – LINK.EXE WIRD GESTARTET
        // Schwierigkeit: ★☆☆☆☆ | 3 Minuten
        // =====================================================

        System.out.println("\n=== SCHREIN DES LEBENS ===");

        /*
         * Link befindet sich noch im Tiefschlaf.
         *
         * Der Shiekah-Stein benötigt fünf Sekunden,
         * um sein Betriebssystem zu starten.
         *
         * Aufgaben:
         *
         * 1. Erstelle eine while-Schleife.
         * 2. Zähle von 5 bis 1 herunter.
         * 3. Gib anschließend eine Startmeldung aus.
         *
         * Erwartete Ausgabe:
         *
         * Link erwacht in: 5
         * Link erwacht in: 4
         * Link erwacht in: 3
         * Link erwacht in: 2
         * Link erwacht in: 1
         *
         * LINK.EXE SUCCESSFULLY STARTED!
         *
         * Lade Heldentunika ...
         * Lade Master-Schwert ...
         * Lade Kommunikationsfähigkeit ...
         *
         * ERROR: Sprachmodul nicht gefunden.
         *
         * Link: HYAAAH!
         *
         * Günther: Sehr überzeugendes Bewerbungsgespräch.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 2 – DER SCHREIN DER VERGESSENEN PASSWÖRTER
        // Schwierigkeit: ★★☆☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== SHIEKAH-AUTHENTIFIZIERUNG ===");

        /*
         * Der Ausgang des Schreins ist verschlossen.
         *
         * Um ihn zu öffnen, muss Link den richtigen
         * Zugangscode eingeben.
         *
         * Der korrekte Code lautet 1986.
         *
         * Warum 1986?
         * Ein echter Zelda-Nerd weiß Bescheid.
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
         * Zugangscode: 42
         * Falsches Universum, Link.
         *
         * Zugangscode: 1986
         * SCHREIN GEÖFFNET!
         *
         * Benötigte Versuche: 3
         *
         * Warnung bei mehr als 3 Versuchen:
         *
         * Zelda: Du hast 100 Jahre geschlafen.
         * Zelda: Und nicht einmal das Passwort gelernt?
         *
         * Navi: HEY! LISTEN!
         * Navi: HEY! LISTEN!
         * Navi: HEY! LISTEN!
         *
         * Günther sucht bereits nach der Stummschalttaste.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 3 – INVENTORY OF THE WILD
        // Schwierigkeit: ★★☆☆☆ | 7 Minuten
        // =====================================================

        System.out.println("\n=== LINKS INVENTAR ===");

        /*
         * Link muss seine Ausrüstung zusammenstellen.
         *
         * Leider hat Nintendo die Anzahl der Inventarplätze
         * begrenzt, damit Link nicht 400 Schwerter mitnimmt.
         *
         * Günther bietet zusätzliche Inventarplätze an.
         *
         * Preis: 999 Rubine pro Platz.
         * Natürlich als monatliches Abonnement.
         *
         * Aufgaben:
         *
         * 1. Frage nach der Anzahl der Gegenstände.
         * 2. Erlaube ausschließlich Werte zwischen 1 und 10.
         * 3. Wiederhole die Abfrage bei ungültiger Anzahl.
         * 4. Erstelle ein String-Array für Gegenstandsnamen.
         * 5. Erstelle ein int-Array für die jeweilige Anzahl.
         * 6. Befülle beide Arrays mit einer for-Schleife.
         * 7. Die Anzahl jedes Gegenstandes muss größer als 0 sein.
         * 8. Wiederhole ungültige Mengeneingaben.
         * 9. Gib das vollständige Inventar aus.
         *
         * Beispiel:
         *
         * Anzahl der Inventarplätze: 6
         *
         * Gegenstand 1: Master-Schwert
         * Menge: 1
         *
         * Gegenstand 2: Apfel
         * Menge: 5
         *
         * Gegenstand 3: Heiltrank
         * Menge: 2
         *
         * Gegenstand 4: Verfluchter Krog
         * Menge: 1
         *
         * Gegenstand 5: Pfeil
         * Menge: 10
         *
         * Gegenstand 6: Thunfisch
         * Menge: 3
         *
         * === INVENTAR ===
         *
         * Master-Schwert x1
         * Apfel x5
         * Heiltrank x2
         * Verfluchter Krog x1
         * Pfeil x10
         * Thunfisch x3
         *
         * INVENTAR ERFOLGREICH GESPEICHERT!
         *
         * Link steckt alles in seine Hosentasche.
         *
         * Die Gesetze der Physik wurden deaktiviert.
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
        // LEVEL 4 – YAHAHA! YOU FOUND ME!
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== KROG-SICHERHEITSSCAN ===");

        /*
         * Ein verfluchter Krog hat sich in Links
         * Inventar versteckt.
         *
         * Seitdem hört Link alle drei Sekunden:
         *
         * "YAHAHA! DU HAST MICH GEFUNDEN!"
         *
         * Selbst Ganondorf empfindet das als Folter.
         *
         * Aufgaben:
         *
         * 1. Durchsuche das Namensarray aus Level 3.
         * 2. Gib jeden überprüften Gegenstand aus.
         * 3. Suche nach "Verfluchter Krog".
         * 4. Ignoriere Groß- und Kleinschreibung.
         * 5. Gib bei einem Treffer auch die Menge aus.
         * 6. Beende die Suche sofort mit break.
         * 7. Speichere den Treffer in einer boolean-Variable.
         * 8. Gib Entwarnung, falls kein Krog gefunden wurde.
         *
         * Beispiel:
         *
         * Überprüfe: Master-Schwert
         * Überprüfe: Apfel
         * Überprüfe: Heiltrank
         * Überprüfe: Verfluchter Krog
         *
         * !!! KROG ENTDECKT !!!
         *
         * Gefundene Krogs im Inventarplatz: 1
         *
         * YAHAHA!
         *
         * KOROK_IN_BACKPACK_EXCEPTION
         *
         * Link fragt sich, warum er nicht einfach
         * ein normales Rollenspiel spielen konnte.
         *
         * Falls kein Krog gefunden wurde:
         *
         * Inventar ist frei von nervigen Waldgeistern.
         *
         * Navi: HEY! LISTEN!
         *
         * Link: Nicht schon wieder ...
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 5 – RUBIES, LOOT AND CAPITALISM
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== GÜNTHERS ITEM-SHOP ===");

        /*
         * Link trifft auf einen mysteriösen Händler.
         *
         * Es ist Günther mit einem falschen Schnurrbart.
         *
         * Er möchte Links Inventar bewerten.
         *
         * Folgende Preise gelten pro Stück:
         *
         * Master-Schwert:   200 Rubine
         * Apfel:              5 Rubine
         * Heiltrank:         30 Rubine
         * Pfeil:              2 Rubine
         * Thunfisch:         50 Rubine
         * Verfluchter Krog: unverkäuflich
         * Alles andere:     10 Rubine
         *
         * Günther behauptet, die Preise seien marktüblich.
         * Günther ist allerdings auch der gesamte Markt.
         *
         * Aufgaben:
         *
         * 1. Durchlaufe beide Arrays mit einer for-Schleife.
         * 2. Überspringe verfluchte Krogs mit continue.
         * 3. Ermittle den Einzelpreis jedes Gegenstandes.
         * 4. Multipliziere den Einzelpreis mit der Menge.
         * 5. Ignoriere Groß- und Kleinschreibung.
         * 6. Berechne den gesamten Inventarwert.
         * 7. Zähle alle handelbaren Gegenstände inklusive Menge.
         * 8. Zähle alle unverkäuflichen Krogs inklusive Menge.
         *
         * Beispiel:
         *
         * Master-Schwert x1 = 200 Rubine
         * Apfel x5 = 25 Rubine
         * Heiltrank x2 = 60 Rubine
         * Verfluchter Krog wird übersprungen!
         * Pfeil x10 = 20 Rubine
         * Thunfisch x3 = 150 Rubine
         *
         * Handelbare Gegenstände: 21
         * Unverkäufliche Gegenstände: 1
         * Gesamtwert: 455 Rubine
         *
         * Günther: Für das Master-Schwert biete ich 200 Rubine.
         *
         * Zelda: DAS IST EIN HEILIGES ARTEFAKT!
         *
         * Günther: Gut, dann 201.
         *
         * WICHTIG:
         * Es werden keine Gegenstände verkauft.
         * Der Inventarwert wird für die Endwertung benötigt.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 6 – SURVIVAL OF THE WILD
        // Schwierigkeit: ★★★★☆ | 8 Minuten
        // =====================================================

        System.out.println("\n=== DIE REISE DURCH HYRULE ===");

        /*
         * Link muss Schloss Hyrule erreichen.
         *
         * Leider besteht der direkte Weg aus Bergen,
         * Monstern und ungefähr 700 Nebenquests.
         *
         * Link startet mit:
         *
         * Lebenspunkte: 100
         * Ausdauer:     100
         * Rubine:        50
         *
         * An jedem Reisetag verliert Link 8 Ausdauerpunkte.
         *
         *
         * ZUSÄTZLICHE EREIGNISSE:
         *
         * Jeden zweiten Tag:
         *
         * Link findet 10 Rubine.
         *
         * Jeden dritten Tag:
         *
         * Ein Bokblin greift Link an.
         * Link verliert 15 Lebenspunkte.
         *
         * Jeden fünften Tag:
         *
         * Link findet einen Kochplatz.
         * Er regeneriert 20 Lebenspunkte
         * und 15 Ausdauerpunkte.
         *
         * Mehrere Ereignisse können am selben Tag auftreten.
         *
         *
         * AUFGABEN:
         *
         * 1. Erstelle Variablen für Lebenspunkte, Ausdauer
         *    und Rubine.
         * 2. Frage nach der Anzahl der Reisetage.
         * 3. Erlaube ausschließlich Werte zwischen 1 und 30.
         * 4. Simuliere die Reise mit einer for-Schleife.
         * 5. Berücksichtige zuerst den Kochplatz.
         * 6. Begrenze Lebenspunkte und Ausdauer auf maximal 100.
         * 7. Ziehe anschließend den täglichen Ausdauerverbrauch ab.
         * 8. Berücksichtige mögliche Bokblin-Angriffe.
         * 9. Addiere eventuell gefundene Rubine.
         * 10. Gib nach jedem Tag alle drei Werte aus.
         * 11. Beende die Reise mit break, sobald Lebenspunkte
         *     oder Ausdauer 0 erreichen.
         * 12. Zähle die erfolgreich absolvierten Reisetage.
         *
         * Ein Tag gilt nur dann als erfolgreich, wenn
         * Lebenspunkte und Ausdauer am Ende größer als 0 sind.
         *
         * Kein Wert darf negativ werden.
         *
         * Tipp:
         * Verwende den Modulo-Operator (%).
         *
         *
         * BEISPIELAUSGABE:
         *
         * Tag 1 | LP: 100 | Ausdauer: 92 | Rubine: 50
         *
         * Link findet 10 Rubine!
         * Tag 2 | LP: 100 | Ausdauer: 84 | Rubine: 60
         *
         * BOKBLIN-ANGRIFF!
         * Tag 3 | LP: 85 | Ausdauer: 76 | Rubine: 60
         *
         * Link findet 10 Rubine!
         * Tag 4 | LP: 85 | Ausdauer: 68 | Rubine: 70
         *
         * Link kocht ein Fünf-Sterne-Menü!
         * Zutaten: ein Apfel und fragwürdige Pilze.
         *
         * Tag 5 | LP: 100 | Ausdauer: 75 | Rubine: 70
         *
         * ... usw.
         *
         * Falls Link keine Ausdauer mehr besitzt:
         *
         * STAMINA_OUT_OF_MEMORY_EXCEPTION
         *
         * Link benötigt eine Pause.
         *
         * Falls Link keine Lebenspunkte mehr besitzt:
         *
         * GAME OVER!
         *
         * Zelda wartet weitere 100 Jahre.
         *
         *
         * === ABSCHLIESSENDER REISEBERICHT ===
         *
         * Erfolgreiche Reisetage: ...
         * Lebenspunkte: ...
         * Ausdauer: ...
         * Rubine: ...
         *
         * WICHTIG:
         * Alle drei Werte werden im nächsten Level benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 7 – FINAL BOSS: HYRULE CASTLE
        // Schwierigkeit: ★★★★★ | 12 Minuten
        // =====================================================

        System.out.println("\n=== SCHLOSS HYRULE ===");

        /*
         * Link erreicht endlich Schloss Hyrule.
         *
         * Ganondorf wartet bereits seit drei Stunden
         * auf den dramatischen Endkampf.
         *
         * Link war allerdings damit beschäftigt,
         * 47 Äpfel zu sammeln und einen Berg hochzuklettern.
         *
         * Das Schloss besteht aus 5 Ebenen
         * mit jeweils 5 Räumen.
         *
         * Insgesamt gibt es 25 Räume.
         *
         * Link darf das Schloss nur betreten, wenn er
         * noch Lebenspunkte und Ausdauer besitzt.
         *
         *
         * SCHLOSSKARTE:
         *
         * Ebene 1, Raum 2: Bokblin
         * Ebene 1, Raum 4: Schatztruhe
         * Ebene 2, Raum 1: Stachelfalle
         * Ebene 2, Raum 3: Heilbrunnen
         * Ebene 3, Raum 2: Moblin
         * Ebene 3, Raum 5: Schatztruhe
         * Ebene 4, Raum 1: Leune
         * Ebene 4, Raum 4: Ausdauerbrunnen
         * Ebene 5, Raum 2: Günthers Thunfischkammer
         * Ebene 5, Raum 5: Ganondorf
         *
         * Alle anderen Räume sind leer und sicher.
         *
         *
         * EREIGNISSE:
         *
         * Bokblin:
         * -10 Lebenspunkte
         * +20 Rubine bei erfolgreichem Überleben
         *
         * Moblin:
         * -15 Lebenspunkte
         * +40 Rubine bei erfolgreichem Überleben
         *
         * Leune:
         * -25 Lebenspunkte
         * +100 Rubine bei erfolgreichem Überleben
         *
         * Stachelfalle:
         * -10 Lebenspunkte
         *
         * Schatztruhe:
         * +50 Rubine
         *
         * Heilbrunnen:
         * +30 Lebenspunkte, maximal jedoch 100
         *
         * Ausdauerbrunnen:
         * +30 Ausdauerpunkte, maximal jedoch 100
         *
         * Günthers Thunfischkammer:
         * Überspringe den Raum mit continue.
         *
         * Ganondorf:
         * -30 Lebenspunkte
         * +300 Rubine bei erfolgreichem Überleben
         *
         * Bei einem Sieg wird Zelda gerettet.
         *
         *
         * ZUSÄTZLICHE REGEL:
         *
         * Jeder tatsächlich betretene Raum kostet
         * Link 2 Ausdauerpunkte.
         *
         * Günthers Raum kostet keine Ausdauer,
         * da er nicht betreten wird.
         *
         * Ziehe die Ausdauer vor dem jeweiligen Ereignis ab.
         *
         * Erreicht die Ausdauer dabei 0, endet die Erkundung.
         * Das Ereignis des Raumes findet dann nicht mehr statt.
         * Der Raum zählt trotzdem als betreten.
         *
         *
         * AUFGABEN:
         *
         * 1. Verwende zwei verschachtelte for-Schleifen.
         * 2. Durchlaufe alle Ebenen und Räume.
         * 3. Gib beim Betreten einer Ebene eine Meldung aus.
         * 4. Überspringe Günthers Raum mit continue.
         * 5. Ziehe bei jedem betretenen Raum Ausdauer ab.
         * 6. Verarbeite die jeweiligen Raumereignisse.
         * 7. Aktualisiere Lebenspunkte, Ausdauer und Rubine.
         * 8. Zähle die tatsächlich betretenen Räume.
         * 9. Zähle die besiegten Gegner.
         * 10. Zähle die gefundenen Schatztruhen.
         * 11. Zähle die ausgelösten Fallen.
         * 12. Zähle die übersprungenen Räume.
         * 13. Beende die gesamte Erkundung, wenn Lebenspunkte
         *     oder Ausdauer 0 erreichen.
         * 14. Verwende eine boolean-Variable, um zu speichern,
         *     ob Zelda gerettet wurde.
         *
         * Gegner zählen nur als besiegt, wenn Link
         * die jeweilige Begegnung überlebt.
         *
         * Lebenspunkte und Ausdauer müssen immer
         * zwischen 0 und 100 liegen.
         *
         * ACHTUNG:
         * Ein break beendet nur die aktuelle Schleife!
         *
         * Überlege, wie du auch die äußere Schleife
         * kontrolliert beenden kannst.
         *
         *
         * INDIVIDUELLE MELDUNGEN:
         *
         * Bokblin:
         *
         * BOKBLIN DETECTED!
         * Link: HYAAAH!
         * Bokblin: AAAAAAH!
         * Eine tiefgründige Unterhaltung beginnt.
         *
         * Moblin:
         *
         * MOBLIN.EXE HAS ENTERED THE CHAT
         * Link hätte lieber eine Nebenquest gemacht.
         *
         * Leune:
         *
         * WARNING: LYNEL DETECTED!
         * Empfohlene Strategie: Panik.
         *
         * Schatztruhe:
         *
         * DADADADAAAAA!
         * Du erhältst 50 Rubine.
         *
         * Heilbrunnen:
         *
         * HP_RESTORED!
         * Link fühlt sich wie nach acht Stunden Schlaf.
         * Also wie nach weiteren 100 Jahren.
         *
         * Günthers Thunfischkammer:
         *
         * ACCESS DENIED!
         * Dieser Bereich benötigt den Katzen-DLC.
         *
         *
         * FINAL BOSS:
         *
         * GANONDORF HAS ENTERED THE SERVER!
         *
         * Ganondorf: Ich besitze das Triforce der Macht!
         * Link: HYAAAH!
         * Ganondorf: Hast du eigentlich Dialogoptionen?
         *
         * Link verliert 30 Lebenspunkte.
         *
         * Bei erfolgreichem Überleben:
         *
         * GANONDORF BESIEGT!
         * Du erhältst 300 Rubine.
         *
         * Zelda wurde gerettet!
         *
         * ACHIEVEMENT UNLOCKED!
         * "Hero of the Compiler"
         *
         * Ganondorf.exe wurde deinstalliert.
         *
         * Windows möchte den Computer neu starten.
         *
         *
         * === ABSCHLIESSENDER HYRULE-BERICHT ===
         *
         * Betretene Räume: ...
         * Besiegte Gegner: ...
         * Gefundene Schatztruhen: ...
         * Ausgelöste Fallen: ...
         * Übersprungene Räume: ...
         * Verbleibende Lebenspunkte: ...
         * Verbleibende Ausdauer: ...
         * Gesammelte Rubine: ...
         * Zelda gerettet: ...
         *
         *
         * BERECHNE DEINEN FINALEN HERO-SCORE:
         *
         * Inventarwert aus Level 5
         * + aktuelle Rubine
         * + verbleibende Lebenspunkte
         * + verbleibende Ausdauer
         * + 500 Bonuspunkte, falls Zelda gerettet wurde
         *
         *
         * BEWERTUNG:
         *
         * Ab 1500 Punkten:
         * LEGENDÄRER HELD VON HYRULE
         *
         * Ab 1000 Punkten:
         * MASTER-SCHWERT-ZERTIFIZIERTER HELD
         *
         * Ab 500 Punkten:
         * ERFAHRENER KROG-SAMMLER
         *
         * Unter 500 Punkten:
         * NPC MIT GRÜNER MÜTZE
         *
         * Falls Link keine Lebenspunkte mehr besitzt:
         *
         * GAME OVER – unabhängig vom Score.
         *
         * Falls Zelda nicht gerettet wurde:
         *
         * MISSION NICHT ABGESCHLOSSEN!
         *
         * Zelda fragt sich langsam, ob Mario verfügbar ist.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // BONUSLEVEL – MASTER MODE: TEARS OF THE DEVELOPER
        // Schwierigkeit: ★★★★★★
        // =====================================================

        /*
         * Du hast alle Hauptlevel abgeschlossen?
         *
         * Dann entwickle ein interaktives Rollenspiel-Menü.
         *
         * === HYRULE OPERATING SYSTEM ===
         *
         * [1] Inventar anzeigen
         * [2] Charakterstatus anzeigen
         * [3] Apfel essen
         * [4] Heiltrank trinken
         * [5] Gegen einen Bokblin kämpfen
         * [6] Bei Günther einkaufen
         * [7] Günther füttern
         * [8] Krog suchen
         * [9] Schlafen
         * [0] Hyrule verlassen
         *
         * Deine Auswahl:
         *
         *
         * ALLGEMEINE ANFORDERUNGEN:
         *
         * - Das Menü wird nach jeder Aktion erneut angezeigt.
         * - Verwende Schleifen und Bedingungen.
         * - Verwende die bisherigen Arrays und Variablen.
         * - Änderungen bleiben während der Laufzeit erhalten.
         * - Fange ungültige Menünummern ab.
         * - Gegenstandsmengen dürfen niemals negativ werden.
         * - Rubine dürfen niemals negativ werden.
         * - Lebenspunkte und Ausdauer liegen zwischen 0 und 100.
         * - Das Programm endet bei Auswahl 0 oder beim Tod.
         *
         *
         * FUNKTION 1 – INVENTAR ANZEIGEN:
         *
         * Gib alle Gegenstände mit ihrer aktuellen Menge aus.
         *
         * Überspringe Gegenstände mit einer Menge von 0
         * mithilfe von continue.
         *
         *
         * FUNKTION 3 – APFEL ESSEN:
         *
         * Ein Apfel regeneriert 10 Lebenspunkte.
         *
         * Suche einen Apfel im Inventar.
         * Prüfe, ob noch mindestens ein Apfel vorhanden ist.
         * Reduziere die Menge um 1.
         * Erhöhe die Lebenspunkte um 10.
         *
         * Bei vollen Lebenspunkten wird kein Apfel verbraucht.
         *
         * Link isst den Apfel inklusive Kerngehäuse.
         * Die Animation dauert 0,2 Sekunden.
         *
         *
         * FUNKTION 4 – HEILTRANK TRINKEN:
         *
         * Ein Heiltrank regeneriert 30 Lebenspunkte.
         *
         * Verwende dieselbe Logik wie beim Apfel.
         *
         * Link trinkt einen Heiltrank.
         * Der Flaschenpfand wird nicht erstattet.
         *
         *
         * FUNKTION 5 – BOKBLIN-KAMPF:
         *
         * Ein Bokblin erscheint.
         *
         * Bokblin-Lebenspunkte: 60
         * Links Angriff:       20
         * Bokblin-Angriff:      10
         *
         * Verwende eine zusätzliche while-Schleife.
         *
         * Regeln:
         *
         * 1. Zähle die Kampfrunden.
         * 2. Link greift zuerst an.
         * 3. Der Bokblin greift nur an, wenn er noch lebt.
         * 4. Gib nach jeder Runde beide Lebenspunktwerte aus.
         * 5. Beende den Kampf, sobald einer der Kämpfer
         *    keine Lebenspunkte mehr besitzt.
         * 6. Bei einem Sieg erhält Link 30 Rubine.
         * 7. Zähle die gewonnenen Kämpfe.
         * 8. Bei einem neuen Kampf startet der Bokblin
         *    wieder mit 60 Lebenspunkten.
         *
         * Beispiel bei 100 Lebenspunkten:
         *
         * === BOKBLIN BATTLE ===
         *
         * Runde 1
         *
         * Link: HYAAAH!
         * Link verursacht 20 Schaden.
         * Bokblin verursacht 10 Schaden.
         *
         * Link LP: 90
         * Bokblin LP: 40
         *
         * Runde 2
         *
         * Link LP: 80
         * Bokblin LP: 20
         *
         * Runde 3
         *
         * Link LP: 80
         * Bokblin LP: 0
         *
         * BOKBLIN BESIEGT!
         * Du erhältst 30 Rubine.
         *
         * Der Bokblin hinterlässt außerdem einen
         * Gegenstand, den niemand jemals benutzen wird.
         *
         *
         * FUNKTION 6 – GÜNTHERS SHOP:
         *
         * === GÜNTHER'S PREMIUM ITEM STORE ===
         *
         * [1] Apfel kaufen       -  5 Rubine
         * [2] Heiltrank kaufen   - 30 Rubine
         * [3] Thunfisch kaufen   - 50 Rubine
         * [0] Shop verlassen
         *
         * Verwende eine weitere Menüschleife.
         *
         * Prüfe bei jedem Kauf:
         *
         * - Ist genügend Geld vorhanden?
         * - Existiert ein passender Inventarplatz?
         * - Kann die Menge erhöht werden?
         *
         * Falls kein passender Inventarplatz existiert,
         * wird der Kauf abgelehnt.
         *
         * Die Arrays werden nicht vergrößert.
         *
         * Bei erfolgreichem Kauf:
         *
         * - Ziehe den Preis von den Rubinen ab.
         * - Erhöhe die passende Gegenstandsmenge um 1.
         *
         * Günther: Vielen Dank für deinen Einkauf.
         *
         * Möchtest du zusätzlich eine Garantieverlängerung
         * für deinen Apfel erwerben?
         *
         *
         * FUNKTION 7 – GÜNTHER FÜTTERN:
         *
         * Suche Thunfisch im Inventar.
         *
         * Jede erfolgreiche Fütterung verbraucht
         * einen Thunfisch.
         *
         * Günther erhält dadurch 20 Loyalitätspunkte.
         *
         * Maximale Loyalität: 100 Punkte
         *
         * Ab 40 Punkten:
         *
         * Günther betrachtet dich als akzeptablen NPC.
         *
         * Ab 80 Punkten:
         *
         * Günther folgt dir möglicherweise.
         * Vorausgesetzt, du gehst Richtung Küche.
         *
         * Beim erstmaligen Erreichen von 100 Punkten:
         *
         * ACHIEVEMENT UNLOCKED!
         * "The Legend of Günther"
         *
         * Du hast das wahre Triforce gefunden:
         *
         * Thunfisch, Schlafen und Weltherrschaft.
         *
         *
         * FUNKTION 8 – KROG SUCHEN:
         *
         * Erstelle ein boolean-Array mit 10 Elementen.
         *
         * Jeder Index repräsentiert ein Krog-Versteck.
         *
         * false = Krog noch nicht gefunden
         * true  = Krog bereits gefunden
         *
         * Frage nach einem Versteck zwischen 1 und 10.
         *
         * Prüfe, ob der Krog bereits gefunden wurde.
         *
         * Bei einem neuen Krog:
         *
         * - Setze den passenden Arraywert auf true.
         * - Erhöhe die Anzahl gefundener Krogs.
         * - Gib Link 5 Rubine.
         *
         * YAHAHA! DU HAST MICH GEFUNDEN!
         *
         * Bei einem bereits gefundenen Krog:
         *
         * ERROR: KOROK_ALREADY_COLLECTED
         *
         * Nintendo erlaubt kein unendliches Rubine-Farming.
         *
         * Sobald alle 10 Krogs gefunden wurden:
         *
         * ACHIEVEMENT UNLOCKED!
         * "Gotta Catch 'Em All"
         *
         * Falsches Franchise, aber trotzdem beeindruckend.
         *
         *
         * FUNKTION 9 – SCHLAFEN:
         *
         * Eine Übernachtung kostet 20 Rubine.
         *
         * Bei genügend Rubinen:
         *
         * - Ziehe 20 Rubine ab.
         * - Setze Lebenspunkte auf 100.
         * - Setze Ausdauer auf 100.
         *
         * Link schläft acht Stunden.
         *
         * Zelda wartet.
         * Ganondorf wartet.
         * Günther wartet auf das Frühstück.
         *
         *
         * GEHEIMES ACHIEVEMENT – 100 % COMPLETION:
         *
         * Wenn gleichzeitig folgende Bedingungen erfüllt sind:
         *
         * - Zelda wurde gerettet.
         * - Alle 10 Krogs wurden gefunden.
         * - Mindestens 5 Bokblin-Kämpfe wurden gewonnen.
         * - Günthers Loyalität beträgt 100 Punkte.
         * - Link besitzt 100 Lebenspunkte.
         * - Link besitzt 100 Ausdauerpunkte.
         *
         * Dann erscheint einmalig:
         *
         * ACHIEVEMENT UNLOCKED!
         *
         * "THE LEGENDARY HERO OF THE LOOP"
         *
         * Spielabschluss: 100 %
         * Nebenquests: abgeschlossen
         * Hyrule: gerettet
         * Günther: satt
         *
         * Zelda: Endlich können wir heiraten!
         *
         * Link: HYAAAH!
         *
         * Zelda: Wir müssen dringend an deiner
         * Kommunikationsfähigkeit arbeiten.
         *
         *
         * BEIM BEENDEN DES PROGRAMMS:
         *
         * Speichere Spielstand ...
         * Speichere Inventar ...
         * Speichere Krogs ...
         * Speichere Günthers Rechnungen ...
         *
         * ERROR: INSUFFICIENT STORAGE
         *
         * Günther hat 800 GB Katzenbilder gespeichert.
         *
         * Spielstand möglicherweise gespeichert.
         *
         * Danke fürs Spielen!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // ENDE VON HYRULE
        // =====================================================

        scanner.close();

        /*
         * =====================================================
         * ERLAUBTE HELDENFÄHIGKEITEN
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
         * - Das Master-Schwert
         * - Ein Nintendo-Switch-Online-Abonnement
         * - 900 Krogs
         * - Ein Speedrun-Weltrekord
         * - 100 Jahre Berufserfahrung
         * - Eine funktionierende Sprachausgabe für Link
         *
         * =====================================================
         * ZELDAS CODE-REVIEW
         * =====================================================
         *
         * Saubere Einrückungen:       +10 Rubine
         * Sinnvolle Variablennamen:   +10 Rubine
         * Funktionierende Schleifen:  +20 Rubine
         * Fehlendes Semikolon:        -10 Rubine
         * Negativer Array-Index:      -20 Rubine
         * Endlosschleife:             Blutmond
         * Scanner nicht geschlossen: Ganondorf kehrt zurück
         * Günther nicht gefüttert:    GAME OVER
         *
         * =====================================================
         * ACHIEVEMENTS FÜR ENTWICKLER
         * =====================================================
         *
         * "Hello Hyrule"
         * Erste funktionierende Schleife.
         *
         * "Ocarina of Runtime"
         * Erfolgreiche Eingabevalidierung.
         *
         * "A Link to the Array"
         * Funktionierendes Inventar.
         *
         * "Link's Arraykening"
         * Zwei zusammengehörige Arrays korrekt verwendet.
         *
         * "Breath of the Break"
         * break korrekt eingesetzt.
         *
         * "A Continue to the Past"
         * continue korrekt eingesetzt.
         *
         * "Majora's Infinite Loop"
         * Versehentlich eine Endlosschleife programmiert.
         *
         * "Twilight Programmer"
         * Verschachtelte Schleifen gemeistert.
         *
         * "Tears of the Compiler"
         * 47 Fehlermeldungen mit einem Semikolon behoben.
         *
         * "Skyward Source Code"
         * Alle Hauptlevel erfolgreich abgeschlossen.
         *
         * "The Legend of Java"
         * Bonuslevel erfolgreich abgeschlossen.
         *
         * =====================================================
         *
         * Das Triforce der Programmierung:
         *
         *                  /\
         *                 /  \
         *                / IF \
         *               /______\
         *              /\      /\
         *             /  \    /  \
         *            / FOR\  /WHILE\
         *           /______\/______\
         *
         * =====================================================
         *
         * Herzlichen Glückwunsch, Held von Hyrule!
         *
         * Du hast Monster besiegt.
         * Du hast Schätze gesammelt.
         * Du hast Zelda gerettet.
         *
         * Aber vor allem hast du etwas geschafft,
         * das selbst Ganondorf für unmöglich hielt:
         *
         * Java programmiert, ohne den Laptop
         * aus dem Fenster zu werfen.
         *
         * Navi: HEY! LISTEN!
         *
         * Link: HYAAAH!
         *
         * Günther: Feierabend? Wer hat das genehmigt?
         *
         * =====================================================
         *
         *             THE LEGEND OF ZELDA
         *               BREATH OF THE LOOP
         *
         *                  THE END
         *
         *          Ganondorf will return in:
         *
         *             NULL POINTER OF TIME
         *
         * =====================================================
         */

    }
}


