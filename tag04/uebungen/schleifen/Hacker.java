package tag04.uebungen.schleifen;

public class Hacker {
    /*
 * =============================================================
 * HACKER TERMINAL - THE INFINITE LOOP PROTOCOL
 * =============================================================
 *
 * Wir schreiben das Jahr 2077.
 *
 * Die Hackergruppe NullPointer Underground sucht neue Mitglieder.
 *
 * Ihr Hauptquartier befindet sich in einem Keller mit:
 *
 * - 47 mechanischen Tastaturen
 * - 300 Dosen Energy Drinks
 * - Einem Server mit 2 GB RAM
 * - Einer RGB-beleuchteten Gummiente
 * - Einem Drucker, der seit 2007 nicht funktioniert
 *
 * Der bisherige Administrator wurde entlassen, nachdem
 * er eine Endlosschleife auf dem Server gestartet hat.
 *
 * Der Server berechnet seit drei Jahren, ob 1 größer als 0 ist.
 *
 * Eure Aufgabe ist es, HackerOS zu entwickeln.
 *
 * Sämtliche Missionen finden in einer fiktiven
 * Trainingsumgebung statt. Es werden keine echten
 * Systeme oder Netzwerke angegriffen.
 *
 * =============================================================
 * BEVOR IHR ANFANGT
 * =============================================================
 *
 * Versucht zunächst, die Aufgabe ohne Java-Code zu lösen.
 *
 * Überlegt euch:
 *
 * - Was soll mein Programm überhaupt machen?
 * - Welche Informationen benötige ich?
 * - Welche Variablen und Datentypen benötige ich?
 * - Welche Entscheidungen muss ich treffen?
 * - Was muss wiederholt werden?
 * - Wann soll die Wiederholung beendet werden?
 *
 * Schreibt euren Lösungsweg zunächst als Kommentare.
 * Übersetzt anschließend die Kommentare in Java-Code.
 *
 * Ihr müsst nicht direkt die gesamte Lösung kennen.
 *
 * =============================================================
 * LEVEL 1 - HELLO HACKER
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * HackerOS muss beim Start zehn virtuelle Systemmodule laden.
 *
 * Gebt mithilfe einer for-Schleife folgende Meldungen aus:
 *
 * Loading module 1...
 * Loading module 2...
 * Loading module 3...
 * ...
 * Loading module 10...
 *
 * Nach der Schleife:
 *
 * SYSTEM ONLINE!
 * RGB LIGHTING ENABLED!
 * PRODUCTIVITY NOT FOUND!
 *
 * BONUS:
 *
 * Lasst den Benutzer entscheiden, wie viele Module
 * geladen werden sollen.
 *
 * =============================================================
 * LEVEL 2 - ENERGY DRINK OVERFLOW
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Dark Potato besitzt acht virtuelle Energy Drinks.
 *
 * Solange noch Energy Drinks vorhanden sind,
 * verbraucht er pro Schleifendurchlauf einen davon.
 *
 * Gebt nach jedem Durchlauf den verbleibenden Bestand aus.
 *
 * Beispiel:
 *
 * Dark Potato verwendet einen Energy Drink.
 * Verbleibender Bestand: 7
 *
 * Dark Potato verwendet einen Energy Drink.
 * Verbleibender Bestand: 6
 *
 * ...
 *
 * Verbleibender Bestand: 0
 *
 * CRITICAL ERROR: EnergyDrinkNotFoundException
 *
 * Dark Potato wechselt in den Energiesparmodus.
 *
 * BONUS:
 *
 * Jeder Energy Drink liefert im Spiel 15 Energiepunkte.
 *
 * Berechnet die insgesamt erhaltenen Energiepunkte.
 *
 * =============================================================
 * LEVEL 3 - TERMINAL SPAM GENERATOR
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Entwickelt einen Generator für lokale Terminalmeldungen.
 *
 * Fragt den Benutzer:
 *
 * - Welche Nachricht soll ausgegeben werden?
 * - Wie oft soll sie ausgegeben werden?
 *
 * Beispiel:
 *
 * Nachricht: I USE ARCH BTW
 * Wiederholungen: 4
 *
 * [LOG 1] I USE ARCH BTW
 * [LOG 2] I USE ARCH BTW
 * [LOG 3] I USE ARCH BTW
 * [LOG 4] I USE ARCH BTW
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Niemand hat nach deinem Betriebssystem gefragt."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * "ERROR: Keine Terminalausgabe erforderlich."
 *
 * =============================================================
 * LEVEL 4 - SERVER SELF DESTRUCT
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und While-Schleife
 * Zeit: ca. 5 Minuten
 *
 * Ein virtueller Trainingsserver muss heruntergefahren werden.
 *
 * Fragt den Benutzer, wie viele Sekunden der Countdown
 * dauern soll.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Shutdown in: 5
 * Shutdown in: 4
 * Shutdown in: 3
 * Shutdown in: 2
 * Shutdown in: 1
 *
 * SERVER OFFLINE!
 *
 * ERROR: Windows installiert noch Updates.
 *
 * Negative Zahlen und 0 sind nicht erlaubt.
 *
 * BONUS:
 *
 * Verwendet Thread.sleep(1000) und try-catch,
 * um den Countdown ungefähr im Sekundentakt auszugeben.
 *
 * Wenn die Wartezeit unterbrochen wird, soll der
 * Countdown abgebrochen werden.
 *
 * In diesem Fall darf SERVER OFFLINE nicht ausgegeben werden.
 *
 * =============================================================
 * LEVEL 5 - HACKER LEVEL VALIDATION
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Jeder Hacker besitzt in unserem Trainingsspiel
 * ein Level zwischen 1 und 10.
 *
 * Fragt den Benutzer nach seinem gewünschten Level.
 *
 * Solange das Level ungültig ist, muss erneut
 * nach dem Level gefragt werden.
 *
 * Beispiel:
 *
 * Hacker-Level: -5
 *
 * ERROR: Negative Programmierkenntnisse erkannt.
 *
 * Hacker-Level: 9999
 *
 * ERROR: Du bist nicht Neo aus Matrix.
 *
 * Hacker-Level: 7
 *
 * LEVEL ACCEPTED!
 *
 * Gebt anschließend den entsprechenden Rang aus:
 *
 * Level 1 - 2:
 * "HTML Hacker"
 *
 * Level 3 - 4:
 * "Keyboard Warrior"
 *
 * Level 5 - 7:
 * "Professional Debugger"
 *
 * Level 8 - 9:
 * "Elite Hacker"
 *
 * Level 10:
 * "Legendary Rubber Duck Master"
 *
 * =============================================================
 * LEVEL 6 - ACCESS DENIED
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Strings und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * HackerOS besitzt einen simulierten Login.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * NullPointer1337
 *
 * Fragt den Benutzer so lange nach dem Passwort,
 * bis es korrekt eingegeben wurde.
 *
 * Groß- und Kleinschreibung müssen berücksichtigt werden.
 *
 * Bei falschem Passwort:
 *
 * ACCESS DENIED!
 * "Have you tried turning yourself off and on again?"
 *
 * Bei korrektem Passwort:
 *
 * ACCESS GRANTED!
 * "Welcome to NullPointer Underground."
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
 * "Du wurdest zum Projektmanager befördert."
 *
 * Bei erfolgreicher Anmeldung darf keine weitere
 * Passworteingabe erfolgen.
 *
 * Hinweis:
 *
 * Das Passwort dient ausschließlich dieser Übung.
 * Echte Passwörter gehören nicht in den Quellcode.
 *
 * =============================================================
 * LEVEL 7 - DER GAMING-PC
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Dark Potato möchte einen neuen Computer kaufen.
 *
 * Technische Daten:
 *
 * - 128 GB RAM
 * - 17 RGB-Lüfter
 * - Mechanische Tastatur
 * - Ausreichend Leistung für Hello World
 *
 * Kaufpreis: 2500 Euro
 * Startguthaben: 0 Euro
 *
 * Fragt den Benutzer wiederholt, wie viel Geld
 * durch virtuelle Debugging-Aufträge verdient wurde.
 *
 * Addiert jede gültige Einnahme zum Guthaben.
 *
 * Einnahmen müssen größer als 0 sein.
 *
 * Gebt nach jeder gültigen Eingabe aus:
 *
 * - Aktuelles Guthaben
 * - Noch benötigter Betrag (mindestens 0 Euro)
 *
 * Sobald mindestens 2500 Euro vorhanden sind,
 * wird der Computer gekauft.
 *
 * Zieht den Kaufpreis vom Guthaben ab.
 *
 * Beispiel:
 *
 * Einnahmen: 1000
 * Guthaben: 1000 Euro
 * Fehlender Betrag: 1500 Euro
 *
 * Einnahmen: 1700
 *
 * ACHIEVEMENT UNLOCKED: RGB OVERLORD!
 * Verbleibendes Guthaben: 200 Euro
 *
 * Dark Potato öffnet anschließend den Windows-Taschenrechner.
 *
 * BONUS:
 *
 * Zählt die Anzahl der erfolgreich erledigten Aufträge.
 *
 * =============================================================
 * LEVEL 8 - NULLPOINTER UNDERGROUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Mitgliedern:
 *
 * Root
 * Dark Potato
 * NullPointer
 * Darth Debugger
 * Obi Wan Kenobug
 *
 * Gebt alle Mitglieder mithilfe einer for-Schleife aus.
 *
 * Beispiel:
 *
 * Hacker 1: Root
 * Hacker 2: Dark Potato
 * Hacker 3: NullPointer
 * Hacker 4: Darth Debugger
 * Hacker 5: Obi Wan Kenobug
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jedes Mitglied eine individuelle Beschreibung aus.
 *
 * Root:
 * "Besitzt Administratorrechte und keine Verantwortung."
 *
 * Dark Potato:
 * "Benötigt ein Softwareupdate."
 *
 * NullPointer:
 * "Persönlichkeit konnte nicht gefunden werden."
 *
 * Darth Debugger:
 * "May the breakpoint be with you."
 *
 * Obi Wan Kenobug:
 * "These are not the bugs you are looking for."
 *
 * =============================================================
 * LEVEL 9 - RECRUITMENT PROTOCOL
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * NullPointer Underground benötigt neue Mitglieder.
 *
 * Fragt den Benutzer, wie viele Hacker registriert
 * werden sollen.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt anhand dieser Anzahl ein String-Array.
 *
 * Fragt anschließend für jeden Platz nach einem Decknamen.
 *
 * Speichert sämtliche Decknamen im Array.
 *
 * Gebt am Ende alle registrierten Hacker aus.
 *
 * Beispiel:
 *
 * Anzahl der Hacker: 3
 *
 * Hacker 1: Supreme Potato
 * Hacker 2: Lord Exception
 * Hacker 3: sudo Sandwich
 *
 * ========================================
 *           HACKER DATABASE
 * ========================================
 *
 * ID 1: Supreme Potato
 * ID 2: Lord Exception
 * ID 3: sudo Sandwich
 *
 * [OK] Recruitment completed.
 *
 * BONUS:
 *
 * Leere Decknamen sind nicht erlaubt.
 *
 * Fragt so lange erneut nach dem Namen,
 * bis eine gültige Eingabe erfolgt.
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: HACKER NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Ein Mitglied der Hackergruppe ist verschwunden.
 *
 * Vermutlich versucht es gerade, Linux zu installieren.
 *
 * Erstellt folgendes Array:
 *
 * Root
 * Dark Potato
 * NullPointer
 * Darth Debugger
 * Obi Wan Kenobug
 *
 * Fragt den Benutzer, nach welchem Mitglied gesucht
 * werden soll.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchter Hacker: dark potato
 *
 * TARGET FOUND!
 * Deckname: Dark Potato
 * Array-Index: 1
 * Mitgliedsnummer: 2
 *
 * Wenn niemand gefunden wurde:
 *
 * ERROR 404: Hacker not found.
 *
 * "Vielleicht ist er draußen und berührt Gras."
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob das gesuchte Mitglied gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Array-Elemente überprüft wurden.
 *
 * =============================================================
 * LEVEL 11 - BUG BOUNTY STATISTICS
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Parallele Arrays und Berechnungen
 * Zeit: ca. 10-15 Minuten
 *
 * Die Hackergruppe hat in einer eigenen Trainingssoftware
 * verschiedene Programmierfehler gefunden.
 *
 * Erstellt zwei Arrays.
 *
 * Hacker:
 *
 * Root
 * Dark Potato
 * NullPointer
 * Darth Debugger
 * Obi Wan Kenobug
 *
 * Gefundene Bugs:
 *
 * 12, 5, 0, 25, 8
 *
 * Beide Arrays gehören zusammen.
 *
 * Der Hacker an Index 0 besitzt die Anzahl gefundener
 * Bugs aus Index 0 des anderen Arrays.
 *
 * Für jeden gefundenen Bug gibt es 50 virtuelle Credits.
 *
 * Gebt zunächst alle Hacker mit ihren gefundenen Bugs
 * und ihrer jeweiligen Belohnung aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamtanzahl gefundener Bugs
 * - Durchschnittliche Anzahl gefundener Bugs
 * - Gesamte Belohnung
 * - Höchste Anzahl gefundener Bugs
 * - Niedrigste Anzahl gefundener Bugs
 * - Name des erfolgreichsten Hackers
 * - Name des am wenigsten erfolgreichen Hackers
 *
 * Bei einem Gleichstand genügt jeweils der erste Hacker.
 *
 * Erwartetes Ergebnis:
 *
 * ========================================
 *            BUG BOUNTY REPORT
 * ========================================
 *
 * Registrierte Hacker: 5
 * Gefundene Bugs: 50
 * Durchschnitt: 10.0 Bugs
 * Gesamte Belohnung: 2500 Credits
 *
 * Erfolgreichster Hacker: Darth Debugger
 * Gefundene Bugs: 25
 * Belohnung: 1250 Credits
 *
 * Letzter Platz: NullPointer
 * Gefundene Bugs: 0
 *
 * ========================================
 *
 * NullPointer:
 * "Ich habe keine Bugs gefunden, weil mein Code perfekt ist."
 *
 * Darth Debugger:
 * "Du hast überhaupt keinen Code geschrieben."
 *
 * BONUS:
 *
 * Lasst den Benutzer die Anzahl gefundener Bugs
 * für jeden Hacker selbst eingeben.
 *
 * Negative Werte müssen erneut abgefragt werden.
 *
 * =============================================================
 * LEVEL 12 - MEMORY ALLOCATION FAILED
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Die Datenbank der Hackergruppe besitzt fünf Plätze.
 *
 * Alle Plätze sind bereits belegt:
 *
 * Root
 * Dark Potato
 * NullPointer
 * Darth Debugger
 * Obi Wan Kenobug
 *
 * Ein neues Mitglied möchte aufgenommen werden.
 *
 * Deckname: Professor Segmentation Fault
 *
 * Da Arrays eine feste Größe besitzen, kann das neue
 * Mitglied nicht einfach angehängt werden.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert sämtliche bisherigen Hacker mithilfe
 * einer for-Schleife in das neue Array.
 *
 * Fügt das neue Mitglied hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt alle Hacker und die neue Kapazität aus.
 *
 * Erwartetes Ergebnis:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * ID 1: Root
 * ID 2: Dark Potato
 * ID 3: NullPointer
 * ID 4: Darth Debugger
 * ID 5: Obi Wan Kenobug
 * ID 6: Professor Segmentation Fault
 *
 * [OK] Memory successfully allocated.
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche Plätze
 * benötigt werden.
 *
 * Ein zusätzlicher Platz kostet 50 Credits.
 *
 * Das Team besitzt 300 Credits.
 *
 * Eine Erweiterung ist nur bei ausreichendem Guthaben
 * und einer Anzahl größer als 0 erlaubt.
 *
 * =============================================================
 * LEVEL 13 - HACKER TYCOON
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Schleifen, Scanner, Bedingungen und Operatoren
 * Zeit: ca. 20-30 Minuten
 *
 * Entwickelt ein kleines rundenbasiertes Hacker-Spiel.
 *
 * Ihr beginnt als unbekannter Entwickler und wollt
 * zum legendären Debugger aufsteigen.
 *
 * Sämtliche Aufträge finden innerhalb einer eigenen
 * virtuellen Trainingsumgebung statt.
 *
 * STARTWERTE:
 *
 * Deckname: Benutzereingabe
 * Hacker-Level: 1
 * Erfahrungspunkte: 0
 * Credits: 100
 * Energiepunkte: 100
 * Energy Drinks: 3
 * Gefundene Bugs: 0
 *
 * ========================================
 *              HACKER TYCOON
 * ========================================
 *
 * 1. Debugging-Auftrag erledigen
 * 2. Java trainieren
 * 3. Energy Drink verwenden
 * 4. Energy Drinks kaufen
 * 5. Schlafen
 * 6. Hackerstatus anzeigen
 * 0. Spiel beenden
 *
 * ========================================
 *
 * Das Menü soll so lange wiederholt werden,
 * bis der Benutzer die 0 eingibt.
 *
 * -------------------------------------------------------------
 * OPTION 1 - DEBUGGING-AUFTRAG
 * -------------------------------------------------------------
 *
 * Zeigt folgendes Auftragsmenü an:
 *
 * 1. Fehlendes Semikolon finden
 *    Mindestlevel: 1
 *    Energieverbrauch: 10
 *    Belohnung: 50 Credits
 *    Erfahrungspunkte: 20
 *    Gefundene Bugs: 1
 *
 * 2. Endlosschleife reparieren
 *    Mindestlevel: 2
 *    Energieverbrauch: 20
 *    Belohnung: 150 Credits
 *    Erfahrungspunkte: 40
 *    Gefundene Bugs: 2
 *
 * 3. NullPointerException untersuchen
 *    Mindestlevel: 3
 *    Energieverbrauch: 30
 *    Belohnung: 300 Credits
 *    Erfahrungspunkte: 60
 *    Gefundene Bugs: 3
 *
 * 4. Günthers Buchhaltungssoftware reparieren
 *    Mindestlevel: 5
 *    Energieverbrauch: 50
 *    Belohnung: 1000 Credits
 *    Erfahrungspunkte: 100
 *    Gefundene Bugs: 10
 *
 * 0. Zurück zum Hauptmenü
 *
 * Ein Auftrag kann nur erledigt werden, wenn:
 *
 * - Der Auftrag existiert.
 * - Das erforderliche Hacker-Level erreicht wurde.
 * - Genügend Energiepunkte vorhanden sind.
 *
 * Bei einem erfolgreichen Auftrag werden sämtliche
 * Spielwerte entsprechend aktualisiert.
 *
 * Bei einem fehlgeschlagenen Auftrag bleiben alle
 * Spielwerte unverändert.
 *
 * -------------------------------------------------------------
 * OPTION 2 - JAVA TRAINIEREN
 * -------------------------------------------------------------
 *
 * Ein Training kostet:
 *
 * - 20 Energiepunkte
 * - 25 Credits
 *
 * Dafür erhält der Spieler 30 Erfahrungspunkte.
 *
 * Das Training ist nur möglich, wenn genügend
 * Energiepunkte und Credits vorhanden sind.
 *
 * "Java-Dokumentation erfolgreich gelesen."
 * "Verstanden wurden ungefähr 12 Prozent."
 *
 * -------------------------------------------------------------
 * OPTION 3 - ENERGY DRINK VERWENDEN
 * -------------------------------------------------------------
 *
 * Wenn mindestens ein Energy Drink vorhanden ist
 * und die Energie unter 100 liegt:
 *
 * - Energiepunkte um 30 erhöhen
 * - Energy-Drink-Bestand um eins reduzieren
 *
 * Die Energiepunkte dürfen maximal 100 betragen.
 *
 * Bei voller Energie wird kein Energy Drink verbraucht.
 *
 * "Virtual overclocking enabled!"
 *
 * -------------------------------------------------------------
 * OPTION 4 - ENERGY DRINKS KAUFEN
 * -------------------------------------------------------------
 *
 * Ein Energy Drink kostet fünf Credits.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Die Anzahl muss größer als 0 sein.
 * Das Guthaben muss ausreichen.
 *
 * Aktualisiert bei erfolgreichem Kauf beide Bestände.
 *
 * -------------------------------------------------------------
 * OPTION 5 - SCHLAFEN
 * -------------------------------------------------------------
 *
 * Der Spieler erhält 50 Energiepunkte zurück.
 *
 * Die Energiepunkte dürfen maximal 100 betragen.
 *
 * "Developer entered sleep mode."
 * "Developer successfully rebooted."
 *
 * -------------------------------------------------------------
 * LEVEL-UP-SYSTEM
 * -------------------------------------------------------------
 *
 * Für jeweils 100 Erfahrungspunkte steigt
 * das Hacker-Level um eins.
 *
 * Zieht bei jedem Levelaufstieg 100 Erfahrungspunkte ab.
 *
 * Überprüft nach jeder Aktion, bei der Erfahrungspunkte
 * gesammelt wurden, ob ein Levelaufstieg möglich ist.
 *
 * Verwendet dafür eine Schleife.
 *
 * Beispiel:
 *
 * Aktuelles Level: 2
 * Erfahrungspunkte: 230
 *
 * LEVEL UP! Neues Level: 3
 * LEVEL UP! Neues Level: 4
 *
 * Verbleibende Erfahrungspunkte: 30
 *
 * Das maximale Hacker-Level beträgt 10.
 *
 * -------------------------------------------------------------
 * OPTION 6 - HACKERSTATUS
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Spielwerte aus.
 *
 * ========================================
 *             HACKER PROFILE
 * ========================================
 *
 * Deckname: Dark Potato
 * Level: 3
 * Erfahrungspunkte: 40 / 100
 * Credits: 450
 * Energiepunkte: 70 / 100
 * Energy Drinks: 2
 * Gefundene Bugs: 8
 *
 * ========================================
 *
 * Bei weniger als 20 Energiepunkten:
 *
 * "WARNUNG: Developer.exe läuft im Energiesparmodus."
 *
 * Bei weniger als 10 Credits:
 *
 * "WARNUNG: Das IT-Budget wurde erfolgreich vernichtet."
 *
 * Bei Level 10:
 *
 * "ACHIEVEMENT UNLOCKED: LEGENDARY DEBUGGER!"
 *
 * -------------------------------------------------------------
 * OPTION 0 - SPIEL BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet die Spielschleife.
 *
 * SAVING HACKER PROFILE...
 * SHUTTING DOWN...
 *
 * ERROR: Gummiente konnte nicht ausgeworfen werden.
 *
 * WICHTIG:
 *
 * Credits, Energiepunkte und Gegenstände dürfen
 * niemals negativ werden.
 *
 * Ungültige Aktionen dürfen keine Spielwerte verändern.
 *
 * Sämtliche Spielwerte müssen zwischen den einzelnen
 * Menüdurchläufen erhalten bleiben.
 *
 * =============================================================
 * LEVEL 14 - FINAL BOSS
 * HACKER OS: NULLPOINTER UNDERGROUND
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 45-60 Minuten oder länger
 *
 * NullPointer Underground ist mittlerweile ein
 * international tätiges Softwareunternehmen.
 *
 * Leider besteht die bisherige Verwaltungssoftware
 * aus einer Excel-Tabelle namens:
 *
 * hacker_final_final_v2_WIRKLICH_FINAL_NEU.xlsx
 *
 * Niemand weiß, wer sie erstellt hat.
 * Niemand weiß, wie sie funktioniert.
 * Niemand traut sich, sie zu löschen.
 *
 * Entwickelt ein vollständiges Verwaltungssystem
 * für das Hacker-Team.
 *
 * -------------------------------------------------------------
 * STARTBEDINGUNGEN
 * -------------------------------------------------------------
 *
 * Teamkapazität: 5
 * Registrierte Hacker: 3
 * Teamguthaben: 500 Credits
 * Energy-Drink-Bestand: 20
 * Insgesamt gefundene Bugs: 0
 * Abgeschlossene Missionen: 0
 *
 * Bereits registrierte Hacker:
 *
 * Index 0: Root
 * Index 1: Dark Potato
 * Index 2: NullPointer
 * Index 3: null
 * Index 4: null
 *
 * Erstellt zusätzlich ein int-Array für die Hacker-Level.
 *
 * Startlevel:
 *
 * Root: 8
 * Dark Potato: 3
 * NullPointer: 5
 *
 * Erstellt außerdem ein int-Array für die Anzahl
 * der individuell gefundenen Bugs.
 *
 * Alle drei Arrays besitzen dieselbe Länge.
 *
 * ========================================
 *                HACKER OS
 * ========================================
 *
 *  1. Hacker anzeigen
 *  2. Hacker registrieren
 *  3. Hacker umbenennen
 *  4. Hacker suchen
 *  5. Trainingsmission starten
 *  6. Hacker trainieren
 *  7. Energy Drinks kaufen
 *  8. Team erweitern
 *  9. Bug-Statistik anzeigen
 * 10. Systemstatus anzeigen
 *  0. Programm beenden
 *
 * ========================================
 *
 * Das Menü soll wiederholt angezeigt werden,
 * bis der Benutzer die 0 eingibt.
 *
 * -------------------------------------------------------------
 * OPTION 1 - HACKER ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche registrierten Hacker aus.
 *
 * Beispiel:
 *
 * ID 1 | Root        | Level 8 | Bugs: 0
 * ID 2 | Dark Potato | Level 3 | Bugs: 0
 * ID 3 | NullPointer | Level 5 | Bugs: 0
 *
 * Freie Array-Plätze sollen nicht ausgegeben werden.
 *
 * -------------------------------------------------------------
 * OPTION 2 - HACKER REGISTRIEREN
 * -------------------------------------------------------------
 *
 * Fragt nach folgenden Informationen:
 *
 * - Deckname
 * - Alter
 * - Hacker-Level
 * - Java-Kenntnisse vorhanden? (boolean)
 *
 * Ein Hacker darf registriert werden, wenn:
 *
 * - Der Deckname nicht leer ist.
 * - Der Deckname noch nicht vergeben ist.
 * - Das Alter mindestens 18 beträgt.
 * - Das Hacker-Level zwischen 1 und 10 liegt.
 * - Java-Kenntnisse vorhanden sind.
 * - Ein freier Platz im Array vorhanden ist.
 *
 * Überprüft mithilfe einer Schleife, ob der Deckname
 * bereits vergeben wurde.
 *
 * Groß- und Kleinschreibung spielen dabei keine Rolle.
 *
 * Speichert den Decknamen und das Level in den
 * entsprechenden Arrays.
 *
 * Die Anzahl gefundener Bugs beginnt bei 0.
 *
 * Erhöht die Anzahl der registrierten Hacker.
 *
 * Alter und Java-Kenntnisse müssen nicht dauerhaft
 * gespeichert werden.
 *
 * Bei erfolgreicher Registrierung:
 *
 * "NEW HACKER REGISTERED!"
 *
 * Bei fehlenden Java-Kenntnissen:
 *
 * "ERROR: JavaScript is not Java."
 *
 * -------------------------------------------------------------
 * OPTION 3 - HACKER UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt alle registrierten Hacker mit ihrer ID an.
 *
 * Fragt nach der ID und dem neuen Decknamen.
 *
 * Überprüft:
 *
 * - Existiert die ausgewählte ID?
 * - Ist der neue Deckname nicht leer?
 * - Ist der Name nicht bereits einem anderen
 *   Mitglied zugeordnet?
 *
 * Überschreibt anschließend den bisherigen Namen.
 *
 * Beispiel:
 *
 * Dark Potato
 *
 * wird zu:
 *
 * Supreme RGB Potato 1337
 *
 * Level und gefundene Bugs bleiben unverändert.
 *
 * -------------------------------------------------------------
 * OPTION 4 - HACKER SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach dem Decknamen eines Hackers.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Gebt bei erfolgreicher Suche folgende Informationen aus:
 *
 * - Deckname
 * - ID
 * - Array-Index
 * - Hacker-Level
 * - Gefundene Bugs
 *
 * Wenn kein Hacker gefunden wurde:
 *
 * "ERROR 404: Hacker not found."
 *
 * -------------------------------------------------------------
 * OPTION 5 - TRAININGSMISSION STARTEN
 * -------------------------------------------------------------
 *
 * Erstellt folgende virtuellen Trainingsmissionen:
 *
 * ========================================
 *            MISSION TERMINAL
 * ========================================
 *
 * 1. Syntaxfehler beseitigen
 *    Mindestlevel: 1
 *    Belohnung: 100 Credits
 *    Energy Drinks: 1
 *    Bugs: 2
 *
 * 2. ArrayIndexOutOfBoundsException reparieren
 *    Mindestlevel: 3
 *    Belohnung: 250 Credits
 *    Energy Drinks: 2
 *    Bugs: 5
 *
 * 3. Endlosschleife analysieren
 *    Mindestlevel: 5
 *    Belohnung: 500 Credits
 *    Energy Drinks: 3
 *    Bugs: 10
 *
 * 4. Legacy-Code aus dem Jahr 1998 verstehen
 *    Mindestlevel: 8
 *    Belohnung: 1000 Credits
 *    Energy Drinks: 5
 *    Bugs: 20
 *
 * 5. Günthers Buchhaltung reparieren
 *    Mindestlevel: 10
 *    Belohnung: 2500 Credits
 *    Energy Drinks: 10
 *    Bugs: 50
 *
 * 0. Mission abbrechen
 *
 * ========================================
 *
 * Fragt den Benutzer:
 *
 * - Welche Mission soll gestartet werden?
 * - Welcher registrierte Hacker soll sie erledigen?
 *
 * Eine Mission ist nur erfolgreich, wenn:
 *
 * - Die ausgewählte Mission existiert.
 * - Der ausgewählte Hacker existiert.
 * - Das Level des Hackers ausreicht.
 * - Genügend Energy Drinks vorhanden sind.
 *
 * Bei einer erfolgreichen Mission:
 *
 * - Belohnung zum Teamguthaben addieren
 * - Energy-Drink-Bestand reduzieren
 * - Gefundene Bugs des Hackers erhöhen
 * - Gesamtanzahl gefundener Bugs erhöhen
 * - Abgeschlossene Missionen um eins erhöhen
 *
 * Beispiel mit den Startwerten:
 *
 * Ausgewählter Hacker: Root
 * Ausgewählte Mission: 3
 *
 * ANALYZING LOOP...
 * BUG DETECTED...
 * PATCH SUCCESSFUL...
 *
 * MISSION COMPLETE!
 *
 * Belohnung: 500 Credits
 * Gefundene Bugs: 10
 * Verwendete Energy Drinks: 3
 *
 * Neues Teamguthaben: 1000 Credits
 * Verbleibende Energy Drinks: 17
 *
 * Bei einer fehlgeschlagenen Mission dürfen sich
 * keine Bestände oder Statistiken verändern.
 *
 * Die Missionen dürfen wiederholt werden.
 * Jede Wiederholung gilt als neuer Trainingsauftrag.
 *
 * -------------------------------------------------------------
 * OPTION 6 - HACKER TRAINIEREN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche registrierten Hacker mit ihrem Level an.
 *
 * Fragt nach der ID des Hackers, der trainiert werden soll.
 *
 * Ein Training kostet 100 Credits.
 *
 * Bei erfolgreichem Training steigt das Level
 * des ausgewählten Hackers um eins.
 *
 * Voraussetzungen:
 *
 * - Der Hacker existiert.
 * - Das Team besitzt mindestens 100 Credits.
 * - Der Hacker befindet sich noch nicht auf Level 10.
 *
 * Bei erfolgreichem Training:
 *
 * "LEVEL UP!"
 * "Java-Kenntnisse wurden erfolgreich installiert."
 *
 * Bei maximalem Level:
 *
 * "ERROR: Dieser Hacker hat Java durchgespielt."
 *
 * -------------------------------------------------------------
 * OPTION 7 - ENERGY DRINKS KAUFEN
 * -------------------------------------------------------------
 *
 * Ein Energy Drink kostet fünf Credits.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Die Anzahl muss größer als 0 sein.
 * Das Teamguthaben muss ausreichen.
 *
 * Bei erfolgreichem Kauf:
 *
 * - Teamguthaben reduzieren
 * - Energy-Drink-Bestand erhöhen
 *
 * Beispiel:
 *
 * Gewünschte Anzahl: 10
 * Gesamtkosten: 50 Credits
 *
 * [OK] Virtual developer fuel delivered.
 *
 * -------------------------------------------------------------
 * OPTION 8 - TEAM ERWEITERN
 * -------------------------------------------------------------
 *
 * Ein zusätzlicher Teamplatz kostet 100 Credits.
 *
 * Fragt den Benutzer, wie viele zusätzliche Plätze
 * benötigt werden.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Gesamtkosten.
 *
 * Wenn genügend Guthaben vorhanden ist:
 *
 * - Erstellt ein größeres String-Array für die Namen.
 * - Erstellt ein größeres int-Array für die Level.
 * - Erstellt ein größeres int-Array für die Bugs.
 * - Kopiert sämtliche vorhandenen Informationen.
 * - Ersetzt die bisherigen Arrays.
 * - Zieht die Kosten vom Guthaben ab.
 *
 * Die Anzahl der registrierten Hacker verändert
 * sich durch die Erweiterung nicht.
 *
 * Achtet darauf, dass sämtliche Arrays weiterhin
 * dieselbe Länge besitzen.
 *
 * "MEMORY ALLOCATION SUCCESSFUL!"
 *
 * -------------------------------------------------------------
 * OPTION 9 - BUG-STATISTIK
 * -------------------------------------------------------------
 *
 * Gebt für jeden registrierten Hacker aus:
 *
 * - Deckname
 * - Hacker-Level
 * - Gefundene Bugs
 *
 * Berechnet anschließend:
 *
 * - Gesamtanzahl gefundener Bugs
 * - Durchschnittliche Anzahl gefundener Bugs
 * - Höchste Anzahl gefundener Bugs
 * - Erfolgreichster Hacker
 * - Höchstes Hacker-Level
 * - Anzahl der Hacker auf Level 10
 *
 * Bei einem Gleichstand genügt jeweils der erste Hacker.
 *
 * Wenn keine Hacker registriert sind, darf nicht
 * durch 0 dividiert werden.
 *
 * Wenn noch keine Bugs gefunden wurden:
 *
 * "Entweder ist unser Code perfekt oder niemand arbeitet."
 *
 * -------------------------------------------------------------
 * OPTION 10 - SYSTEMSTATUS
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Informationen aus.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *             SYSTEM REPORT
 * ========================================
 *
 * Registrierte Hacker: 3
 * Teamkapazität: 5
 * Freie Plätze: 2
 * Teamguthaben: 500 Credits
 * Energy Drinks: 20
 * Gefundene Bugs: 0
 * Abgeschlossene Missionen: 0
 *
 * ========================================
 *
 * Bei weniger als 50 Credits:
 *
 * "WARNUNG: IT-Budget befindet sich im Debug-Modus."
 *
 * Bei weniger als fünf Energy Drinks:
 *
 * "WARNUNG: Developer fuel critically low."
 *
 * Wenn keine freien Plätze vorhanden sind:
 *
 * "ERROR: HackerArrayFullException"
 *
 * Wenn kein Guthaben und keine Energy Drinks
 * mehr vorhanden sind:
 *
 * "Günther wurde offenbar zum Finanzchef ernannt."
 *
 * -------------------------------------------------------------
 * OPTION 0 - PROGRAMM BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet die Menüschleife.
 *
 * SHUTTING DOWN HACKER OS...
 * SAVING HACKER DATABASE...
 * BACKUP SUCCESSFUL...
 *
 * ERROR: Die Gummiente hat Administratorrechte erhalten.
 *
 * =============================================================
 * BONUS 1 - DAS LOGIN-SYSTEM
 * =============================================================
 *
 * Ergänzt vor dem eigentlichen Hauptmenü einen
 * simulierten Login.
 *
 * Benutzername: root
 * Trainingspasswort: sudo1337
 *
 * Der Benutzer besitzt maximal drei Versuche.
 *
 * Benutzername und Passwort müssen korrekt sein.
 *
 * Nur bei erfolgreicher Anmeldung darf das
 * Hauptmenü gestartet werden.
 *
 * Bei drei fehlgeschlagenen Versuchen:
 *
 * ACCOUNT LOCKED!
 *
 * "Die Gummiente übernimmt die Systemadministration."
 *
 * =============================================================
 * BONUS 2 - DAS HARDWARE-INVENTAR
 * =============================================================
 *
 * Erstellt ein String-Array mit folgender Hardware:
 *
 * Mechanische Tastatur
 * RGB-Gaming-Maus
 * Gaming-Monitor
 * Gummiente
 * Server
 *
 * Erstellt zusätzlich ein int-Array mit den Preisen:
 *
 * 150, 80, 300, 5, 1000
 *
 * Erstellt außerdem ein int-Array für die
 * bereits gekauften Mengen.
 *
 * Ergänzt einen Menüpunkt für einen Hardware-Shop.
 *
 * Der Benutzer darf Hardware auswählen und kaufen.
 *
 * Überprüft die ausgewählte Artikelnummer,
 * die gewünschte Menge und das verfügbare Guthaben.
 *
 * Aktualisiert bei erfolgreichem Kauf das Guthaben
 * und den Hardwarebestand.
 *
 * Wenn mindestens zehn Gummienten gekauft wurden:
 *
 * "ACHIEVEMENT UNLOCKED: RUBBER DUCK ARMY!"
 *
 * =============================================================
 * BONUS 3 - DER BUG TRACKER
 * =============================================================
 *
 * Erstellt ein String-Array mit fünf Programmierfehlern:
 *
 * Fehlendes Semikolon
 * Falscher Array-Index
 * Endlosschleife
 * NullPointerException
 * Fehlerhafte Bedingung
 *
 * Erstellt zusätzlich ein boolean-Array.
 *
 * Darin soll gespeichert werden, ob ein Fehler
 * bereits behoben wurde.
 *
 * true  = Fehler behoben
 * false = Fehler noch vorhanden
 *
 * Ergänzt einen Menüpunkt, über den ein Fehler
 * ausgewählt und als behoben markiert werden kann.
 *
 * Für jeden neu behobenen Fehler erhält das Team
 * einmalig 100 Credits.
 *
 * Bereits behobene Fehler dürfen nicht erneut
 * belohnt werden.
 *
 * Diese Fehlerliste ist unabhängig von den wiederholbaren
 * Trainingsmissionen.
 *
 * Gebt anschließend aus:
 *
 * - Anzahl offener Fehler
 * - Anzahl behobener Fehler
 * - Namen aller offenen Fehler
 *
 * Wenn sämtliche Fehler behoben wurden:
 *
 * "ACHIEVEMENT UNLOCKED: BUG FREE SOFTWARE!"
 *
 * "Neue Bugs werden mit dem nächsten Update geliefert."
 *
 * =============================================================
 * BONUS 4 - HACKER AUS DEM TEAM ENTFERNEN
 * =============================================================
 *
 * Ergänzt einen Menüpunkt, über den ein Hacker
 * aus dem Team entfernt werden kann.
 *
 * Fragt nach der ID des Hackers.
 *
 * Überprüft, ob die ID gültig ist.
 *
 * Verschiebt anschließend alle nachfolgenden
 * Array-Elemente um einen Platz nach links.
 *
 * Setzt den letzten zuvor belegten Platz zurück:
 *
 * Namen: null
 * Level: 0
 * Bugs: 0
 *
 * Reduziert die Anzahl der registrierten Hacker.
 *
 * Achtet darauf, dass alle drei Arrays gemeinsam
 * verschoben werden.
 *
 * Die historische Gesamtanzahl gefundener Bugs
 * bleibt erhalten.
 *
 * Die Bug-Statistik der aktuell registrierten Hacker
 * muss jedoch neu berechnet werden.
 *
 * "Hacker successfully uninstalled."
 *
 * =============================================================
 * BONUS 5 - RUBBER DUCK DEBUGGING
 * =============================================================
 *
 * Ergänzt ein kleines Java-Quiz.
 *
 * Erstellt ein String-Array mit folgenden Fragen:
 *
 * 1. Bei welchem Index beginnt ein Array?
 * 2. Welche Schleife läuft mindestens einmal?
 * 3. Welche Methode vergleicht den Inhalt zweier Strings?
 * 4. Welcher Operator steht für logisches UND?
 * 5. Wie heißt der Datentyp für true und false?
 *
 * Erstellt ein zweites String-Array mit den Antworten:
 *
 * 0
 * do-while
 * equals
 * &&
 * boolean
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
 * Bei fünf richtigen Antworten:
 *
 * "ACHIEVEMENT UNLOCKED: RUBBER DUCK APPROVED!"
 *
 * Bei null richtigen Antworten:
 *
 * "Die Gummiente empfiehlt eine Wiederholung von Tag 01."
 *
 * =============================================================
 * BONUS 6 - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt beim Anzeigen des Systemstatus folgende Erfolge:
 *
 * Mindestens zehn abgeschlossene Missionen:
 *
 * "ACHIEVEMENT: Keyboard Warrior"
 *
 * Mindestens 100 gefundene Bugs:
 *
 * "ACHIEVEMENT: Professional Bug Hunter"
 *
 * Mindestens zehn registrierte Hacker:
 *
 * "ACHIEVEMENT: NullPointer Corporation"
 *
 * Mindestens 5000 Credits:
 *
 * "ACHIEVEMENT: Silicon Valley Potato"
 *
 * Mindestens 100 Energy Drinks:
 *
 * "ACHIEVEMENT: Developer Fuel Warehouse"
 *
 * Mindestens drei Hacker auf Level 10:
 *
 * "ACHIEVEMENT: Elite Debugging Squad"
 *
 * Kein Guthaben und keine Energy Drinks:
 *
 * "ACHIEVEMENT: Successful Startup Founder"
 *
 * =============================================================
 * BONUS 7 - SECRET ENDING
 * =============================================================
 *
 * Wenn folgende Bedingungen gleichzeitig erfüllt sind:
 *
 * - Mindestens zehn registrierte Hacker
 * - Mindestens 50 abgeschlossene Missionen
 * - Mindestens 500 gefundene Bugs
 * - Mindestens 10000 Credits
 * - Mindestens drei Hacker auf Level 10
 *
 * Erscheint folgende Nachricht:
 *
 * ========================================
 *           SECRET ENDING UNLOCKED
 * ========================================
 *
 * NullPointer Underground ist das erfolgreichste
 * Softwareunternehmen der Welt.
 *
 * Sämtliche bekannten Bugs wurden behoben.
 *
 * Die Server funktionieren.
 *
 * Die Dokumentation ist vollständig.
 *
 * Die Mitarbeiter sind zufrieden.
 *
 * Der Drucker funktioniert allerdings immer noch nicht.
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
 * - Netzwerkprogrammierung
 * - Echten Server
 * - Kali Linux
 * - Schwarzen Kapuzenpullover
 * - 17 Monitore mit grünem Text
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * die erwarteten Datentypen eingibt.
 *
 * Achtet auf die nextLine()-Falle nach Zahleneingaben
 * und boolean-Eingaben.
 *
 * Schließt euren Scanner am Ende des Programms.
 *
 * Sämtliche Missionen, Belohnungen, Energiepunkte
 * und Verbrauchswerte sind erfundene Spielmechaniken.
 *
 * =============================================================
 * WICHTIG - WIE FANGE ICH BEIM FINAL BOSS AN?
 * =============================================================
 *
 * Ihr müsst nicht direkt wissen, wie das gesamte
 * Verwaltungssystem funktioniert.
 *
 * Geht Schritt für Schritt vor:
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
 * Versucht bei jedem Menüpunkt zunächst aufzuschreiben,
 * welche Informationen ihr benötigt und was mit diesen
 * Informationen passieren soll.
 *
 * Ihr müsst nicht alle Probleme gleichzeitig lösen.
 *
 * =============================================================
 *
 * Hollywood-Hacker:
 *
 * "I'm in!"
 *
 * Echter Entwickler:
 *
 * "Warum ist diese Variable null?"
 *
 * =============================================================
 *
 * Junior Developer:
 *
 * while (true) {
 *     System.out.println("HACKING...");
 * }
 *
 * Senior Developer:
 *
 * "Wo ist die Abbruchbedingung?"
 *
 * Junior Developer:
 *
 * "Das ist ein Feature."
 *
 * =============================================================
 */
}
