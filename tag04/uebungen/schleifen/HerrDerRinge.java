package tag04.uebungen.schleifen;

public class HerrDerRinge {
    /*
 * =============================================================
 * DER HERR DER RINGE - DIE GEFÄHRTEN DER ENDLOSSCHLEIFE
 * =============================================================
 *
 * Ein Scanner, sie alle zu lesen,
 * ein Array, sie alle zu finden,
 * eine Schleife, sie alle zu durchlaufen
 * und ewig an Java zu binden.
 *
 * Sauron hat Mittelerde digitalisiert.
 *
 * Leider wurde die Software von Mordor ohne vorherige
 * Tests auf dem Produktionsserver installiert.
 *
 * Die Folgen:
 *
 * - Gandalf befindet sich in einer Endlosschleife.
 * - Gimli und Legolas streiten über ihre Integer-Werte.
 * - Frodo hat den Ring im Array verloren.
 * - Pippin hat die Produktionsdatenbank gelöscht.
 * - Gollum akzeptiert die Datenschutzerklärung nicht.
 * - Boromir möchte alles mit einer einzigen Variable lösen.
 *
 * Elrond hat euch damit beauftragt, MiddleEarthOS
 * zu entwickeln und Mittelerde zu retten.
 *
 * Eure Ausrüstung:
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
 * - Was muss wiederholt werden?
 * - Wann soll die Wiederholung beendet werden?
 *
 * Schreibt euren Lösungsweg zunächst als Kommentare.
 * Übersetzt anschließend die Kommentare in Java-Code.
 *
 * Auch Frodo ist nicht direkt nach Mordor teleportiert.
 * Ein Schritt nach dem anderen.
 *
 * =============================================================
 * LEVEL 1 - DAS ZWEITE FRÜHSTÜCK
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Pippin möchte sieben Mahlzeiten zu sich nehmen.
 *
 * Gebt mithilfe einer for-Schleife folgende Meldungen aus:
 *
 * Pippin erhält Mahlzeit 1.
 * Pippin erhält Mahlzeit 2.
 * Pippin erhält Mahlzeit 3.
 * ...
 * Pippin erhält Mahlzeit 7.
 *
 * Nach der Schleife:
 *
 * "Alle Mahlzeiten wurden erfolgreich verzehrt."
 * "Pippin fragt nach dem zweiten Abendessen."
 *
 * BONUS:
 *
 * Jede Mahlzeit kostet drei Goldstücke.
 *
 * Berechnet die Gesamtkosten mithilfe der Schleife.
 *
 * =============================================================
 * LEVEL 2 - GIMLIS BIERFASS
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Gimli besitzt ein virtuelles Fass mit zehn Litern
 * zwergischem Malzbier.
 *
 * Pro Schleifendurchlauf wird ein Liter ausgeschenkt.
 *
 * Solange sich noch etwas im Fass befindet,
 * soll weiter ausgeschenkt werden.
 *
 * Gebt nach jedem Durchlauf den verbleibenden Inhalt aus.
 *
 * Beispiel:
 *
 * Gimli schenkt einen Liter aus.
 * Verbleibender Inhalt: 9 Liter
 *
 * Gimli schenkt einen Liter aus.
 * Verbleibender Inhalt: 8 Liter
 *
 * ...
 *
 * Verbleibender Inhalt: 0 Liter
 *
 * CRITICAL ERROR: BarrelEmptyException
 *
 * Gimli beschuldigt Legolas.
 *
 * BONUS:
 *
 * Lasst den Benutzer entscheiden, wie viele Liter
 * sich zu Beginn im Fass befinden.
 *
 * Negative Mengen sind nicht erlaubt.
 *
 * =============================================================
 * LEVEL 3 - GANDALF.EXE
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Gandalf möchte eine wichtige Nachricht verkünden.
 *
 * Leider besitzt sein neues Sprachsystem einen Bug
 * und wiederholt sämtliche Nachrichten mehrfach.
 *
 * Fragt den Benutzer:
 *
 * - Welche Nachricht soll Gandalf verkünden?
 * - Wie oft soll sie wiederholt werden?
 *
 * Beispiel:
 *
 * Nachricht: YOU SHALL NOT PASS!
 * Wiederholungen: 3
 *
 * Gandalf 1: YOU SHALL NOT PASS!
 * Gandalf 2: YOU SHALL NOT PASS!
 * Gandalf 3: YOU SHALL NOT PASS!
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Der Balrog hat die Benachrichtigungen deaktiviert."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * "Gandalf befindet sich im Energiesparmodus."
 *
 * =============================================================
 * LEVEL 4 - FLUCHT AUS MORIA
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und While-Schleife
 * Zeit: ca. 5 Minuten
 *
 * Die Gefährten müssen aus den Minen von Moria fliehen.
 *
 * Fragt den Benutzer, wie viele Sekunden ihnen
 * noch zur Verfügung stehen.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Flucht in: 5 Sekunden
 * Flucht in: 4 Sekunden
 * Flucht in: 3 Sekunden
 * Flucht in: 2 Sekunden
 * Flucht in: 1 Sekunde
 *
 * ESCAPE SUCCESSFUL!
 *
 * ERROR: Gandalf wurde nicht gefunden.
 *
 * Gandalf.exe wird neu gestartet...
 * Update installiert: Gandalf der Weiße.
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
 * In diesem Fall darf keine erfolgreiche Flucht
 * ausgegeben werden.
 *
 * =============================================================
 * LEVEL 5 - DIE AUFNAHME IN DIE GEFÄHRTENSCHAFT
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Elrond möchte die Stärke eines neuen Gefährten erfassen.
 *
 * In unserem Spiel muss die Stärke zwischen 1 und 100 liegen.
 *
 * Fragt den Benutzer nach seiner Stärke.
 *
 * Solange die Eingabe ungültig ist, muss erneut
 * nach der Stärke gefragt werden.
 *
 * Beispiel:
 *
 * Stärke: -10
 *
 * ERROR: Negative Muskelkraft erkannt.
 *
 * Stärke: 9001
 *
 * ERROR: Falsches Fantasy-Universum.
 *
 * Stärke: 75
 *
 * CHARACTER ACCEPTED!
 *
 * Gebt anschließend den entsprechenden Rang aus:
 *
 * 1 - 20:
 * "Hobbit im Praktikum"
 *
 * 21 - 40:
 * "Erfahrener Kartoffelschäler"
 *
 * 41 - 60:
 * "Krieger von Gondor"
 *
 * 61 - 80:
 * "Elite-Gefährte"
 *
 * 81 - 99:
 * "Legendärer Krieger"
 *
 * 100:
 * "Gandalf mit Administratorrechten"
 *
 * =============================================================
 * LEVEL 6 - DIE TORE VON MORIA
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Strings und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * Die Gefährten stehen vor den verschlossenen Toren
 * von Moria.
 *
 * Das korrekte Passwort lautet:
 *
 * Mellon
 *
 * Fragt den Benutzer so lange nach dem Passwort,
 * bis es korrekt eingegeben wurde.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Bei falschem Passwort:
 *
 * ACCESS DENIED!
 *
 * Gandalf: "Ich habe dieses Passwort seit 300 Jahren
 *           nicht mehr verwendet."
 *
 * Bei korrektem Passwort:
 *
 * ACCESS GRANTED!
 * "Die Tore von Moria wurden geöffnet."
 *
 * BONUS:
 *
 * Die Gefährten besitzen maximal drei Versuche.
 *
 * Gebt nach jedem falschen Versuch aus, wie viele
 * Versuche noch vorhanden sind.
 *
 * Wenn alle Versuche verbraucht wurden:
 *
 * ACCOUNT LOCKED!
 *
 * "Gandalf kontaktiert den technischen Support."
 * "Geschätzte Wartezeit: 300 Jahre."
 *
 * =============================================================
 * LEVEL 7 - FRODOS REISEKASSE
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Frodo benötigt 500 Goldstücke, um seine Reise
 * nach Mordor zu finanzieren.
 *
 * Startguthaben: 0 Goldstücke
 *
 * Fragt den Benutzer wiederholt, wie viele Goldstücke
 * durch erledigte Aufträge verdient wurden.
 *
 * Addiert jede gültige Einnahme zum Guthaben.
 *
 * Einnahmen müssen größer als 0 sein.
 *
 * Gebt nach jeder gültigen Eingabe aus:
 *
 * - Aktuelles Guthaben
 * - Noch benötigtes Gold (mindestens 0)
 *
 * Sobald mindestens 500 Goldstücke vorhanden sind,
 * kann die Reise beginnen.
 *
 * Zieht die Reisekosten vom Guthaben ab.
 *
 * Beispiel:
 *
 * Verdientes Gold: 200
 * Guthaben: 200
 * Fehlendes Gold: 300
 *
 * Verdientes Gold: 350
 *
 * QUEST UNLOCKED: JOURNEY TO MORDOR!
 * Verbleibendes Gold: 50
 *
 * Sam:
 * "Ich hoffe, das reicht für Kartoffeln."
 *
 * BONUS:
 *
 * Zählt, wie viele erfolgreiche Aufträge benötigt wurden.
 *
 * =============================================================
 * LEVEL 8 - DIE NEUN GEFÄHRTEN
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Gefährten:
 *
 * Frodo
 * Sam
 * Merry
 * Pippin
 * Gandalf
 * Aragorn
 * Legolas
 * Gimli
 * Boromir
 *
 * Gebt sämtliche Gefährten mithilfe einer for-Schleife aus.
 *
 * Beispiel:
 *
 * Gefährte 1: Frodo
 * Gefährte 2: Sam
 * Gefährte 3: Merry
 * ...
 * Gefährte 9: Boromir
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jeden Gefährten eine individuelle Meldung aus.
 *
 * Frodo:
 * "Ringträger. Möchte eigentlich nach Hause."
 *
 * Sam:
 * "Kartoffeladministrator."
 *
 * Merry:
 * "Hat einen Plan. Vermutlich keinen guten."
 *
 * Pippin:
 * "Produktionsdatenbank erfolgreich gelöscht."
 *
 * Gandalf:
 * "Senior Wizard Developer."
 *
 * Aragorn:
 * "Projektleiter von Gondor."
 *
 * Legolas:
 * "Besitzt ein Premium-Grafikpaket."
 *
 * Gimli:
 * "Full-Stack-Axtentwickler."
 *
 * Boromir:
 * "One does not simply deploy to production."
 *
 * =============================================================
 * LEVEL 9 - ELRONDS BEWERBERPORTAL
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * Elrond möchte eine neue Gefährtengruppe zusammenstellen.
 *
 * Fragt den Benutzer, wie viele Gefährten
 * registriert werden sollen.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt anhand dieser Anzahl ein String-Array.
 *
 * Fragt anschließend für jeden Platz nach dem Namen
 * eines Gefährten.
 *
 * Speichert sämtliche Namen im Array.
 *
 * Gebt am Ende alle registrierten Gefährten aus.
 *
 * Beispiel:
 *
 * Anzahl der Gefährten: 3
 *
 * Gefährte 1: Gandalf der Graue
 * Gefährte 2: Gimli der Debugger
 * Gefährte 3: Günther von Gondor
 *
 * ========================================
 *          FELLOWSHIP DATABASE
 * ========================================
 *
 * Platz 1: Gandalf der Graue
 * Platz 2: Gimli der Debugger
 * Platz 3: Günther von Gondor
 *
 * [OK] Gefährtenschaft erfolgreich erstellt.
 *
 * [WARNUNG] Günther verlangt Thunfisch.
 *
 * BONUS:
 *
 * Leere Namen sind nicht erlaubt.
 *
 * Fragt so lange erneut nach dem Namen,
 * bis eine gültige Eingabe erfolgt.
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: RINGTRÄGER NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Frodo ist verschwunden.
 *
 * Gandalf vermutet einen Fehler in der Gefährtendatenbank.
 *
 * Erstellt folgendes Array:
 *
 * Aragorn
 * Legolas
 * Gimli
 * Frodo
 * Sam
 * Gandalf
 *
 * Fragt den Benutzer, welcher Gefährte gesucht werden soll.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchter Gefährte: frodo
 *
 * Gefährte gefunden!
 * Name: Frodo
 * Array-Index: 3
 * Gefährtennummer: 4
 *
 * Wenn der Gefährte nicht gefunden wurde:
 *
 * ERROR 404: Companion not found.
 *
 * "Bitte überprüfen Sie Mordor."
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob der Gefährte gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Gefährten überprüft wurden.
 *
 * =============================================================
 * LEVEL 11 - LEGOLAS VS. GIMLI
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Parallele Arrays und Berechnungen
 * Zeit: ca. 10-15 Minuten
 *
 * Nach der Schlacht um Helms Klamm streiten sich
 * Legolas und Gimli darüber, wer erfolgreicher war.
 *
 * Aragorn möchte eine objektive Statistik.
 *
 * Erstellt zwei Arrays.
 *
 * Krieger:
 *
 * Legolas
 * Gimli
 * Aragorn
 * Gandalf
 * Pippin
 *
 * Besiegte virtuelle Gegner:
 *
 * 42, 43, 35, 50, 2
 *
 * Beide Arrays gehören zusammen.
 *
 * Der Krieger an Index 0 besitzt die Punktzahl
 * aus Index 0 des anderen Arrays.
 *
 * Gebt zunächst alle Krieger mit ihrer Punktzahl aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamtanzahl besiegter Gegner
 * - Durchschnittliche Anzahl
 * - Höchste Punktzahl
 * - Niedrigste Punktzahl
 * - Name des erfolgreichsten Kriegers
 * - Name des Kriegers mit den wenigsten Punkten
 *
 * Bei einem Gleichstand genügt jeweils der erste Krieger.
 *
 * Erwartetes Ergebnis:
 *
 * ========================================
 *           HELM'S DEEP REPORT
 * ========================================
 *
 * Krieger: 5
 * Besiegte Gegner: 172
 * Durchschnitt: 34.4
 *
 * Erfolgreichster Krieger: Gandalf
 * Punktzahl: 50
 *
 * Letzter Platz: Pippin
 * Punktzahl: 2
 *
 * ========================================
 *
 * Gimli:
 * "Gandalf hat gecheatet!"
 *
 * Legolas:
 * "Du hast trotzdem nur einen mehr als ich."
 *
 * BONUS:
 *
 * Lasst den Benutzer die Punktzahlen selbst eingeben.
 *
 * Negative Werte müssen erneut abgefragt werden.
 *
 * =============================================================
 * LEVEL 12 - DIE ZEHN GEFÄHRTEN
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Die Gefährtenschaft besteht aus neun Mitgliedern:
 *
 * Frodo, Sam, Merry, Pippin, Gandalf,
 * Aragorn, Legolas, Gimli, Boromir
 *
 * Alle Plätze des Arrays sind bereits belegt.
 *
 * Plötzlich erscheint ein weiterer Gefährte:
 *
 * Günther der Graue
 *
 * Eine Katze mit Zauberstab und fragwürdigen
 * politischen Ambitionen.
 *
 * Da Arrays eine feste Größe besitzen, kann Günther
 * nicht einfach angehängt werden.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert sämtliche bisherigen Gefährten mithilfe
 * einer for-Schleife in das neue Array.
 *
 * Fügt Günther hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt alle Gefährten und die neue Kapazität aus.
 *
 * Erwartetes Ergebnis:
 *
 * Alte Kapazität: 9
 * Neue Kapazität: 10
 *
 * Gefährte 1: Frodo
 * Gefährte 2: Sam
 * ...
 * Gefährte 9: Boromir
 * Gefährte 10: Günther der Graue
 *
 * [OK] Fellowship successfully expanded.
 *
 * Sauron:
 * "Warum befindet sich eine Katze in meinem Ticketsystem?"
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche Gefährten
 * aufgenommen werden sollen.
 *
 * Erstellt ein entsprechend größeres Array und fragt
 * nach den Namen der neuen Gefährten.
 *
 * =============================================================
 * LEVEL 13 - THE BATTLE OF MIDDLE EARTH
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Schleifen, Scanner, Bedingungen und Operatoren
 * Zeit: ca. 20-30 Minuten
 *
 * Entwickelt ein kleines rundenbasiertes Fantasy-Spiel.
 *
 * Ihr befindet euch vor den Toren Mordors und müsst
 * euch einem mächtigen virtuellen Troll stellen.
 *
 * -------------------------------------------------------------
 * CHARAKTERERSTELLUNG
 * -------------------------------------------------------------
 *
 * Fragt den Benutzer nach seinem Namen und seiner Klasse.
 *
 * 1. Krieger
 * 2. Zauberer
 * 3. Hobbit
 *
 * KRIEGER:
 *
 * Lebenspunkte: 120
 * Maximale Lebenspunkte: 120
 * Angriffsstärke: 30
 * Heiltränke: 2
 *
 * ZAUBERER:
 *
 * Lebenspunkte: 80
 * Maximale Lebenspunkte: 80
 * Angriffsstärke: 45
 * Heiltränke: 3
 *
 * HOBBIT:
 *
 * Lebenspunkte: 100
 * Maximale Lebenspunkte: 100
 * Angriffsstärke: 20
 * Heiltränke: 5
 *
 * Ungültige Klassenauswahlen müssen erneut abgefragt werden.
 *
 * -------------------------------------------------------------
 * GEGNER
 * -------------------------------------------------------------
 *
 * Name: Troll von Mordor
 * Lebenspunkte: 150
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
 *             MORDOR BOSS FIGHT
 * ========================================
 *
 * 1. Angreifen
 * 2. Verteidigen
 * 3. Heiltrank verwenden
 * 4. Gandalf um Hilfe bitten
 * 5. Kampfstatus anzeigen
 * 0. Fliehen
 *
 * ========================================
 *
 * OPTION 1 - ANGREIFEN:
 *
 * Der Troll verliert Lebenspunkte entsprechend
 * der Angriffsstärke des Spielers.
 *
 * Wenn der Troll anschließend noch lebt,
 * greift er den Spieler an.
 *
 * Der Spieler verliert 20 Lebenspunkte.
 *
 * OPTION 2 - VERTEIDIGEN:
 *
 * Der Spieler blockiert einen Teil des Angriffs.
 *
 * Er verliert nur fünf Lebenspunkte.
 *
 * OPTION 3 - HEILTRANK:
 *
 * Wenn mindestens ein Heiltrank vorhanden ist
 * und der Spieler nicht vollständig gesund ist:
 *
 * - Lebenspunkte um 40 erhöhen
 * - Heiltrankbestand um eins reduzieren
 *
 * Die Lebenspunkte dürfen den jeweiligen
 * Maximalwert der Klasse nicht überschreiten.
 *
 * Der Troll greift anschließend an.
 *
 * Wenn kein Heiltrank vorhanden ist oder der Spieler
 * bereits volle Lebenspunkte besitzt, erfolgt
 * keine Aktion und kein gegnerischer Angriff.
 *
 * OPTION 4 - GANDALF:
 *
 * Gandalf kann pro Kampf genau einmal helfen.
 *
 * Beim ersten Aufruf:
 *
 * "YOU SHALL NOT PASS!"
 *
 * Der Troll verliert 60 Lebenspunkte.
 *
 * Speichert mithilfe einer boolean-Variable,
 * dass Gandalf bereits geholfen hat.
 *
 * In dieser Runde greift der Troll nicht zurück.
 *
 * Bei weiteren Aufrufen:
 *
 * "ERROR: Gandalf is currently unavailable."
 * "Er installiert gerade WizardOS 11."
 *
 * OPTION 5 - KAMPFSTATUS:
 *
 * Gebt sämtliche aktuellen Kampfwerte aus.
 *
 * Beispiel:
 *
 * ========================================
 *             BATTLE STATUS
 * ========================================
 *
 * Spieler: Gimli der Debugger
 * Klasse: Krieger
 * Lebenspunkte: 100 / 120
 * Angriffsstärke: 30
 * Heiltränke: 2
 * Troll-Lebenspunkte: 120
 * Gandalf verfügbar: true
 *
 * ========================================
 *
 * OPTION 0 - FLIEHEN:
 *
 * Beendet die Kampfsequenz.
 *
 * "Strategischer Rückzug erfolgreich."
 * "Boromir bezeichnet es als schlechtes Projektmanagement."
 *
 * UNGÜLTIGE EINGABE:
 *
 * "ERROR 404: Aktion nicht gefunden."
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
 * "Dein Charakter wurde nach Valinor verschoben."
 *
 * Wenn der Troll keine Lebenspunkte mehr besitzt:
 *
 * VICTORY!
 *
 * "ACHIEVEMENT UNLOCKED: HERO OF MIDDLE EARTH!"
 *
 * Wenn der Spieler geflohen ist:
 *
 * "QUEST ABORTED!"
 *
 * Lebenspunkte und Heiltränke dürfen niemals
 * negativ werden.
 *
 * BONUS:
 *
 * Zählt zusätzlich:
 *
 * - Erfolgreiche Angriffe
 * - Verwendete Heiltränke
 * - Insgesamt verursachten Schaden
 * - Insgesamt erhaltenen Schaden
 *
 * Zählt dabei nur den tatsächlich abgezogenen Schaden.
 *
 * Gebt am Ende eine vollständige Kampfstatistik aus.
 *
 * =============================================================
 * LEVEL 14 - FINAL BOSS
 * MIDDLE EARTH OS: FELLOWSHIP MANAGEMENT SYSTEM
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 45-60 Minuten oder länger
 *
 * Elrond hat festgestellt, dass die Verwaltung
 * der Gefährtenschaft vollkommen ineffizient ist.
 *
 * Die bisherige Software besteht aus einer Datei namens:
 *
 * gefaehrten_final_final_MORDOR_NEU.xlsx
 *
 * Gandalf kennt das Passwort nicht mehr.
 * Pippin hat das Backup gelöscht.
 * Gollum behauptet, die Datei gehöre ihm.
 *
 * Entwickelt ein vollständiges Verwaltungssystem
 * für die Gefährten von Mittelerde.
 *
 * -------------------------------------------------------------
 * STARTBEDINGUNGEN
 * -------------------------------------------------------------
 *
 * Gruppenkapazität: 9
 * Registrierte Gefährten: 6
 * Goldbestand: 300
 * Lebensmittelbestand: 100 Portionen
 * Zurückgelegte Reisetage: 0
 * Abgeschlossene Missionen: 0
 * Insgesamt gesammelte Erfahrungspunkte: 0
 *
 * Bereits registrierte Gefährten:
 *
 * Frodo
 * Sam
 * Gandalf
 * Aragorn
 * Legolas
 * Gimli
 *
 * Erstellt ein String-Array für die Namen.
 *
 * Erstellt zusätzlich ein int-Array für die Stärke
 * der einzelnen Gefährten.
 *
 * Startwerte:
 *
 * Frodo: 20
 * Sam: 30
 * Gandalf: 90
 * Aragorn: 80
 * Legolas: 75
 * Gimli: 85
 *
 * Erstellt außerdem ein int-Array für die individuell
 * gesammelten Erfahrungspunkte.
 *
 * Jeder Gefährte beginnt mit 0 Erfahrungspunkten.
 *
 * Alle drei Arrays besitzen dieselbe Länge.
 *
 * ========================================
 *             MIDDLE EARTH OS
 * ========================================
 *
 *  1. Gefährten anzeigen
 *  2. Gefährten aufnehmen
 *  3. Gefährten umbenennen
 *  4. Gefährten suchen
 *  5. Mission starten
 *  6. Gefährten trainieren
 *  7. Lebensmittel kaufen
 *  8. Gefährtenschaft erweitern
 *  9. Nächsten Reisetag starten
 * 10. Gefährtenstatistik anzeigen
 * 11. Reisestatus anzeigen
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
 * OPTION 1 - GEFÄHRTEN ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche registrierten Gefährten aus.
 *
 * Beispiel:
 *
 * ID 1 | Frodo   | Stärke: 20 | XP: 0
 * ID 2 | Sam     | Stärke: 30 | XP: 0
 * ID 3 | Gandalf | Stärke: 90 | XP: 0
 *
 * Freie Array-Plätze sollen nicht ausgegeben werden.
 *
 * -------------------------------------------------------------
 * OPTION 2 - GEFÄHRTEN AUFNEHMEN
 * -------------------------------------------------------------
 *
 * Fragt nach folgenden Informationen:
 *
 * - Name
 * - Alter
 * - Volk
 * - Stärke
 * - Bereit für die Reise? (boolean)
 *
 * Erlaubte Völker:
 *
 * Hobbit
 * Mensch
 * Elb
 * Zwerg
 * Zauberer
 *
 * Ein Gefährte darf in unserem Spiel aufgenommen werden,
 * wenn folgende Bedingungen erfüllt sind:
 *
 * - Der Name ist nicht leer.
 * - Der Name wurde noch nicht vergeben.
 * - Das Alter beträgt mindestens 18.
 * - Das Volk ist gültig.
 * - Die Stärke liegt zwischen 1 und 100.
 * - Der Gefährte ist bereit für die Reise.
 * - Es ist noch ein freier Platz vorhanden.
 *
 * Überprüft mithilfe einer Schleife, ob der Name
 * bereits vergeben wurde.
 *
 * Groß- und Kleinschreibung spielen dabei keine Rolle.
 *
 * Speichert den Namen und die Stärke in den
 * entsprechenden Arrays.
 *
 * Die Erfahrungspunkte beginnen bei 0.
 *
 * Aktualisiert die Anzahl der registrierten Gefährten.
 *
 * Alter, Volk und Reisebereitschaft müssen für diese
 * Übung nicht dauerhaft gespeichert werden.
 *
 * Gebt abhängig vom Volk eine zusätzliche Meldung aus:
 *
 * Hobbit:
 * "WARNUNG: Lebensmittelverbrauch könnte steigen."
 *
 * Mensch:
 * "Willkommen im Projektmanagement von Gondor."
 *
 * Elb:
 * "Premium-Grafikpaket erfolgreich installiert."
 *
 * Zwerg:
 * "Axttreiber erfolgreich geladen."
 *
 * Zauberer:
 * "Administratorrechte wurden angefordert."
 *
 * -------------------------------------------------------------
 * OPTION 3 - GEFÄHRTEN UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Gefährten mit ihrer ID an.
 *
 * Fragt nach der ID und dem neuen Namen.
 *
 * Überprüft:
 *
 * - Existiert die ausgewählte ID?
 * - Ist der neue Name nicht leer?
 * - Ist der Name nicht bereits einem anderen
 *   Gefährten zugeordnet?
 *
 * Überschreibt anschließend den bisherigen Namen.
 *
 * Stärke und Erfahrungspunkte bleiben unverändert.
 *
 * Beispiel:
 *
 * Gandalf
 *
 * wird zu:
 *
 * Gandalf der Weiße - Premium Edition
 *
 * -------------------------------------------------------------
 * OPTION 4 - GEFÄHRTEN SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach dem Namen eines Gefährten.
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
 * - Stärke
 * - Erfahrungspunkte
 *
 * Wenn niemand gefunden wurde:
 *
 * ERROR 404: Companion not found.
 *
 * "Bitte überprüfen Sie die Minen von Moria."
 *
 * -------------------------------------------------------------
 * OPTION 5 - MISSION STARTEN
 * -------------------------------------------------------------
 *
 * Erstellt folgende Missionen:
 *
 * ========================================
 *              QUEST TERMINAL
 * ========================================
 *
 * 1. Kartoffeln für Sam sammeln
 *    Mindeststärke: 10
 *    Belohnung: 30 Gold
 *    Lebensmittelverbrauch: 2
 *    Erfahrungspunkte: 10
 *
 * 2. Bree erkunden
 *    Mindeststärke: 20
 *    Belohnung: 60 Gold
 *    Lebensmittelverbrauch: 5
 *    Erfahrungspunkte: 20
 *
 * 3. Die Minen von Moria erkunden
 *    Mindeststärke: 50
 *    Belohnung: 150 Gold
 *    Lebensmittelverbrauch: 10
 *    Erfahrungspunkte: 50
 *
 * 4. Helms Klamm verteidigen
 *    Mindeststärke: 75
 *    Belohnung: 300 Gold
 *    Lebensmittelverbrauch: 20
 *    Erfahrungspunkte: 100
 *
 * 5. Mordors Buchhaltungssoftware reparieren
 *    Mindeststärke: 100
 *    Belohnung: 1000 Gold
 *    Lebensmittelverbrauch: 30
 *    Erfahrungspunkte: 250
 *
 * 0. Mission abbrechen
 *
 * ========================================
 *
 * Fragt den Benutzer:
 *
 * - Welche Mission soll gestartet werden?
 * - Welcher Gefährte soll sie erledigen?
 *
 * Eine Mission ist nur erfolgreich, wenn:
 *
 * - Die Mission existiert.
 * - Der ausgewählte Gefährte existiert.
 * - Die Stärke des Gefährten ausreicht.
 * - Genügend Lebensmittel vorhanden sind.
 *
 * Bei einer erfolgreichen Mission:
 *
 * - Belohnung zum Goldbestand addieren
 * - Lebensmittelbestand reduzieren
 * - Erfahrungspunkte des Gefährten erhöhen
 * - Gesamterfahrungspunkte erhöhen
 * - Abgeschlossene Missionen um eins erhöhen
 *
 * Beispiel mit den Startwerten:
 *
 * Ausgewählter Gefährte: Gandalf
 * Mission: Helms Klamm verteidigen
 *
 * LOADING QUEST...
 * CHECKING CHARACTER STRENGTH...
 * CASTING LEGENDARY SPELL...
 *
 * QUEST COMPLETE!
 *
 * Belohnung: 300 Gold
 * Erfahrungspunkte: 100
 * Verbrauchte Lebensmittel: 20
 *
 * Neuer Goldbestand: 600
 * Verbleibende Lebensmittel: 80
 *
 * Bei einer fehlgeschlagenen Mission dürfen sich
 * keine Bestände oder Statistiken verändern.
 *
 * Die Missionen dürfen wiederholt werden.
 * Jede Wiederholung gilt als neuer Auftrag.
 *
 * -------------------------------------------------------------
 * OPTION 6 - GEFÄHRTEN TRAINIEREN
 * -------------------------------------------------------------
 *
 * Zeigt sämtliche Gefährten mit ihrer Stärke an.
 *
 * Fragt nach der ID des Gefährten,
 * der trainiert werden soll.
 *
 * Ein Training kostet 50 Goldstücke.
 *
 * Bei erfolgreichem Training steigt die Stärke
 * des ausgewählten Gefährten um zehn Punkte.
 *
 * Die maximale Stärke beträgt 100.
 *
 * Voraussetzungen:
 *
 * - Der Gefährte existiert.
 * - Mindestens 50 Goldstücke sind vorhanden.
 * - Die Stärke liegt unter 100.
 *
 * Bei erfolgreichem Training:
 *
 * "CHARACTER UPGRADE SUCCESSFUL!"
 *
 * Bei maximaler Stärke:
 *
 * "ERROR: Dieser Gefährte hat Mittelerde durchgespielt."
 *
 * -------------------------------------------------------------
 * OPTION 7 - LEBENSMITTEL KAUFEN
 * -------------------------------------------------------------
 *
 * Ein Händler aus dem Auenland bietet Lebensmittel an.
 *
 * Eine Lebensmittelportion kostet zwei Goldstücke.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Die Anzahl muss größer als 0 sein.
 * Der Goldbestand muss ausreichen.
 *
 * Bei erfolgreichem Kauf:
 *
 * - Goldbestand reduzieren
 * - Lebensmittelbestand erhöhen
 *
 * Beispiel:
 *
 * Gewünschte Portionen: 20
 * Gesamtkosten: 40 Gold
 *
 * "FOOD DELIVERY SUCCESSFUL!"
 *
 * Pippin:
 * "Das reicht gerade so bis zum zweiten Frühstück."
 *
 * -------------------------------------------------------------
 * OPTION 8 - GEFÄHRTENSCHAFT ERWEITERN
 * -------------------------------------------------------------
 *
 * Ein zusätzlicher Gefährtenplatz kostet 100 Goldstücke.
 *
 * Fragt den Benutzer, wie viele zusätzliche Plätze
 * benötigt werden.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Gesamtkosten.
 *
 * Wenn genügend Gold vorhanden ist:
 *
 * - Erstellt ein größeres String-Array für die Namen.
 * - Erstellt ein größeres int-Array für die Stärke.
 * - Erstellt ein größeres int-Array für die XP.
 * - Kopiert sämtliche vorhandenen Informationen.
 * - Ersetzt die bisherigen Arrays.
 * - Zieht die Kosten vom Goldbestand ab.
 *
 * Die Anzahl der registrierten Gefährten verändert
 * sich durch die Erweiterung nicht.
 *
 * Achtet darauf, dass sämtliche Arrays weiterhin
 * dieselbe Länge besitzen.
 *
 * "FELLOWSHIP MEMORY ALLOCATION SUCCESSFUL!"
 *
 * -------------------------------------------------------------
 * OPTION 9 - NÄCHSTEN REISETAG STARTEN
 * -------------------------------------------------------------
 *
 * Jeder Reisetag verbraucht Lebensmittel und Gold.
 *
 * Pro Gefährte werden zwei Lebensmittelportionen benötigt.
 *
 * Frodo, Sam, Merry und Pippin benötigen jeweils
 * fünf zusätzliche Portionen.
 *
 * Diese Sonderregel gilt für die entsprechenden Namen,
 * unabhängig von der Groß- und Kleinschreibung.
 *
 * Zusätzlich kostet jeder Reisetag zehn Goldstücke.
 *
 * Berechnet mithilfe einer Schleife zunächst den
 * gesamten Lebensmittelbedarf.
 *
 * Überprüft anschließend, ob genügend Lebensmittel
 * und Gold vorhanden sind.
 *
 * Wenn beide Bestände ausreichen:
 *
 * - Lebensmittelbestand reduzieren
 * - Goldbestand reduzieren
 * - Anzahl der Reisetage um eins erhöhen
 *
 * Beispiel mit den Startwerten:
 *
 * Frodo benötigt 7 Portionen.
 * Sam benötigt 7 Portionen.
 * Gandalf benötigt 2 Portionen.
 * Aragorn benötigt 2 Portionen.
 * Legolas benötigt 2 Portionen.
 * Gimli benötigt 2 Portionen.
 *
 * Gesamtverbrauch: 22 Portionen
 * Reisekosten: 10 Gold
 *
 * DAY 1 COMPLETED!
 *
 * Verbleibende Lebensmittel: 78
 * Verbleibendes Gold: 290
 *
 * Wenn die Bestände nicht ausreichen, kann der
 * nächste Reisetag nicht gestartet werden.
 *
 * Sämtliche Werte bleiben in diesem Fall unverändert.
 *
 * Bei jedem fünften erfolgreich abgeschlossenen Reisetag:
 *
 * "ACHIEVEMENT: ONE DOES NOT SIMPLY WALK INTO MORDOR!"
 *
 * Verwendet hierfür den Modulo-Operator.
 *
 * -------------------------------------------------------------
 * OPTION 10 - GEFÄHRTENSTATISTIK
 * -------------------------------------------------------------
 *
 * Gebt für jeden registrierten Gefährten aus:
 *
 * - Name
 * - Stärke
 * - Erfahrungspunkte
 *
 * Berechnet anschließend:
 *
 * - Gesamte Stärke der Gefährtenschaft
 * - Durchschnittliche Stärke
 * - Höchste Stärke
 * - Niedrigste Stärke
 * - Name des stärksten Gefährten
 * - Name des schwächsten Gefährten
 * - Gesamte Erfahrungspunkte der aktuellen Gefährten
 * - Gefährte mit den meisten Erfahrungspunkten
 * - Anzahl der Gefährten mit Stärke 100
 *
 * Bei einem Gleichstand genügt jeweils der erste Gefährte.
 *
 * Wenn keine Gefährten registriert sind, darf nicht
 * durch 0 dividiert werden.
 *
 * Wenn Gimli stärker als Legolas ist:
 *
 * "Gimli hat einen Screenshot der Statistik erstellt."
 *
 * Wenn Legolas stärker als Gimli ist:
 *
 * "Gimli bezeichnet die Statistik als manipuliert."
 *
 * Dieser Vergleich soll nur stattfinden,
 * wenn beide Gefährten vorhanden sind.
 *
 * -------------------------------------------------------------
 * OPTION 11 - REISESTATUS
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Informationen aus.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *            FELLOWSHIP REPORT
 * ========================================
 *
 * Zurückgelegte Reisetage: 0
 * Registrierte Gefährten: 6
 * Gruppenkapazität: 9
 * Freie Plätze: 3
 * Goldbestand: 300
 * Lebensmittel: 100
 * Abgeschlossene Missionen: 0
 * Gesamterfahrungspunkte: 0
 *
 * ========================================
 *
 * Berechnet zusätzlich, wie viele vollständige
 * Reisetage mit den vorhandenen Beständen noch
 * möglich wären.
 *
 * Berücksichtigt dabei sowohl den Lebensmittelbedarf
 * als auch die täglichen Reisekosten.
 *
 * Der kleinere der beiden Werte entscheidet.
 *
 * Wenn keine Gefährten vorhanden sind,
 * soll keine Reiseberechnung durchgeführt werden.
 *
 * Bei weniger als 20 Goldstücken:
 *
 * "WARNUNG: Gondor befindet sich in einer Finanzkrise."
 *
 * Wenn die Lebensmittel nicht für einen weiteren
 * Reisetag ausreichen:
 *
 * "CRITICAL ERROR: SecondBreakfastNotFoundException"
 *
 * Wenn keine freien Plätze vorhanden sind:
 *
 * "ERROR: FellowshipArrayFullException"
 *
 * -------------------------------------------------------------
 * OPTION 0 - PROGRAMM BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet die Menüschleife.
 *
 * SHUTTING DOWN MIDDLE EARTH OS...
 * SAVING FELLOWSHIP DATABASE...
 * BACKUP SUCCESSFUL...
 *
 * ERROR: Pippin hat das Backup gelöscht.
 *
 * Gandalf:
 * "Fool of a Took!"
 *
 * =============================================================
 * BONUS 1 - DER EINE RING
 * =============================================================
 *
 * Erstellt zusätzlich ein boolean-Array.
 *
 * Dieses Array soll speichern, welcher Gefährte
 * aktuell den Einen Ring besitzt.
 *
 * true  = besitzt den Ring
 * false = besitzt den Ring nicht
 *
 * Zu Beginn besitzt Frodo den Ring.
 *
 * Ergänzt einen Menüpunkt, über den der Ring
 * an einen anderen Gefährten übergeben werden kann.
 *
 * Fragt nach der ID des neuen Ringträgers.
 *
 * Überprüft, ob die ID gültig ist.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Setzt alle Werte des boolean-Arrays auf false.
 * - Setzt den Wert des neuen Ringträgers auf true.
 *
 * Es darf immer nur einen Ringträger geben.
 *
 * Wenn die ausgewählte ID ungültig ist,
 * darf sich der bisherige Ringträger nicht verändern.
 *
 * Gebt beim Reisestatus zusätzlich den Namen
 * des aktuellen Ringträgers aus.
 *
 * Wenn Gimli den Ring erhält:
 *
 * "Gimli versucht, das Problem mit einer Axt zu lösen."
 *
 * Wenn Gandalf den Ring erhält:
 *
 * "WARNUNG: Administratorrechte werden erweitert."
 *
 * Wenn Günther den Ring erhält:
 *
 * "CRITICAL ERROR: WORLD DOMINATION INITIATED!"
 *
 * Bei einer Erweiterung der Gefährtenschaft muss
 * auch das boolean-Array vergrößert werden.
 *
 * =============================================================
 * BONUS 2 - DIE SCHÄTZE VON MITTELERDE
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Orten:
 *
 * Auenland
 * Bree
 * Bruchtal
 * Moria
 * Helms Klamm
 *
 * Erstellt zusätzlich ein int-Array mit den dort
 * vorhandenen Goldstücken:
 *
 * 20, 50, 100, 200, 150
 *
 * Erstellt außerdem ein int-Array mit den dort
 * vorhandenen Lebensmittelportionen:
 *
 * 50, 20, 40, 10, 30
 *
 * Alle drei Arrays gehören zusammen.
 *
 * Ergänzt einen Menüpunkt zur Schatzsuche.
 *
 * Zeigt sämtliche Orte mit ihren Nummern an.
 *
 * Fragt den Benutzer, welchen Ort er erkunden möchte.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gold zum Goldbestand addieren
 * - Lebensmittel zum Lebensmittelbestand addieren
 * - Beide Werte des ausgewählten Ortes auf 0 setzen
 *
 * Dadurch können die Schätze eines Ortes nicht
 * mehrfach eingesammelt werden.
 *
 * Die Arrays müssen außerhalb der Menüschleife
 * erstellt werden.
 *
 * Wenn beide Werte bereits 0 sind:
 *
 * "ERROR: TreasureNotFoundException"
 *
 * "Gollum war offenbar schneller."
 *
 * =============================================================
 * BONUS 3 - GOLLUMS RÄTSELSPIEL
 * =============================================================
 *
 * Erstellt ein kleines Java-Quiz.
 *
 * Erstellt ein String-Array mit folgenden Fragen:
 *
 * 1. Bei welchem Index beginnt ein Array?
 * 2. Welche Schleife läuft mindestens einmal?
 * 3. Welche Methode vergleicht den Inhalt zweier Strings?
 * 4. Welcher Operator steht für logisches ODER?
 * 5. Welcher Operator liefert den Rest einer Division?
 *
 * Erstellt ein zweites String-Array mit den Antworten:
 *
 * 0
 * do-while
 * equals
 * ||
 * %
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
 * "ACHIEVEMENT UNLOCKED: RIDDLE MASTER!"
 *
 * Gollum:
 * "Es hat Java gelernt, mein Schatz!"
 *
 * Bei null richtigen Antworten:
 *
 * "Gollum empfiehlt eine Wiederholung von Tag 01."
 *
 * =============================================================
 * BONUS 4 - EIN GEFÄHRTE VERLÄSST DIE GRUPPE
 * =============================================================
 *
 * Ergänzt einen Menüpunkt, über den ein Gefährte
 * aus der Gruppe entfernt werden kann.
 *
 * Fragt nach der ID des Gefährten.
 *
 * Überprüft, ob die ID gültig ist.
 *
 * Falls das Ringträger-System umgesetzt wurde,
 * darf der aktuelle Ringträger die Gruppe erst verlassen,
 * nachdem er den Ring übergeben hat.
 *
 * Verschiebt anschließend alle nachfolgenden
 * Array-Elemente um einen Platz nach links.
 *
 * Setzt den letzten zuvor belegten Platz zurück:
 *
 * Name: null
 * Stärke: 0
 * Erfahrungspunkte: 0
 * Ringbesitz, falls vorhanden: false
 *
 * Reduziert die Anzahl der registrierten Gefährten.
 *
 * Achtet darauf, dass sämtliche parallelen Arrays
 * gemeinsam verschoben werden.
 *
 * Die historische Gesamtanzahl gesammelter
 * Erfahrungspunkte bleibt erhalten.
 *
 * Die Statistik der aktuell registrierten Gefährten
 * muss jedoch neu berechnet werden.
 *
 * "Companion successfully uninstalled."
 *
 * =============================================================
 * BONUS 5 - SAMS KARTOFFELHANDEL
 * =============================================================
 *
 * Ergänzt einen Menüpunkt, über den Lebensmittel
 * verkauft werden können.
 *
 * Eine Lebensmittelportion kann für ein Goldstück
 * verkauft werden.
 *
 * Fragt nach der gewünschten Verkaufsmenge.
 *
 * Die Menge muss größer als 0 sein.
 *
 * Es dürfen nicht mehr Lebensmittel verkauft werden,
 * als tatsächlich vorhanden sind.
 *
 * Aktualisiert anschließend beide Bestände.
 *
 * Sam:
 * "Kartoffeln kochen, stampfen, verkaufen."
 *
 * =============================================================
 * BONUS 6 - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt beim Anzeigen des Reisestatus folgende Erfolge:
 *
 * Mindestens fünf abgeschlossene Missionen:
 *
 * "ACHIEVEMENT: Adventurer of Middle Earth"
 *
 * Mindestens neun registrierte Gefährten:
 *
 * "ACHIEVEMENT: The Fellowship of the Array"
 *
 * Mindestens 200 Lebensmittelportionen:
 *
 * "ACHIEVEMENT: Second Breakfast Premium"
 *
 * Mindestens 1000 Goldstücke:
 *
 * "ACHIEVEMENT: Capitalist of Gondor"
 *
 * Mindestens zehn abgeschlossene Reisetage:
 *
 * "ACHIEVEMENT: Professional Walker"
 *
 * Mindestens drei Gefährten mit Stärke 100:
 *
 * "ACHIEVEMENT: Legendary Fellowship"
 *
 * Kein Gold und keine Lebensmittel:
 *
 * "ACHIEVEMENT: Boromir's Financial Management"
 *
 * =============================================================
 * BONUS 7 - DER SCHICKSALSBERG
 * =============================================================
 *
 * Voraussetzung: Das Ringträger-System wurde umgesetzt.
 *
 * Ergänzt einen Menüpunkt:
 *
 * "Den Einen Ring zerstören"
 *
 * Die finale Mission ist nur möglich, wenn:
 *
 * - Mindestens neun Gefährten registriert sind.
 * - Mindestens 20 Reisetage abgeschlossen wurden.
 * - Mindestens zehn Missionen abgeschlossen wurden.
 * - Die Gefährtenschaft insgesamt mindestens
 *   500 Stärkepunkte besitzt.
 * - Mindestens 50 Lebensmittelportionen vorhanden sind.
 * - Ein registrierter Gefährte den Ring besitzt.
 * - Der Ring noch nicht zerstört wurde.
 *
 * Wenn eine Voraussetzung nicht erfüllt ist,
 * gebt eine entsprechende Fehlermeldung aus.
 *
 * Bei erfolgreicher Mission:
 *
 * - 50 Lebensmittelportionen abziehen
 * - Sämtliche Ringbesitz-Werte auf false setzen
 * - Eine boolean-Variable auf true setzen,
 *   die speichert, dass der Ring zerstört wurde
 *
 * Die finale Mission darf nur einmal erfolgreich
 * abgeschlossen werden.
 *
 * Nach der Zerstörung darf der Ring nicht mehr
 * an andere Gefährten übergeben werden.
 *
 * Gebt anschließend folgende Meldungen aus:
 *
 * ========================================
 *             FINAL QUEST COMPLETE
 * ========================================
 *
 * Connecting to Mount Doom...
 * Checking Ring permissions...
 * Deleting Ring.exe...
 * Removing Sauron from administrators...
 * Uninstalling MordorOS...
 *
 * RING SUCCESSFULLY DESTROYED!
 *
 * ACHIEVEMENT UNLOCKED: LORD OF THE LOOPS!
 *
 * Mittelerde wurde gerettet.
 *
 * Frodo kann endlich nach Hause.
 * Sam kann endlich Kartoffeln anbauen.
 * Gimli und Legolas streiten weiterhin.
 * Gandalf geht in den Ruhestand.
 *
 * Pippin erhält keinen Zugriff mehr auf
 * den Produktionsserver.
 *
 * ========================================
 *
 * =============================================================
 * BONUS 8 - SECRET ENDING
 * =============================================================
 *
 * Wenn folgende Bedingungen gleichzeitig erfüllt sind:
 *
 * - Der Eine Ring wurde zerstört.
 * - Günther ist Mitglied der Gefährtenschaft.
 * - Mindestens 1000 Goldstücke sind vorhanden.
 * - Mindestens 200 Lebensmittelportionen sind vorhanden.
 *
 * Erscheint beim Reisestatus folgende Meldung:
 *
 * ========================================
 *           SECRET ENDING UNLOCKED
 * ========================================
 *
 * Sauron wurde besiegt.
 *
 * Aragorn wurde zum König gekrönt.
 *
 * Mittelerde befindet sich in Frieden.
 *
 * Günther hat mittlerweile sämtliche Anteile
 * an Gondor erworben.
 *
 * Mordor wurde in ein Tierheim umgewandelt.
 *
 * Der Schicksalsberg dient als vollautomatische
 * Thunfisch-Konservenfabrik.
 *
 * Günther:
 *
 * "Ein Thunfisch, sie alle zu knechten."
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
 * - Palantir
 * - Administratorrechte von Sauron
 * - 300 Jahre Berufserfahrung als Zauberer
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
 * Ihr müsst nicht alle Probleme gleichzeitig lösen.
 *
 * =============================================================
 *
 * Boromir:
 *
 * "One does not simply write a bug-free application."
 *
 * =============================================================
 *
 * Pippin:
 *
 * while (true) {
 *     System.out.println("What about second breakfast?");
 * }
 *
 * Gandalf:
 *
 * "FOOL OF A TOOK! WO IST DIE ABBRUCHBEDINGUNG?"
 *
 * =============================================================
 */
}
