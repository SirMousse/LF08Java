package tag04.uebungen.schleifen;

public class Abenteuer {
    /*
 * =============================================================
 * THE LEGEND OF NULLPOINTER - QUEST FOR THE LOST SEMICOLON
 * =============================================================
 *
 * Willkommen im Königreich Javaria.
 *
 * Das Königreich befindet sich im absoluten Chaos.
 *
 * - Lord Exception hat das heilige Semikolon gestohlen.
 * - Der König hat sein Administratorpasswort vergessen.
 * - Die königliche Schatzkammer wurde in Excel verwaltet.
 * - Ein Drache bewacht den einzigen funktionierenden Compiler.
 * - Die Gilde der Magier verwendet JavaScript.
 * - Günther, eine mysteriöse Katze, plant die Weltherrschaft.
 *
 * Eure Aufgabe ist es, das Königreich zu retten und euch
 * vom einfachen Programmierlehrling zum legendären
 * Java-Abenteurer zu entwickeln.
 *
 * Eure Ausrüstung:
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Scanner
 * - Arrays
 * - While-Schleifen
 * - Do-While-Schleifen
 * - For-Schleifen
 *
 * =============================================================
 * BEVOR IHR ANFANGT
 * =============================================================
 *
 * Überlegt euch bei jeder Aufgabe zunächst:
 *
 * - Was soll mein Programm machen?
 * - Welche Informationen benötige ich?
 * - Welche Variablen benötige ich?
 * - Welche Entscheidungen muss mein Programm treffen?
 * - Welche Anweisungen müssen wiederholt werden?
 * - Wann soll die Wiederholung beendet werden?
 *
 * Schreibt euren Lösungsansatz zunächst als Kommentare.
 * Übersetzt anschließend die Kommentare in Java-Code.
 *
 * Die einzelnen Level können unabhängig voneinander
 * bearbeitet werden.
 *
 * Ihr müsst nicht direkt die gesamte Lösung kennen.
 *
 * Auch ein legendärer Abenteurer beginnt auf Level 1.
 *
 * =============================================================
 * LEVEL 1 - DAS TRAININGSLAGER
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Bevor ihr das Königreich retten dürft, müsst ihr
 * zehn Trainingsangriffe durchführen.
 *
 * Gebt mithilfe einer for-Schleife folgende Meldungen aus:
 *
 * Angriff 1: Holzschwert geschwungen!
 * Angriff 2: Holzschwert geschwungen!
 * Angriff 3: Holzschwert geschwungen!
 * ...
 * Angriff 10: Holzschwert geschwungen!
 *
 * Nach der Schleife:
 *
 * TRAINING COMPLETE!
 *
 * "Du hast erfolgreich einen Baum beleidigt."
 *
 * BONUS:
 *
 * Für jeden Trainingsangriff erhaltet ihr fünf
 * Erfahrungspunkte.
 *
 * Berechnet die insgesamt erhaltenen Erfahrungspunkte
 * innerhalb der Schleife.
 *
 * =============================================================
 * LEVEL 2 - DER VERHUNGERNDE DRACHE
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Ein Drache besitzt acht virtuelle Hungerpunkte.
 *
 * Solange der Drache hungrig ist, erhält er
 * pro Schleifendurchlauf ein Stück Fleisch.
 *
 * Jedes Stück Fleisch reduziert seinen Hunger um eins.
 *
 * Beispiel:
 *
 * Drache erhält Fleisch.
 * Verbleibender Hunger: 7
 *
 * Drache erhält Fleisch.
 * Verbleibender Hunger: 6
 *
 * ...
 *
 * Verbleibender Hunger: 0
 *
 * DRAGON FEEDING COMPLETE!
 *
 * "Der Drache möchte jetzt Nachtisch."
 *
 * BONUS:
 *
 * Ein Stück Fleisch kostet drei Goldmünzen.
 *
 * Berechnet die gesamten Futterkosten.
 *
 * =============================================================
 * LEVEL 3 - DER DEFEKTE ZAUBERSTAB
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Ihr habt bei einem zwielichtigen Händler einen
 * gebrauchten Zauberstab gekauft.
 *
 * Leider besitzt dieser einen Softwarefehler.
 *
 * Jeder Zauberspruch wird mehrfach ausgeführt.
 *
 * Fragt den Benutzer:
 *
 * - Welcher Zauberspruch soll ausgeführt werden?
 * - Wie oft soll er ausgeführt werden?
 *
 * Beispiel:
 *
 * Zauberspruch: Feuerball
 * Wiederholungen: 3
 *
 * Zauber 1: Feuerball!
 * Zauber 2: Feuerball!
 * Zauber 3: Feuerball!
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Der Zauberstab befindet sich im Overclocking-Modus."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * ERROR: MagicNotFoundException
 *
 * In diesem Fall soll kein Zauberspruch ausgeführt werden.
 *
 * BONUS:
 *
 * Jeder Zauberspruch kostet fünf Magiepunkte.
 *
 * Berechnet den gesamten Magieverbrauch.
 *
 * =============================================================
 * LEVEL 4 - FLUCHT AUS DEM DUNGEON
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: While-Schleife und Scanner
 * Zeit: ca. 5 Minuten
 *
 * Ihr habt versehentlich einen verfluchten Hebel betätigt.
 *
 * Das magische Portal schließt sich in wenigen Sekunden.
 *
 * Fragt den Benutzer, wie viele Sekunden verbleiben.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Portal schließt in: 5 Sekunden
 * Portal schließt in: 4 Sekunden
 * Portal schließt in: 3 Sekunden
 * Portal schließt in: 2 Sekunden
 * Portal schließt in: 1 Sekunde
 *
 * PORTAL CLOSED!
 *
 * "Dein Gruppenmitglied hat noch schnell Loot eingesammelt."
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
 * In diesem Fall darf PORTAL CLOSED nicht ausgegeben werden.
 *
 * =============================================================
 * LEVEL 5 - DIE CHARAKTERERSTELLUNG
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Jeder Abenteurer benötigt einen Charakter.
 *
 * Fragt den Benutzer nach seinem Namen und seiner Stärke.
 *
 * Die Stärke muss zwischen 1 und 100 liegen.
 *
 * Solange eine ungültige Stärke eingegeben wird,
 * muss die Eingabe wiederholt werden.
 *
 * Beispiel:
 *
 * Stärke: -10
 *
 * ERROR: Negative Muskelmasse erkannt.
 *
 * Stärke: 9001
 *
 * ERROR: Du bist nicht Son Goku.
 *
 * Stärke: 75
 *
 * CHARACTER CREATED!
 *
 * Gebt anschließend den entsprechenden Rang aus:
 *
 * 1 - 20:
 * "Bewaffneter Praktikant"
 *
 * 21 - 40:
 * "Professioneller Holzschwertbesitzer"
 *
 * 41 - 60:
 * "Abenteurer"
 *
 * 61 - 80:
 * "Elite-Krieger"
 *
 * 81 - 99:
 * "Legendärer Champion"
 *
 * 100:
 * "Final Boss mit Administratorrechten"
 *
 * =============================================================
 * LEVEL 6 - DAS TOR DER GUMMIENTE
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Strings und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * Ein magisches Tor versperrt den Weg zum Königreich.
 *
 * Das Tor wird von einer sprechenden Gummiente bewacht.
 *
 * Das geheime Passwort lautet:
 *
 * sudo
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
 * Gummiente:
 * "Du besitzt keine ausreichenden Berechtigungen."
 *
 * Bei korrektem Passwort:
 *
 * ACCESS GRANTED!
 *
 * "Root-Rechte für das Königreich wurden erteilt."
 *
 * BONUS:
 *
 * Der Benutzer besitzt maximal drei Versuche.
 *
 * Gebt nach jeder falschen Eingabe aus, wie viele
 * Versuche noch vorhanden sind.
 *
 * Nach drei falschen Versuchen:
 *
 * QUEST FAILED!
 *
 * "Die Gummiente hat deinen Account gesperrt."
 *
 * =============================================================
 * LEVEL 7 - DAS LEGENDÄRE SCHWERT
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Beim Händler gibt es ein legendäres Schwert.
 *
 * Name: Blade of NullPointer
 * Kaufpreis: 500 Goldmünzen
 * Startguthaben: 0 Goldmünzen
 *
 * Um das Schwert kaufen zu können, müsst ihr
 * verschiedene Nebenquests erledigen.
 *
 * Fragt den Benutzer wiederholt, wie viele Goldmünzen
 * durch eine Nebenquest verdient wurden.
 *
 * Addiert jede gültige Belohnung zum Guthaben.
 *
 * Belohnungen müssen größer als 0 sein.
 *
 * Gebt nach jeder gültigen Eingabe aus:
 *
 * - Aktuelles Guthaben
 * - Noch benötigte Goldmünzen (mindestens 0)
 *
 * Sobald mindestens 500 Goldmünzen vorhanden sind,
 * wird das Schwert gekauft.
 *
 * Zieht den Kaufpreis vom Guthaben ab.
 *
 * Beispiel:
 *
 * Quest-Belohnung: 200
 * Guthaben: 200
 * Fehlende Goldmünzen: 300
 *
 * Quest-Belohnung: 350
 *
 * ACHIEVEMENT UNLOCKED: LEGENDARY WEAPON!
 *
 * Verbleibendes Guthaben: 50 Goldmünzen
 *
 * Händler:
 * "Batterien sind nicht im Lieferumfang enthalten."
 *
 * BONUS:
 *
 * Zählt, wie viele erfolgreiche Nebenquests
 * abgeschlossen wurden.
 *
 * =============================================================
 * LEVEL 8 - DAS INVENTAR DES ABENTEURERS
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Gegenständen:
 *
 * Holzschwert
 * Lederschild
 * Heiltrank
 * Magischer Schlüssel
 * Gummiente
 * Verdächtige Kartoffel
 *
 * Gebt sämtliche Gegenstände mithilfe einer for-Schleife aus.
 *
 * Beispiel:
 *
 * Inventarplatz 1: Holzschwert
 * Inventarplatz 2: Lederschild
 * Inventarplatz 3: Heiltrank
 * ...
 * Inventarplatz 6: Verdächtige Kartoffel
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jeden Gegenstand eine individuelle Meldung aus.
 *
 * Holzschwert:
 * "Schaden: überschaubar."
 *
 * Lederschild:
 * "Schützt vor kleinen Steinen und schlechten Bewertungen."
 *
 * Heiltrank:
 * "Schmeckt verdächtig nach Erdbeermilch."
 *
 * Magischer Schlüssel:
 * "Öffnet Türen. Außer wenn die Quest verbuggt ist."
 *
 * Gummiente:
 * "Erhöht die Debugging-Fähigkeiten um 100 Prozent."
 *
 * Verdächtige Kartoffel:
 * "Questgegenstand. Kann nicht verkauft werden."
 *
 * =============================================================
 * LEVEL 9 - DIE ABENTEURERGILDE
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * Ihr gründet eure eigene Abenteurergilde.
 *
 * Fragt den Benutzer, wie viele Abenteurer
 * registriert werden sollen.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt zwei String-Arrays mit dieser Größe:
 *
 * - Namen der Abenteurer
 * - Charakterklassen
 *
 * Fragt für jeden Abenteurer nach seinem Namen.
 *
 * Zeigt anschließend folgende Auswahl an:
 *
 * 1. Krieger
 * 2. Magier
 * 3. Schurke
 * 4. Heiler
 * 5. Java Developer
 *
 * Ungültige Auswahlen müssen erneut abgefragt werden.
 *
 * Speichert den Namen und die Charakterklasse
 * am gleichen Index der beiden Arrays.
 *
 * Gebt am Ende sämtliche Gildenmitglieder aus.
 *
 * Beispiel:
 *
 * ========================================
 *              GUILD MEMBERS
 * ========================================
 *
 * Sir Java        | Krieger
 * Gandalf.exe     | Magier
 * Darth Kartoffel | Schurke
 * Doctor Debug    | Heiler
 * Lord Compiler   | Java Developer
 *
 * ========================================
 *
 * GUILD REGISTRATION COMPLETE!
 *
 * BONUS:
 *
 * Zählt, wie viele Mitglieder jeder Charakterklasse
 * angehören.
 *
 * Wenn kein Heiler vorhanden ist:
 *
 * "WARNUNG: Die Gruppe besteht ausschließlich aus DPS."
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: QUEST ITEM NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Ihr steht vor einer verschlossenen Schatzkammer.
 *
 * Leider wisst ihr nicht, ob sich der benötigte
 * Schlüssel in eurem Inventar befindet.
 *
 * Erstellt folgendes Array:
 *
 * Heiltrank
 * Holzschwert
 * Gummiente
 * Goldener Schlüssel
 * Magischer Stein
 * Kartoffel
 *
 * Fragt den Benutzer, welcher Gegenstand gesucht werden soll.
 *
 * Durchsucht das Inventar mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchter Gegenstand: goldener schlüssel
 *
 * Gegenstand gefunden!
 * Name: Goldener Schlüssel
 * Array-Index: 3
 * Inventarplatz: 4
 *
 * Wenn der Gegenstand nicht gefunden wurde:
 *
 * ERROR 404: Item not found.
 *
 * "Vielleicht wurde der Gegenstand an einen NPC verkauft."
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob der Gegenstand gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Inventarplätze überprüft wurden.
 *
 * Beendet die Suche, sobald der erste passende
 * Gegenstand gefunden wurde.
 *
 * =============================================================
 * LEVEL 11 - DIE GROSSE LOOT-STATISTIK
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Parallele Arrays und Berechnungen
 * Zeit: ca. 10-15 Minuten
 *
 * Nach einem erfolgreichen Dungeon habt ihr
 * verschiedene Schätze gefunden.
 *
 * Erstellt zwei Arrays.
 *
 * Gegenstände:
 *
 * Goldener Ring
 * Verfluchtes Schwert
 * Magischer Kristall
 * Alte Socke
 * Legendäre Gummiente
 *
 * Verkaufswerte in Goldmünzen:
 *
 * 150, 300, 250, 1, 999
 *
 * Beide Arrays gehören zusammen.
 *
 * Der Gegenstand an Index 0 besitzt den Verkaufswert
 * aus Index 0 des anderen Arrays.
 *
 * Gebt zunächst alle Gegenstände mit ihren Werten aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamtwert sämtlicher Gegenstände
 * - Durchschnittlicher Gegenstandswert
 * - Wertvollster Gegenstand
 * - Wertlosester Gegenstand
 * - Anzahl der Gegenstände mit einem Wert über 200
 *
 * Bei einem Gleichstand genügt jeweils der erste Gegenstand.
 *
 * Erwartetes Ergebnis:
 *
 * ========================================
 *                LOOT REPORT
 * ========================================
 *
 * Gegenstände: 5
 * Gesamtwert: 1700 Goldmünzen
 * Durchschnitt: 340.0 Goldmünzen
 *
 * Wertvollster Gegenstand:
 * Legendäre Gummiente (999 Goldmünzen)
 *
 * Wertlosester Gegenstand:
 * Alte Socke (1 Goldmünze)
 *
 * Gegenstände über 200 Goldmünzen: 3
 *
 * ========================================
 *
 * BONUS 1:
 *
 * Lasst den Benutzer die Verkaufswerte selbst eingeben.
 *
 * Negative Werte müssen erneut abgefragt werden.
 *
 * BONUS 2:
 *
 * Der Händler zahlt nur 80 Prozent des Gesamtwertes.
 *
 * Berechnet den tatsächlichen Verkaufserlös.
 *
 * BONUS 3:
 *
 * Gebt für jeden Gegenstand eine Seltenheitsstufe aus.
 *
 * 500 oder mehr: Legendär
 * 300 - 499: Episch
 * 100 - 299: Selten
 * 10 - 99: Gewöhnlich
 * 0 - 9: Digitaler Sondermüll
 *
 * =============================================================
 * LEVEL 12 - INVENTORY FULL
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Euer Inventar besitzt fünf Plätze.
 *
 * Sämtliche Plätze sind bereits belegt:
 *
 * Holzschwert
 * Lederschild
 * Heiltrank
 * Magischer Schlüssel
 * Gummiente
 *
 * Nach einem Bosskampf findet ihr einen neuen Gegenstand:
 *
 * Blade of NullPointer
 *
 * Leider ist euer Inventar voll.
 *
 * Da Arrays eine feste Größe besitzen, könnt ihr
 * das Schwert nicht einfach anhängen.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert sämtliche bisherigen Gegenstände mithilfe
 * einer for-Schleife in das neue Array.
 *
 * Fügt das legendäre Schwert hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt sämtliche Gegenstände und die neue Kapazität aus.
 *
 * Erwartetes Ergebnis:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * Inventarplatz 1: Holzschwert
 * Inventarplatz 2: Lederschild
 * ...
 * Inventarplatz 6: Blade of NullPointer
 *
 * INVENTORY EXPANSION SUCCESSFUL!
 *
 * "Du hast einen größeren Rucksack freigeschaltet."
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche
 * Inventarplätze benötigt werden.
 *
 * Erstellt ein entsprechend größeres Array.
 *
 * Fragt anschließend nach den neuen Gegenständen.
 *
 * =============================================================
 * LEVEL 13 - THE DUNGEON OF NULLPOINTER
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Schleifen, Scanner, Bedingungen und Operatoren
 * Zeit: ca. 20-30 Minuten
 *
 * Entwickelt ein kleines rundenbasiertes Rollenspiel.
 *
 * Ihr habt den Dungeon von Lord Exception betreten.
 *
 * Der Ausgang wird von einem mächtigen Troll bewacht.
 *
 * -------------------------------------------------------------
 * CHARAKTERERSTELLUNG
 * -------------------------------------------------------------
 *
 * Fragt den Benutzer nach seinem Namen und seiner Klasse.
 *
 * 1. Krieger
 * 2. Magier
 * 3. Schurke
 * 4. Java Developer
 *
 * KRIEGER:
 *
 * Lebenspunkte: 150
 * Magiepunkte: 50
 * Angriffsstärke: 35
 * Heiltränke: 3
 *
 * MAGIER:
 *
 * Lebenspunkte: 80
 * Magiepunkte: 150
 * Angriffsstärke: 45
 * Heiltränke: 2
 *
 * SCHURKE:
 *
 * Lebenspunkte: 100
 * Magiepunkte: 80
 * Angriffsstärke: 30
 * Heiltränke: 4
 *
 * JAVA DEVELOPER:
 *
 * Lebenspunkte: 100
 * Magiepunkte: 100
 * Angriffsstärke: 40
 * Heiltränke: 3
 *
 * Speichert die maximalen Lebenspunkte und Magiepunkte
 * zusätzlich in eigenen Variablen.
 *
 * Ungültige Klassenauswahlen müssen erneut abgefragt werden.
 *
 * -------------------------------------------------------------
 * GEGNER
 * -------------------------------------------------------------
 *
 * Name: Troll of StackOverflow
 * Lebenspunkte: 200
 * Angriffsstärke: 20
 *
 * Besondere Fähigkeit:
 * Beantwortet jede Frage mit "Duplicate Question".
 *
 * -------------------------------------------------------------
 * KAMPFMENÜ
 * -------------------------------------------------------------
 *
 * Solange beide Charaktere noch Lebenspunkte besitzen
 * und der Spieler nicht geflohen ist, erscheint
 * folgendes Menü:
 *
 * ========================================
 *              DUNGEON BATTLE
 * ========================================
 *
 * 1. Normaler Angriff
 * 2. Magischer Angriff
 * 3. Verteidigen
 * 4. Heiltrank verwenden
 * 5. Magiepunkte regenerieren
 * 6. Gummiente um Hilfe bitten
 * 7. Kampfstatus anzeigen
 * 0. Fliehen
 *
 * ========================================
 *
 * -------------------------------------------------------------
 * OPTION 1 - NORMALER ANGRIFF
 * -------------------------------------------------------------
 *
 * Der Gegner verliert Lebenspunkte entsprechend
 * der Angriffsstärke des Spielers.
 *
 * Wenn der Gegner anschließend noch lebt,
 * greift er den Spieler an.
 *
 * Der Spieler verliert 20 Lebenspunkte.
 *
 * -------------------------------------------------------------
 * OPTION 2 - MAGISCHER ANGRIFF
 * -------------------------------------------------------------
 *
 * Der magische Angriff kostet 25 Magiepunkte.
 *
 * Bei ausreichenden Magiepunkten:
 *
 * - Magiepunkte um 25 reduzieren
 * - Gegner verliert 60 Lebenspunkte
 *
 * Wenn der Gegner anschließend noch lebt,
 * greift er den Spieler an.
 *
 * Bei zu wenig Magiepunkten:
 *
 * ERROR: InsufficientManaException
 *
 * In diesem Fall erfolgt kein gegnerischer Angriff.
 *
 * -------------------------------------------------------------
 * OPTION 3 - VERTEIDIGEN
 * -------------------------------------------------------------
 *
 * Der Spieler hebt seinen Schild.
 *
 * Der nächste gegnerische Angriff verursacht
 * nur fünf Lebenspunkte Schaden.
 *
 * "Firewall erfolgreich aktiviert."
 *
 * -------------------------------------------------------------
 * OPTION 4 - HEILTRANK VERWENDEN
 * -------------------------------------------------------------
 *
 * Wenn mindestens ein Heiltrank vorhanden ist
 * und der Spieler nicht vollständig gesund ist:
 *
 * - Lebenspunkte um 40 erhöhen
 * - Heiltrankbestand um eins reduzieren
 *
 * Die maximalen Lebenspunkte dürfen nicht
 * überschritten werden.
 *
 * Der Gegner greift anschließend an.
 *
 * Bei fehlenden Heiltränken oder voller Gesundheit
 * erfolgt keine Aktion und kein gegnerischer Angriff.
 *
 * -------------------------------------------------------------
 * OPTION 5 - MAGIEPUNKTE REGENERIEREN
 * -------------------------------------------------------------
 *
 * Der Spieler regeneriert 30 Magiepunkte.
 *
 * Die maximalen Magiepunkte dürfen nicht
 * überschritten werden.
 *
 * Der Gegner greift anschließend an.
 *
 * "Mana successfully recharged."
 *
 * -------------------------------------------------------------
 * OPTION 6 - GUMMIENTE UM HILFE BITTEN
 * -------------------------------------------------------------
 *
 * Die magische Gummiente kann pro Kampf
 * genau einmal helfen.
 *
 * Beim ersten Aufruf:
 *
 * - Gegner verliert 80 Lebenspunkte
 * - Spieler erhält 20 Lebenspunkte zurück
 *
 * Die maximalen Lebenspunkte dürfen nicht
 * überschritten werden.
 *
 * In dieser Runde greift der Gegner nicht zurück.
 *
 * Speichert mithilfe einer boolean-Variable,
 * dass die Gummiente bereits geholfen hat.
 *
 * Bei weiteren Aufrufen:
 *
 * ERROR: RubberDuckUnavailableException
 *
 * "Die Gummiente befindet sich im Feierabend."
 *
 * -------------------------------------------------------------
 * OPTION 7 - KAMPFSTATUS ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Kampfwerte aus.
 *
 * Beispiel:
 *
 * ========================================
 *              PLAYER STATUS
 * ========================================
 *
 * Name: Sir Java
 * Klasse: Krieger
 * Lebenspunkte: 130 / 150
 * Magiepunkte: 50 / 50
 * Angriffsstärke: 35
 * Heiltränke: 3
 * Gegner-Lebenspunkte: 165
 * Gummiente verfügbar: true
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
 * Troll:
 * "Skill Issue."
 *
 * -------------------------------------------------------------
 * UNGÜLTIGE EINGABE
 * -------------------------------------------------------------
 *
 * ERROR 404: Action not found.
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
 * "Du wurdest zum dekorativen Skelett im Dungeon."
 *
 * Wenn der Gegner keine Lebenspunkte mehr besitzt:
 *
 * VICTORY!
 *
 * Belohnung: 500 Goldmünzen
 *
 * ACHIEVEMENT UNLOCKED: TROLL DEBUGGER!
 *
 * Wenn der Spieler geflohen ist:
 *
 * QUEST ABORTED!
 *
 * Lebenspunkte, Magiepunkte und Heiltränke dürfen
 * niemals negativ werden.
 *
 * BONUS:
 *
 * Zählt zusätzlich:
 *
 * - Erfolgreiche Angriffe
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
 * THE LEGEND OF NULLPOINTER: ADVENTURE OS
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 60-120 Minuten oder länger
 *
 * Der König von Javaria benötigt eine neue Software
 * zur Verwaltung seiner Abenteurergilde.
 *
 * Die bisherige Gildenverwaltung besteht aus:
 *
 * - Einer Excel-Tabelle
 * - Drei Pergamentrollen
 * - Einer Diskette
 * - Einer verdächtigen Kartoffel
 *
 * Der königliche Systemadministrator wurde von
 * einem Drachen gefressen.
 *
 * Entwickelt ein vollständiges Abenteuersystem
 * mit Charakterverwaltung, Quests, Inventar,
 * Ressourcen und Erfahrungspunkten.
 *
 * -------------------------------------------------------------
 * STARTBEDINGUNGEN
 * -------------------------------------------------------------
 *
 * Gildenkapazität: 8
 * Registrierte Abenteurer: 5
 * Gildenguthaben: 500 Goldmünzen
 * Heiltrankbestand: 20
 * Vergangene Tage: 0
 * Abgeschlossene Quests: 0
 * Insgesamt gesammelte Erfahrungspunkte: 0
 *
 * Erstellt folgende parallele Arrays:
 *
 * String-Array: Namen der Abenteurer
 * String-Array: Charakterklassen
 * int-Array: Angriffsstärke
 * int-Array: Erfahrungspunkte
 *
 * Alle vier Arrays besitzen dieselbe Länge.
 *
 * Bereits registrierte Abenteurer:
 *
 * Name              Klasse           Stärke    XP
 *
 * Sir Java          Krieger            40       0
 * Gandalf.exe       Magier             70       0
 * Darth Kartoffel   Schurke            30       0
 * Doctor Debug      Heiler             20       0
 * Lord Compiler     Java Developer     90       0
 *
 * ========================================
 *               ADVENTURE OS
 * ========================================
 *
 *  1. Abenteurer anzeigen
 *  2. Abenteurer registrieren
 *  3. Abenteurer umbenennen
 *  4. Abenteurer suchen
 *  5. Quest starten
 *  6. Abenteurer trainieren
 *  7. Heiltränke kaufen
 *  8. Gilde erweitern
 *  9. Nächsten Tag starten
 * 10. Gildenstatistik anzeigen
 * 11. Charakterklassen anzeigen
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
 * OPTION 1 - ABENTEURER ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche registrierten Abenteurer aus.
 *
 * Beispiel:
 *
 * ID 1 | Sir Java | Krieger | Stärke: 40 | XP: 0
 * ID 2 | Gandalf.exe | Magier | Stärke: 70 | XP: 0
 * ID 3 | Darth Kartoffel | Schurke | Stärke: 30 | XP: 0
 *
 * Freie Array-Plätze sollen nicht ausgegeben werden.
 *
 * -------------------------------------------------------------
 * OPTION 2 - ABENTEURER REGISTRIEREN
 * -------------------------------------------------------------
 *
 * Fragt nach folgenden Informationen:
 *
 * - Vollständiger Name
 * - Alter
 * - Angriffsstärke
 * - Besitzt eine Waffe? (boolean)
 * - Charakterklasse
 *
 * Erlaubte Charakterklassen:
 *
 * Krieger
 * Magier
 * Schurke
 * Heiler
 * Java Developer
 *
 * Ein Abenteurer darf aufgenommen werden, wenn:
 *
 * - Der Name nicht leer ist.
 * - Der Name noch nicht vergeben wurde.
 * - Das Alter mindestens 18 beträgt.
 * - Die Angriffsstärke zwischen 1 und 100 liegt.
 * - Eine Waffe vorhanden ist.
 * - Die Charakterklasse gültig ist.
 * - Noch ein freier Platz im Array vorhanden ist.
 *
 * Überprüft mithilfe einer Schleife, ob der Name
 * bereits vergeben wurde.
 *
 * Groß- und Kleinschreibung spielen keine Rolle.
 *
 * Speichert anschließend den Namen, die Klasse
 * und die Angriffsstärke in den entsprechenden Arrays.
 *
 * Die Erfahrungspunkte beginnen bei 0.
 *
 * Erhöht die Anzahl der registrierten Abenteurer.
 *
 * Alter und Waffenbesitz müssen nicht dauerhaft
 * gespeichert werden.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * NEW ADVENTURER REGISTERED!
 *
 * Bei fehlender Waffe:
 *
 * ERROR: WeaponNotFoundException
 *
 * "Mit einem USB-Stick besiegt man keinen Drachen."
 *
 * -------------------------------------------------------------
 * OPTION 3 - ABENTEURER UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Abenteurer mit ihrer ID an.
 *
 * Fragt nach der ID und dem neuen Namen.
 *
 * Überprüft:
 *
 * - Existiert die ausgewählte ID?
 * - Ist der neue Name nicht leer?
 * - Ist der Name nicht bereits einem anderen
 *   Abenteurer zugeordnet?
 *
 * Überschreibt anschließend den bisherigen Namen.
 *
 * Beispiel:
 *
 * Darth Kartoffel
 *
 * wird zu:
 *
 * Darth Kartoffel - Lord of the Pommes
 *
 * Klasse, Angriffsstärke und Erfahrungspunkte
 * bleiben unverändert.
 *
 * -------------------------------------------------------------
 * OPTION 4 - ABENTEURER SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach dem Namen eines Abenteurers.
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
 * - Charakterklasse
 * - Angriffsstärke
 * - Erfahrungspunkte
 *
 * Wenn niemand gefunden wurde:
 *
 * ERROR 404: Adventurer not found.
 *
 * "Der Abenteurer befindet sich vermutlich in der Taverne."
 *
 * -------------------------------------------------------------
 * OPTION 5 - QUEST STARTEN
 * -------------------------------------------------------------
 *
 * Erstellt folgende Quests:
 *
 * ========================================
 *               QUEST BOARD
 * ========================================
 *
 * 1. Ratten im Keller vertreiben
 *    Mindeststärke: 10
 *    Belohnung: 30 Goldmünzen
 *    Heiltrankverbrauch: 1
 *    Erfahrungspunkte: 10
 *
 * 2. Verlorene Gummiente finden
 *    Mindeststärke: 25
 *    Belohnung: 60 Goldmünzen
 *    Heiltrankverbrauch: 2
 *    Erfahrungspunkte: 25
 *
 * 3. Goblin-Dungeon erkunden
 *    Mindeststärke: 50
 *    Belohnung: 150 Goldmünzen
 *    Heiltrankverbrauch: 3
 *    Erfahrungspunkte: 50
 *
 * 4. Den verfluchten Troll besiegen
 *    Mindeststärke: 75
 *    Belohnung: 300 Goldmünzen
 *    Heiltrankverbrauch: 5
 *    Erfahrungspunkte: 100
 *
 * 5. Den Drachen des Compilers besiegen
 *    Mindeststärke: 100
 *    Belohnung: 1000 Goldmünzen
 *    Heiltrankverbrauch: 10
 *    Erfahrungspunkte: 250
 *
 * 0. Quest abbrechen
 *
 * ========================================
 *
 * Fragt den Benutzer:
 *
 * - Welche Quest soll gestartet werden?
 * - Welcher Abenteurer soll die Quest durchführen?
 *
 * Eine Quest ist nur erfolgreich, wenn:
 *
 * - Die Quest existiert.
 * - Der ausgewählte Abenteurer existiert.
 * - Die Angriffsstärke des Abenteurers ausreicht.
 * - Genügend Heiltränke vorhanden sind.
 *
 * Bei einer erfolgreichen Quest:
 *
 * - Belohnung zum Gildenguthaben addieren
 * - Heiltrankbestand reduzieren
 * - Erfahrungspunkte des Abenteurers erhöhen
 * - Gesamterfahrungspunkte erhöhen
 * - Abgeschlossene Quests um eins erhöhen
 *
 * Beispiel mit den Startwerten:
 *
 * Abenteurer: Lord Compiler
 * Quest: Den verfluchten Troll besiegen
 *
 * LOADING DUNGEON...
 * CHECKING PLAYER STATS...
 * EXECUTING QUEST...
 *
 * QUEST COMPLETE!
 *
 * Belohnung: 300 Goldmünzen
 * Erfahrungspunkte: 100
 * Verbrauchte Heiltränke: 5
 *
 * Neues Gildenguthaben: 800 Goldmünzen
 * Verbleibende Heiltränke: 15
 *
 * Bei einer fehlgeschlagenen Quest dürfen sich
 * keine Bestände oder Statistiken verändern.
 *
 * Quests dürfen wiederholt werden.
 * Jede Wiederholung gilt als neue Quest.
 *
 * -------------------------------------------------------------
 * OPTION 6 - ABENTEURER TRAINIEREN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Abenteurer mit ihrer Angriffsstärke an.
 *
 * Fragt nach der ID des Abenteurers,
 * der trainiert werden soll.
 *
 * Ein Training kostet 50 Goldmünzen.
 *
 * Bei erfolgreichem Training steigt die
 * Angriffsstärke um zehn Punkte.
 *
 * Die maximale Angriffsstärke beträgt 100.
 *
 * Voraussetzungen:
 *
 * - Der Abenteurer existiert.
 * - Mindestens 50 Goldmünzen sind vorhanden.
 * - Die Angriffsstärke liegt unter 100.
 *
 * Bei erfolgreichem Training:
 *
 * PLAYER UPGRADE SUCCESSFUL!
 *
 * Bei maximaler Stärke:
 *
 * "Dieser Charakter benötigt einen neuen Skilltree."
 *
 * -------------------------------------------------------------
 * OPTION 7 - HEILTRÄNKE KAUFEN
 * -------------------------------------------------------------
 *
 * Ein Händler bietet Heiltränke an.
 *
 * Ein Heiltrank kostet zehn Goldmünzen.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Die Anzahl muss größer als 0 sein.
 * Das Gildenguthaben muss ausreichen.
 *
 * Bei erfolgreichem Kauf:
 *
 * - Gildenguthaben reduzieren
 * - Heiltrankbestand erhöhen
 *
 * Beispiel:
 *
 * Gewünschte Heiltränke: 10
 * Gesamtkosten: 100 Goldmünzen
 *
 * POTION DELIVERY SUCCESSFUL!
 *
 * Händler:
 * "Keine Rückgabe bei magischen Nebenwirkungen."
 *
 * -------------------------------------------------------------
 * OPTION 8 - GILDE ERWEITERN
 * -------------------------------------------------------------
 *
 * Ein zusätzlicher Gildenplatz kostet 100 Goldmünzen.
 *
 * Fragt den Benutzer, wie viele zusätzliche Plätze
 * benötigt werden.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Gesamtkosten.
 *
 * Wenn genügend Goldmünzen vorhanden sind:
 *
 * - Erstellt ein größeres String-Array für die Namen.
 * - Erstellt ein größeres String-Array für die Klassen.
 * - Erstellt ein größeres int-Array für die Stärke.
 * - Erstellt ein größeres int-Array für die XP.
 * - Kopiert sämtliche vorhandenen Informationen.
 * - Ersetzt die bisherigen Arrays.
 * - Zieht die Kosten vom Gildenguthaben ab.
 *
 * Die Anzahl der registrierten Abenteurer verändert
 * sich durch die Erweiterung nicht.
 *
 * Sämtliche Abenteurer-Arrays müssen weiterhin
 * dieselbe Länge besitzen.
 *
 * GUILD EXPANSION SUCCESSFUL!
 *
 * "Der König hat ein weiteres Zimmer freigeschaltet."
 *
 * -------------------------------------------------------------
 * OPTION 9 - NÄCHSTEN TAG STARTEN
 * -------------------------------------------------------------
 *
 * Jeder virtuelle Abenteuertag verbraucht Ressourcen.
 *
 * Pro registriertem Abenteurer wird ein Heiltrank benötigt.
 *
 * Zusätzlich kostet jeder Tag 20 Goldmünzen.
 *
 * Wenn keine Abenteurer registriert sind, kann
 * kein neuer Tag gestartet werden.
 *
 * Überprüft, ob beide Bestände ausreichen.
 *
 * Wenn genügend Ressourcen vorhanden sind:
 *
 * - Heiltrankbestand reduzieren
 * - Gildenguthaben reduzieren
 * - Anzahl der vergangenen Tage um eins erhöhen
 *
 * Gebt mithilfe einer Schleife für jeden Abenteurer
 * eine individuelle Meldung aus.
 *
 * Sir Java:
 * "Trainiert mit seinem Holzschwert."
 *
 * Gandalf.exe:
 * "Installiert neue Zaubersprüche."
 *
 * Darth Kartoffel:
 * "Hat sich unauffällig in die Küche geschlichen."
 *
 * Doctor Debug:
 * "Repariert die Lebenspunkte der Gruppe."
 *
 * Lord Compiler:
 * "Hat sämtliche Quests bereits automatisiert."
 *
 * Günther:
 * "Arbeitet an seiner Weltherrschaft."
 *
 * Für alle anderen Abenteurer genügt eine Standardmeldung.
 *
 * Beispiel mit den Startwerten:
 *
 * DAY 1 COMPLETED!
 *
 * Verbrauchte Heiltränke: 5
 * Verbleibende Heiltränke: 15
 * Verbleibendes Guthaben: 480 Goldmünzen
 *
 * Wenn die Bestände nicht ausreichen, kann der
 * nächste Tag nicht gestartet werden.
 *
 * Sämtliche Werte bleiben in diesem Fall unverändert.
 *
 * Bei jedem fünften erfolgreich abgeschlossenen Tag:
 *
 * ACHIEVEMENT UNLOCKED: GUILD SURVIVOR!
 *
 * Verwendet hierfür den Modulo-Operator.
 *
 * -------------------------------------------------------------
 * OPTION 10 - GILDENSTATISTIK ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Informationen aus.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *               GUILD REPORT
 * ========================================
 *
 * Vergangene Tage: 0
 * Registrierte Abenteurer: 5
 * Gildenkapazität: 8
 * Freie Plätze: 3
 * Gildenguthaben: 500 Goldmünzen
 * Heiltränke: 20
 * Abgeschlossene Quests: 0
 * Gesamterfahrungspunkte: 0
 *
 * ========================================
 *
 * Berechnet zusätzlich:
 *
 * - Gesamte Angriffsstärke aller Abenteurer
 * - Durchschnittliche Angriffsstärke
 * - Abenteurer mit der höchsten Angriffsstärke
 * - Abenteurer mit der niedrigsten Angriffsstärke
 * - Abenteurer mit den meisten Erfahrungspunkten
 * - Anzahl der Abenteurer mit Angriffsstärke 100
 *
 * Bei einem Gleichstand genügt jeweils der erste Abenteurer.
 *
 * Wenn keine Abenteurer registriert sind, darf
 * nicht durch 0 dividiert werden.
 *
 * Berechnet außerdem, wie viele vollständige Tage
 * mit den vorhandenen Ressourcen noch möglich wären.
 *
 * Berücksichtigt dabei sowohl den Heiltrankbestand
 * als auch das Gildenguthaben.
 *
 * Der kleinere der beiden Werte entscheidet.
 *
 * Wenn keine Abenteurer registriert sind,
 * soll keine Tagesberechnung durchgeführt werden.
 *
 * Bei weniger als 50 Goldmünzen:
 *
 * "WARNUNG: Die Gilde befindet sich in einer Finanzkrise."
 *
 * Wenn nicht genügend Heiltränke für einen
 * weiteren Tag vorhanden sind:
 *
 * CRITICAL ERROR: InsufficientPotionException
 *
 * Wenn keine freien Gildenplätze vorhanden sind:
 *
 * ERROR: GuildArrayFullException
 *
 * -------------------------------------------------------------
 * OPTION 11 - CHARAKTERKLASSEN ANZEIGEN
 * -------------------------------------------------------------
 *
 * Erstellt ein String-Array mit den fünf Charakterklassen:
 *
 * Krieger
 * Magier
 * Schurke
 * Heiler
 * Java Developer
 *
 * Zählt mithilfe von Schleifen, wie viele Abenteurer
 * jeder Charakterklasse angehören.
 *
 * Berechnet außerdem für jede Charakterklasse:
 *
 * - Anzahl der Abenteurer
 * - Durchschnittliche Angriffsstärke
 * - Insgesamt gesammelte Erfahrungspunkte
 *
 * Wenn eine Charakterklasse keine Mitglieder besitzt,
 * darf nicht durch 0 dividiert werden.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *              CLASS REPORT
 * ========================================
 *
 * Krieger:
 * Mitglieder: 1
 * Durchschnittliche Stärke: 40.0
 * Erfahrungspunkte: 0
 *
 * Magier:
 * Mitglieder: 1
 * Durchschnittliche Stärke: 70.0
 * Erfahrungspunkte: 0
 *
 * ...
 *
 * ========================================
 *
 * Wenn kein Heiler vorhanden ist:
 *
 * "WARNUNG: Respawn wird kostenpflichtig."
 *
 * Wenn mehr Java Developer als Krieger vorhanden sind:
 *
 * "Die Gilde wurde in ein Softwareunternehmen umgewandelt."
 *
 * -------------------------------------------------------------
 * OPTION 0 - PROGRAMM BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet die Menüschleife.
 *
 * SAVING ADVENTURE...
 * SAVING GUILD DATABASE...
 * BACKUP SUCCESSFUL...
 *
 * ERROR: Das Backup wurde von einem Goblin gestohlen.
 *
 * "Vielen Dank fürs Spielen."
 *
 * =============================================================
 * BONUS 1 - DER MYSTERIÖSE HÄNDLER
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Produkten:
 *
 * Eisenschwert
 * Magischer Schild
 * Unsichtbarkeitsumhang
 * Legendäre Gummiente
 * Verfluchte Kartoffel
 * Dose Thunfisch
 *
 * Erstellt ein int-Array mit den Preisen:
 *
 * 100, 150, 300, 500, 5, 3
 *
 * Erstellt ein weiteres int-Array für die Lagerbestände:
 *
 * 5, 5, 2, 1, 50, 100
 *
 * Erstellt zusätzlich ein int-Array für die gekauften Mengen.
 *
 * Ergänzt einen Menüpunkt für den Händler.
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
 * - Reicht das Gildenguthaben aus?
 *
 * Bei erfolgreichem Kauf:
 *
 * - Gildenguthaben reduzieren
 * - Produktbestand reduzieren
 * - Gekaufte Menge erhöhen
 *
 * Die Gegenstände dienen zunächst ausschließlich
 * der Inventarverwaltung.
 *
 * Sie verändern nicht automatisch die Charakterwerte.
 *
 * Wenn eine verfluchte Kartoffel gekauft wird:
 *
 * "Du spürst eine merkwürdige Präsenz."
 *
 * Wenn eine legendäre Gummiente gekauft wird:
 *
 * ACHIEVEMENT UNLOCKED: RUBBER DUCK DEBUGGER!
 *
 * =============================================================
 * BONUS 2 - DIE SCHATZKISTEN
 * =============================================================
 *
 * Erstellt ein String-Array mit fünf Schatzkisten:
 *
 * Holzkiste
 * Silberkiste
 * Goldkiste
 * Verfluchte Kiste
 * Legendäre Kiste
 *
 * Erstellt ein int-Array mit den Belohnungen:
 *
 * 20, 50, 100, 0, 500
 *
 * Erstellt zusätzlich ein boolean-Array.
 *
 * true  = Schatzkiste wurde geöffnet
 * false = Schatzkiste ist noch geschlossen
 *
 * Ergänzt einen Menüpunkt zum Öffnen von Schatzkisten.
 *
 * Zeigt sämtliche Schatzkisten mit ihrem Status an.
 *
 * Fragt den Benutzer, welche Kiste geöffnet werden soll.
 *
 * Überprüft, ob die Auswahl gültig ist und die
 * Schatzkiste noch nicht geöffnet wurde.
 *
 * Addiert bei erfolgreicher Öffnung die Belohnung
 * zum Gildenguthaben.
 *
 * Markiert anschließend die Schatzkiste als geöffnet.
 *
 * Jede Schatzkiste darf nur einmal belohnt werden.
 *
 * Wenn die verfluchte Kiste geöffnet wird:
 *
 * ERROR: LootNotFoundException
 *
 * "Die Kiste enthielt lediglich einen Zettel mit
 *  der Aufschrift: Git gud."
 *
 * Wenn sämtliche Schatzkisten geöffnet wurden:
 *
 * ACHIEVEMENT UNLOCKED: PROFESSIONAL LOOT GOBLIN!
 *
 * =============================================================
 * BONUS 3 - DER SKILLTREE
 * =============================================================
 *
 * Jeder Abenteurer soll abhängig von seinen
 * Erfahrungspunkten ein Charakterlevel erhalten.
 *
 * Level 1: 0 - 99 XP
 * Level 2: 100 - 199 XP
 * Level 3: 200 - 299 XP
 * Level 4: 300 - 399 XP
 * ...
 *
 * Für jeweils 100 Erfahrungspunkte steigt
 * das Charakterlevel um eins.
 *
 * Berechnet das Level mithilfe der Erfahrungspunkte.
 *
 * Gebt das Charakterlevel zusätzlich in der
 * Abenteurerübersicht aus.
 *
 * Ergänzt folgende Titel:
 *
 * Level 1 - 4:
 * "Anfänger"
 *
 * Level 5 - 9:
 * "Erfahrener Abenteurer"
 *
 * Level 10 - 19:
 * "Elite-Abenteurer"
 *
 * Level 20 - 49:
 * "Legendärer Champion"
 *
 * Ab Level 50:
 * "Developer mit Root-Rechten"
 *
 * =============================================================
 * BONUS 4 - EIN ABENTEURER VERLÄSST DIE GILDE
 * =============================================================
 *
 * Ergänzt einen Menüpunkt, über den ein Abenteurer
 * aus der Gilde entfernt werden kann.
 *
 * Fragt nach der ID des Abenteurers.
 *
 * Überprüft, ob die ID gültig ist.
 *
 * Verschiebt anschließend alle nachfolgenden
 * Array-Elemente um einen Platz nach links.
 *
 * Setzt den letzten zuvor belegten Platz zurück:
 *
 * Name: null
 * Charakterklasse: null
 * Angriffsstärke: 0
 * Erfahrungspunkte: 0
 *
 * Reduziert die Anzahl der registrierten Abenteurer.
 *
 * Achtet darauf, dass sämtliche parallelen Arrays
 * gemeinsam verschoben werden.
 *
 * Die historischen Gesamterfahrungspunkte und
 * abgeschlossenen Quests bleiben erhalten.
 *
 * Die Statistik der aktuell registrierten Abenteurer
 * muss jedoch neu berechnet werden.
 *
 * ADVENTURER SUCCESSFULLY UNINSTALLED!
 *
 * "Der Abenteurer hat einen Job in der IT angenommen."
 *
 * =============================================================
 * BONUS 5 - DIE PRÜFUNG DES ORAKELS
 * =============================================================
 *
 * Ein mysteriöses Orakel bewacht einen geheimen Dungeon.
 *
 * Um den Dungeon betreten zu dürfen, müssen
 * Java-Fragen beantwortet werden.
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
 * 8. Welche Klasse verwenden wir für Benutzereingaben?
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
 * "Legendary Java Wizard"
 *
 * 6 - 7 Punkte:
 * "Elite Debugger"
 *
 * 4 - 5 Punkte:
 * "Erfahrener Code-Abenteurer"
 *
 * 2 - 3 Punkte:
 * "Bewaffneter Copy-Paste Engineer"
 *
 * 1 Punkt:
 * "Hat Java erfolgreich installiert"
 *
 * 0 Punkte:
 * "NPC ohne Dialogoptionen"
 *
 * Ab sechs richtigen Antworten wird der
 * geheime Dungeon freigeschaltet.
 *
 * Speichert diesen Erfolg in einer boolean-Variable.
 *
 * =============================================================
 * BONUS 6 - DIE WELTKARTE
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Orten:
 *
 * Königreich Javaria
 * Wald der Endlosschleifen
 * Höhle der NullPointerException
 * Gebirge der ArrayIndexOutOfBoundsException
 * Taverne zum fehlenden Semikolon
 * Schloss von Lord Exception
 *
 * Erstellt ein boolean-Array mit derselben Länge.
 *
 * true  = Ort wurde bereits besucht
 * false = Ort wurde noch nicht besucht
 *
 * Zu Beginn wurde nur das Königreich Javaria besucht.
 *
 * Ergänzt einen Menüpunkt für die Weltkarte.
 *
 * Zeigt sämtliche Orte mit ihrem Status an.
 *
 * Fragt den Benutzer, welchen Ort er besuchen möchte.
 *
 * Eine Reise zu einem neuen Ort kostet 20 Goldmünzen.
 *
 * Bereits besuchte Orte dürfen kostenlos erneut
 * besucht werden.
 *
 * Bei ausreichendem Guthaben:
 *
 * - Reisekosten abziehen, falls der Ort neu ist
 * - Ort als besucht markieren
 *
 * Gebt anschließend aus:
 *
 * - Anzahl besuchter Orte
 * - Anzahl unentdeckter Orte
 * - Prozentualer Erkundungsfortschritt
 *
 * Wenn sämtliche Orte besucht wurden:
 *
 * ACHIEVEMENT UNLOCKED: WORLD EXPLORER!
 *
 * =============================================================
 * BONUS 7 - DIE SIEBEN MAGISCHEN ARTEFAKTE
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Artefakten:
 *
 * Das Schwert der Variablen
 * Der Schild der Bedingungen
 * Der Ring der Operatoren
 * Der Helm der Datentypen
 * Der Scanner der Wahrheit
 * Der Kristall der Arrays
 * Das Amulett der Endlosschleife
 *
 * Erstellt ein int-Array mit den benötigten Stärkewerten:
 *
 * 20, 30, 40, 50, 60, 80, 100
 *
 * Erstellt ein boolean-Array.
 *
 * true  = Artefakt wurde gefunden
 * false = Artefakt fehlt noch
 *
 * Ergänzt einen Menüpunkt für die Artefaktsuche.
 *
 * Zeigt sämtliche Artefakte mit ihrem Status an.
 *
 * Fragt den Benutzer:
 *
 * - Welches Artefakt soll gesucht werden?
 * - Welcher Abenteurer soll die Mission durchführen?
 *
 * Eine Mission ist nur erfolgreich, wenn:
 *
 * - Das Artefakt existiert.
 * - Das Artefakt noch nicht gefunden wurde.
 * - Der Abenteurer existiert.
 * - Seine Angriffsstärke ausreicht.
 * - Mindestens fünf Heiltränke vorhanden sind.
 *
 * Bei einer erfolgreichen Mission:
 *
 * - Artefakt als gefunden markieren
 * - Fünf Heiltränke abziehen
 * - 200 Erfahrungspunkte zum Abenteurer addieren
 * - 200 zu den Gesamterfahrungspunkten addieren
 * - 100 Goldmünzen zum Gildenguthaben hinzufügen
 *
 * Ein bereits gefundenes Artefakt darf nicht
 * erneut belohnt werden.
 *
 * Artefaktmissionen werden unabhängig von den
 * normalen Quests gezählt.
 *
 * Gebt anschließend aus:
 *
 * - Anzahl gefundener Artefakte
 * - Anzahl fehlender Artefakte
 * - Namen aller fehlenden Artefakte
 *
 * Wenn sämtliche Artefakte gefunden wurden:
 *
 * ACHIEVEMENT UNLOCKED: JAVA INFINITY GAUNTLET!
 *
 * =============================================================
 * BONUS 8 - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt beim Anzeigen der Gildenstatistik
 * folgende Erfolge:
 *
 * Mindestens zehn abgeschlossene Quests:
 *
 * ACHIEVEMENT: Professional Adventurer
 *
 * Mindestens zehn registrierte Abenteurer:
 *
 * ACHIEVEMENT: Guild Expansion Pack
 *
 * Mindestens 100 Heiltränke:
 *
 * ACHIEVEMENT: Potion Hoarder
 *
 * Mindestens 5000 Goldmünzen:
 *
 * ACHIEVEMENT: Capitalism Simulator
 *
 * Mindestens 20 vergangene Tage:
 *
 * ACHIEVEMENT: Dungeon Veteran
 *
 * Mindestens drei Abenteurer mit Stärke 100:
 *
 * ACHIEVEMENT: Legendary Party
 *
 * Mindestens 10000 Gesamterfahrungspunkte:
 *
 * ACHIEVEMENT: Professional XP Farmer
 *
 * Kein Guthaben und keine Heiltränke:
 *
 * ACHIEVEMENT: Financial Management Failed
 *
 * =============================================================
 * BONUS 9 - DER FINALE KAMPF GEGEN LORD EXCEPTION
 * =============================================================
 *
 * Voraussetzung: BONUS 5 und BONUS 7 wurden umgesetzt.
 *
 * Ergänzt einen Menüpunkt:
 *
 * "Lord Exception besiegen"
 *
 * Die finale Mission ist nur möglich, wenn:
 *
 * - Sämtliche sieben Artefakte gefunden wurden.
 * - Der geheime Dungeon freigeschaltet wurde.
 * - Mindestens zehn Abenteurer registriert sind.
 * - Mindestens 20 Tage vergangen sind.
 * - Mindestens zehn normale Quests abgeschlossen wurden.
 * - Die gesamte Angriffsstärke mindestens 700 beträgt.
 * - Mindestens 20 Heiltränke vorhanden sind.
 * - Lord Exception noch nicht besiegt wurde.
 *
 * Wenn eine Voraussetzung nicht erfüllt ist,
 * gebt eine entsprechende Fehlermeldung aus.
 *
 * Bei erfolgreicher Mission:
 *
 * - 20 Heiltränke abziehen
 * - 2000 Goldmünzen zum Gildenguthaben addieren
 * - Eine boolean-Variable auf true setzen,
 *   die speichert, dass Lord Exception besiegt wurde
 *
 * Die finale Mission darf nur einmal erfolgreich
 * abgeschlossen werden.
 *
 * Erstellt ein String-Array mit folgenden Systemmeldungen:
 *
 * INITIALIZING FINAL BATTLE...
 * LOADING LEGENDARY ARTIFACTS...
 * CHECKING PLAYER STATS...
 * COMPILING ANCIENT MAGIC...
 * ACTIVATING RUBBER DUCK PROTOCOL...
 * FIXING NULLPOINTEREXCEPTION...
 * RESTORING THE LOST SEMICOLON...
 * BUILD SUCCESSFUL!
 *
 * Gebt sämtliche Meldungen mithilfe einer Schleife aus.
 *
 * OPTIONAL:
 *
 * Verwendet Thread.sleep(1000) und try-catch,
 * um die Meldungen nacheinander auszugeben.
 *
 * Bei einer Unterbrechung wird nur die Animation
 * abgebrochen. Der gespeicherte Missionserfolg bleibt erhalten.
 *
 * Nach vollständiger Animation:
 *
 * ========================================
 *               FINAL VICTORY
 * ========================================
 *
 * LORD EXCEPTION SUCCESSFULLY DEFEATED!
 *
 * ACHIEVEMENT UNLOCKED: MASTER OF JAVA!
 *
 * Das heilige Semikolon wurde zurückgebracht.
 *
 * Der Compiler funktioniert wieder.
 *
 * Das Königreich Javaria wurde gerettet.
 *
 * Der König bedankt sich bei euch.
 *
 * Die Gummiente erhält einen eigenen Feiertag.
 *
 * ========================================
 *
 * =============================================================
 * BONUS 10 - SECRET ENDING: GÜNTHERS WELTHERRSCHAFT
 * =============================================================
 *
 * Voraussetzungen:
 *
 * BONUS 1 und BONUS 9 wurden umgesetzt.
 *
 * Wenn folgende Bedingungen gleichzeitig erfüllt sind:
 *
 * - Lord Exception wurde besiegt.
 * - Günther ist registrierter Abenteurer.
 * - Günther besitzt eine Angriffsstärke von 100.
 * - Mindestens 5000 Goldmünzen sind vorhanden.
 * - Mindestens 100 Dosen Thunfisch wurden gekauft.
 *
 * Erscheint beim Anzeigen der Gildenstatistik
 * folgende Meldung:
 *
 * ========================================
 *           SECRET ENDING UNLOCKED
 * ========================================
 *
 * Lord Exception wurde besiegt.
 *
 * Der König überreicht euch die Krone.
 *
 * Günther setzt sich auf die Krone.
 *
 * Der König akzeptiert die neue politische Situation.
 *
 * Günther wurde zum Herrscher von Javaria ernannt.
 *
 * Neue Gesetze des Königreichs:
 *
 * Paragraph 1:
 * Jeder Bürger muss Thunfisch besitzen.
 *
 * Paragraph 2:
 * Katzen besitzen grundsätzlich Root-Rechte.
 *
 * Paragraph 3:
 * Meetings sind verboten.
 *
 * Paragraph 4:
 * Schlafen gilt als produktive Tätigkeit.
 *
 * Paragraph 5:
 * Wer JavaScript installiert, muss den Dungeon
 * der Endlosschleifen betreten.
 *
 * Das Königreich Javaria wurde umbenannt:
 *
 * THE UNITED KINGDOM OF GÜNTHER
 *
 * Günther:
 *
 * "Alles verlief exakt nach meinem Plan."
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
 * - Zufallsgeneratoren
 * - Magischen Bibliotheken
 * - DLCs
 * - Mikrotransaktionen
 * - Legendären Gaming-Stuhl
 * - 15 Jahre Berufserfahrung als Abenteurer
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * die erwarteten Datentypen eingibt.
 *
 * Achtet auf die nextLine()-Falle nach Zahleneingaben
 * und boolean-Eingaben.
 *
 * Schließt euren Scanner am Ende des Programms.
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
 * 3. Befüllt die Arrays mit den Startwerten.
 *
 * 4. Erstellt das Hauptmenü.
 *
 * 5. Überprüft, ob das Menü wiederholt angezeigt wird.
 *
 * 6. Überprüft, ob das Menü beendet werden kann.
 *
 * 7. Implementiert den ersten Menüpunkt.
 *
 * 8. Testet den ersten Menüpunkt.
 *
 * 9. Ergänzt den nächsten Menüpunkt.
 *
 * 10. Wiederholt diesen Vorgang.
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
 * Der unerfahrene Abenteurer:
 *
 * while (true) {
 *     System.out.println("Ich greife den Drachen an!");
 * }
 *
 * Der erfahrene Abenteurer:
 *
 * "Vielleicht sollte ich überprüfen, ob der Drache
 *  überhaupt noch lebt."
 *
 * Der Senior Java Developer:
 *
 * "Vielleicht sollte ich überprüfen, ob der Drache
 *  überhaupt existiert."
 *
 * Der Drache:
 *
 * NullPointerException
 *
 * =============================================================
 */
}
