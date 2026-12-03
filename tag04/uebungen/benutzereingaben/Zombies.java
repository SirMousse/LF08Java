package tag04.uebungen.benutzereingaben;

public class Zombies {
    /*
 * =============================================================
 * ÜBUNG: ZOMBIE APOCALYPSE - THE WALKING DEAD CODE
 * SurvivalOS - Version 0.0.1 Apocalypse Edition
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
 * Wir schreiben das Jahr 2035.
 *
 * Ein Entwickler hat an einem Freitag um 16:59 Uhr
 * ungetesteten Code auf den Produktivserver geladen.
 *
 * Was als kleines Software-Update geplant war,
 * endete in einer weltweiten Zombie-Apokalypse.
 *
 * Die Menschheit steht kurz vor dem Aussterben.
 *
 * Das Internet ist ausgefallen.
 * StackOverflow ist nicht erreichbar.
 * Die letzten Entwickler müssen selbstständig nachdenken.
 *
 * Die Situation ist absolut katastrophal.
 *
 * Ihr gehört zu einer kleinen Gruppe Überlebender,
 * die sich in einem verlassenen Rechenzentrum versteckt.
 *
 * Euer Ziel ist es, ein textbasiertes Survival-Spiel
 * zu programmieren, in dem die Entscheidungen des Spielers
 * darüber bestimmen, ob er die Zombie-Apokalypse überlebt.
 *
 * =============================================================
 * AUFGABE 1 - ERSTELLE DEINEN ÜBERLEBENDEN (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens ZombieApocalypse.
 *
 * Erstellt einen Scanner und fragt folgende Daten ab:
 *
 * - Vollständiger Name          (String)
 * - Alter                       (int)
 * - Gewicht des Rucksacks       (double)
 * - Besitzt eine Taschenlampe?  (boolean)
 * - Ehemaliger Beruf            (String)
 *
 * Der Beruf darf aus mehreren Wörtern bestehen.
 *
 * ACHTUNG:
 *
 * Denkt an die nextLine()-Falle nach nextBoolean().
 *
 * Jeder Spieler beginnt mit folgenden Werten:
 *
 * - 100 Lebenspunkten           (int)
 * - 50 Energiepunkten           (int)
 * - 3 Konservendosen             (int)
 * - Keinem Verbandskasten        (boolean)
 * - Keinem Schlüssel             (boolean)
 *
 * Gebt anschließend eine persönliche Begrüßung aus.
 *
 * BEISPIEL:
 *
 * Wie lautet dein Name? Max Mustermann
 * Wie alt bist du? 28
 * Wie schwer ist dein Rucksack? 5
 * Besitzt du eine Taschenlampe? true
 * Was war dein Beruf? Java Entwickler
 *
 * Willkommen, Max Mustermann!
 *
 * Ehemaliger Beruf: Java Entwickler
 * Aktueller Beruf: Nicht sterben.
 *
 * =============================================================
 * AUFGABE 2 - DEIN EHEMALIGER BERUF (5 Minuten)
 * =============================================================
 *
 * Abhängig vom ehemaligen Beruf erhält der Spieler
 * einen besonderen Startbonus.
 *
 * -------------------------------------------------------------
 * Beruf                 Bonus
 * -------------------------------------------------------------
 * Arzt                  Verbandskasten
 * Polizist              +20 Energiepunkte
 * Koch                  +3 Konservendosen
 * Java Entwickler       +10 Energiepunkte und Schlüssel
 * Andere Berufe         Kein Bonus
 * -------------------------------------------------------------
 *
 * Verwendet if, else if und else.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * HINWEIS:
 *
 * equalsIgnoreCase()
 *
 * Mögliche Ausgaben:
 *
 * Arzt:
 * "Endlich jemand mit einer sinnvollen Ausbildung!"
 *
 * Polizist:
 * "Deine Überlebensfähigkeiten wurden verbessert."
 *
 * Koch:
 * "Du kannst sogar Dosenravioli zum Gourmetessen erklären."
 *
 * Java Entwickler:
 * "Du hast den Serverraum-Schlüssel gefunden."
 * "Jahrelanges Debugging hat dich auf die Apokalypse vorbereitet."
 *
 * Andere Berufe:
 * "Du hast keine besonderen Fähigkeiten."
 * "Aber immerhin bist du noch kein Zombie."
 *
 * =============================================================
 * AUFGABE 3 - DIE SUCHE NACH VORRÄTEN (5 Minuten)
 * =============================================================
 *
 * Dein Unterschlupf benötigt dringend neue Vorräte.
 *
 * Du verlässt das Rechenzentrum und erreichst eine Kreuzung.
 *
 * Wohin möchtest du gehen?
 *
 * 1. Verlassener Supermarkt
 * 2. Dunkles Krankenhaus
 * 3. Ehemaliger Computerladen
 *
 * Fragt den Spieler nach seiner Entscheidung.
 *
 * Speichert die Auswahl als int.
 *
 * -------------------------------------------------------------
 * OPTION 1 - DER SUPERMARKT
 * -------------------------------------------------------------
 *
 * Du findest sechs Konservendosen.
 *
 * Leider befindet sich zwischen den Regalen ein Zombie,
 * der offenbar immer noch auf ein Sonderangebot wartet.
 *
 * Auswirkungen:
 *
 * +6 Konservendosen
 * -20 Lebenspunkte
 * -10 Energiepunkte
 *
 * -------------------------------------------------------------
 * OPTION 2 - DAS KRANKENHAUS
 * -------------------------------------------------------------
 *
 * Das Krankenhaus ist komplett dunkel.
 *
 * Wenn der Spieler eine Taschenlampe besitzt:
 *
 * - Er findet einen Verbandskasten.
 * - Er verliert 10 Energiepunkte.
 *
 * Andernfalls:
 *
 * - Er stolpert über einen Rollstuhl.
 * - Er verliert 30 Lebenspunkte.
 * - Er verliert 10 Energiepunkte.
 *
 * Ausgabe:
 *
 * "ERROR 404: Lichtschalter nicht gefunden."
 *
 * -------------------------------------------------------------
 * OPTION 3 - DER COMPUTERLADEN
 * -------------------------------------------------------------
 *
 * Du findest einen Schlüssel und zwei Konservendosen.
 *
 * Außerdem entdeckst du eine Grafikkarte für 1999 Euro.
 *
 * Selbst während der Apokalypse sind die Preise absurd.
 *
 * Auswirkungen:
 *
 * Schlüssel vorhanden: true
 * +2 Konservendosen
 * -15 Energiepunkte
 *
 * -------------------------------------------------------------
 * UNGÜLTIGE AUSWAHL
 * -------------------------------------------------------------
 *
 * Du läufst im Kreis und verlierst 5 Energiepunkte.
 *
 * "ERROR 404: Ziel nicht gefunden."
 *
 * Gebt anschließend den aktuellen Zustand des Spielers aus.
 *
 * =============================================================
 * AUFGABE 4 - DIE ÜBERLEBENSPAUSE (5 Minuten)
 * =============================================================
 *
 * Nach der Suche benötigt der Spieler eine Pause.
 *
 * Fragt den Spieler:
 *
 * Wie viele Konservendosen möchtest du essen?
 *
 * Speichert die Eingabe als int.
 *
 * Eine Konservendose liefert 15 Energiepunkte.
 *
 * Berechnet:
 *
 * Zusätzliche Energie = Anzahl gegessener Dosen * 15
 *
 * Die Anzahl der gegessenen Dosen darf:
 *
 * - Nicht negativ sein.
 * - Nicht größer als der vorhandene Vorrat sein.
 *
 * Bei einer gültigen Eingabe:
 *
 * - Zieht die gegessenen Dosen vom Vorrat ab.
 * - Addiert die zusätzliche Energie.
 *
 * Die Energie darf maximal 100 betragen.
 *
 * Bei einer ungültigen Eingabe:
 *
 * "ERROR 400: Ungültige Ravioli-Transaktion."
 *
 * Vorräte und Energie bleiben dann unverändert.
 *
 * Wenn der Spieler einen Verbandskasten besitzt,
 * fragt zusätzlich:
 *
 * Möchtest du deinen Verbandskasten benutzen? true/false
 *
 * Bei true:
 *
 * - 30 Lebenspunkte hinzufügen.
 * - Verbandskasten auf false setzen.
 *
 * Die Lebenspunkte dürfen maximal 100 betragen.
 *
 * =============================================================
 * AUFGABE 5 - DIE LETZTE FLUCHT (5 Minuten)
 * =============================================================
 *
 * Plötzlich ertönt ein Alarm.
 *
 * Eine Horde Zombies nähert sich deinem Unterschlupf.
 *
 * Einer der Zombies trägt ein T-Shirt mit der Aufschrift:
 *
 * "It works on my machine."
 *
 * Du musst eine Entscheidung treffen.
 *
 * 1. Zum Evakuierungsbus rennen
 * 2. Dich im Serverraum verstecken
 * 3. Den geheimen Notausgang benutzen
 *
 * Erstellt eine boolean-Variable namens gerettet.
 *
 * -------------------------------------------------------------
 * OPTION 1 - DER EVAKUIERUNGSBUS
 * -------------------------------------------------------------
 *
 * Der Spieler kann den Bus erreichen, wenn:
 *
 * - Er mindestens 60 Energiepunkte besitzt.
 * - Er mindestens 30 Lebenspunkte besitzt.
 * - Sein Rucksack maximal 15 kg wiegt.
 *
 * Verwendet logische Operatoren.
 *
 * Bei Erfolg:
 *
 * gerettet = true
 *
 * Ausgabe:
 *
 * "Du erreichst den Evakuierungsbus!"
 * "Dein Überlebens-Abo wurde verlängert."
 *
 * Andernfalls:
 *
 * gerettet = false
 *
 * Ausgabe:
 *
 * "Du bist nicht fit genug für die Flucht."
 *
 * -------------------------------------------------------------
 * OPTION 2 - DER SERVERRAUM
 * -------------------------------------------------------------
 *
 * Die Tür zum Serverraum ist verschlossen.
 *
 * Der Spieler benötigt einen Schlüssel UND
 * eine Taschenlampe.
 *
 * Wenn beide Voraussetzungen erfüllt sind:
 *
 * gerettet = true
 *
 * Ausgabe:
 *
 * "Du hast dich erfolgreich im Serverraum versteckt."
 * "Die Zombies haben Angst vor der Java-Dokumentation."
 *
 * Andernfalls:
 *
 * gerettet = false
 *
 * Ausgabe:
 *
 * "ACCESS DENIED: Serverraum nicht zugänglich."
 *
 * -------------------------------------------------------------
 * OPTION 3 - DER GEHEIME NOTAUSGANG
 * -------------------------------------------------------------
 *
 * Der Notausgang besitzt ein elektronisches Zahlenschloss.
 *
 * Auf einem Zettel daneben steht:
 *
 * "Die Antwort auf das Leben, das Universum und den ganzen Rest."
 *
 * Fragt den Spieler nach dem Passwort.
 *
 * Das korrekte Passwort lautet:
 *
 * 42
 *
 * Lest das Passwort als String mit nextLine() ein.
 *
 * ACHTUNG:
 *
 * Denkt an den Zeilenrest nach nextInt().
 *
 * Bei korrektem Passwort:
 *
 * gerettet = true
 *
 * Ausgabe:
 *
 * "ACCESS GRANTED!"
 * "Der geheime Notausgang öffnet sich."
 *
 * Andernfalls:
 *
 * gerettet = false
 *
 * Ausgabe:
 *
 * "ACCESS DENIED!"
 * "Du hättest mehr Science-Fiction lesen sollen."
 *
 * -------------------------------------------------------------
 * UNGÜLTIGE AUSWAHL
 * -------------------------------------------------------------
 *
 * gerettet = false
 *
 * "Du stehst verwirrt herum."
 * "Die Zombies bedanken sich für deine Geduld."
 *
 * =============================================================
 * AUFGABE 6 - DER ÜBERLEBENSBERICHT (5 Minuten)
 * =============================================================
 *
 * Bestimmt abhängig vom Zustand des Spielers,
 * welches Ende erreicht wurde.
 *
 * ENDE 1 - LEGENDÄRER ÜBERLEBENDER
 *
 * Der Spieler wurde gerettet UND besitzt:
 *
 * - Mindestens 80 Lebenspunkte
 * - Mindestens 80 Energiepunkte
 * - Mindestens 3 Konservendosen
 *
 * Ausgabe:
 *
 * "LEGENDARY SURVIVOR!"
 * "Du bist offiziell besser vorbereitet als die Regierung."
 *
 * ENDE 2 - ÜBERLEBT
 *
 * Der Spieler wurde gerettet, erfüllt aber nicht
 * alle Voraussetzungen für das legendäre Ende.
 *
 * Ausgabe:
 *
 * "MISSION SUCCESSFUL!"
 * "Du hast die Zombie-Apokalypse überlebt."
 *
 * ENDE 3 - ZOMBIE
 *
 * Der Spieler wurde nicht gerettet.
 *
 * Ausgabe:
 *
 * "GAME OVER!"
 * "Du bist jetzt ein Zombie."
 * "Deine Programmierkenntnisse bleiben unverändert."
 *
 * Gebt anschließend einen vollständigen Bericht aus.
 *
 * =============================================================
 * BEISPIEL EINES VOLLSTÄNDIGEN SPIELABLAUFS
 * =============================================================
 *
 *                 THE WALKING DEAD CODE
 *                     SURVIVAL OS
 *
 * [OK] Zombie-Simulation gestartet
 * [OK] Menschheit fast deinstalliert
 * [ERROR] Internetverbindung nicht verfügbar
 * [ERROR] StackOverflow nicht erreichbar
 *
 * Name: Max Mustermann
 * Alter: 28
 * Rucksackgewicht: 5
 * Taschenlampe vorhanden? true
 * Ehemaliger Beruf: Java Entwickler
 *
 * Willkommen, Max Mustermann!
 *
 * +10 Energiepunkte
 * Schlüssel erhalten!
 *
 * ------------------- VORRATSSUCHE ----------------------------
 *
 * 1. Supermarkt
 * 2. Krankenhaus
 * 3. Computerladen
 *
 * Deine Auswahl: 1
 *
 * Du findest sechs Konservendosen!
 * Ein Zombie überrascht dich!
 *
 * -20 Lebenspunkte
 * -10 Energiepunkte
 * +6 Konservendosen
 *
 * ------------------- ÜBERLEBENSPAUSE -------------------------
 *
 * Wie viele Konservendosen möchtest du essen? 2
 *
 * +30 Energiepunkte
 *
 * ------------------- EVAKUIERUNG -----------------------------
 *
 * 1. Evakuierungsbus
 * 2. Serverraum
 * 3. Geheimer Notausgang
 *
 * Deine Auswahl: 1
 *
 * Du erreichst den Evakuierungsbus!
 *
 * =============================================================
 *                    ÜBERLEBENSBERICHT
 * =============================================================
 *
 * Name:               Max Mustermann
 * Alter:              28
 * Beruf:              Java Entwickler
 * Lebenspunkte:       80
 * Energiepunkte:      80
 * Konservendosen:     7
 * Rucksackgewicht:    5.0 kg
 * Taschenlampe:       true
 * Schlüssel:          true
 * Verbandskasten:     false
 * Gerettet:           true
 *
 * STATUS: LEGENDARY SURVIVOR!
 *
 * Du hast die Zombie-Apokalypse überlebt.
 *
 * Leider beginnt morgen wieder der Java-Unterricht.
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TESTFALL 1 - DER LEGENDÄRE ENTWICKLER
 *
 * Beruf: Java Entwickler
 * Rucksackgewicht: 5
 * Taschenlampe: true
 * Vorratssuche: 1
 * Gegessene Dosen: 2
 * Flucht: 1
 *
 * Erwartung:
 *
 * Lebenspunkte: 80
 * Energiepunkte: 80
 * Konservendosen: 7
 * Gerettet: true
 * Legendärer Überlebender
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 2 - DER ARZT
 *
 * Beruf: Arzt
 * Taschenlampe: false
 * Vorratssuche: 2
 * Gegessene Dosen: 0
 * Verbandskasten benutzen: true
 * Flucht: 3
 * Passwort: 42
 *
 * Erwartung:
 *
 * Lebenspunkte: 100
 * Energiepunkte: 40
 * Verbandskasten: false
 * Gerettet: true
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 3 - DER VERWIRRTE KOCH
 *
 * Beruf: Koch
 * Vorratssuche: 1
 * Gegessene Dosen: 999
 *
 * Erwartung:
 *
 * Ungültige Eingabe.
 * Konservendosen und Energie bleiben unverändert.
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 4 - DER DUNKLE SERVERRAUM
 *
 * Beruf: Java Entwickler
 * Taschenlampe: false
 * Flucht: 2
 *
 * Erwartung:
 *
 * Flucht fehlgeschlagen.
 * Game Over.
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 5 - DER SCHLECHTE HACKER
 *
 * Flucht: 3
 * Passwort: admin123
 *
 * Erwartung:
 *
 * ACCESS DENIED!
 * Game Over.
 *
 * =============================================================
 * BONUS 1 - GÜNTHER HAT ÜBERLEBT
 * =============================================================
 *
 * Wenn der Name des Spielers "Günther" lautet,
 * erhält er zu Beginn zehn zusätzliche Konservendosen.
 *
 * Ausgabe:
 *
 * "Katze erkannt!"
 * "Weltherrschaft trotz Zombie-Apokalypse weiterhin geplant."
 *
 * Groß- und Kleinschreibung sollen egal sein.
 *
 * =============================================================
 * BONUS 2 - DER ZOMBIE-TEST
 * =============================================================
 *
 * Fragt den Spieler zu Beginn:
 *
 * Wurdest du bereits von einem Zombie gebissen? true/false
 *
 * Wenn die Antwort true lautet, endet das Spiel sofort.
 *
 * Ausgabe:
 *
 * "WARNUNG: Zombie-Infektion erkannt!"
 * "Dein Betriebssystem wird aktualisiert ..."
 * "Human.exe wurde beendet."
 * "Zombie.exe wurde erfolgreich gestartet."
 *
 * =============================================================
 * BONUS 3 - DIE RUCKSACKPHYSIK
 * =============================================================
 *
 * Jede gefundene Konservendose wiegt 0.4 kg.
 *
 * Erhöht das Rucksackgewicht beim Finden neuer Dosen.
 * Verringert es beim Essen von Dosen.
 *
 * Die Startdosen sind bereits im eingegebenen
 * Rucksackgewicht enthalten.
 *
 * Berücksichtigt auch die zusätzlichen Dosen
 * aus den Berufsboni.
 *
 * Das Rucksackgewicht darf nicht negativ werden.
 *
 * =============================================================
 * BONUS 4 - DIE ZOMBIE-SICHERHEITSFRAGE
 * =============================================================
 *
 * Ein verdächtiger Überlebender nähert sich.
 *
 * Um herauszufinden, ob er ein Zombie ist,
 * stellt ihr ihm folgende Frage:
 *
 * Wie vergleicht man zwei Strings in Java?
 *
 * 1. ==
 * 2. equals()
 * 3. =
 * 4. Mit einem Taschenrechner
 *
 * Bei Antwort 2:
 *
 * "Du bist eindeutig noch ein Mensch."
 * "Du erhältst zwei zusätzliche Konservendosen."
 *
 * Andernfalls:
 *
 * "WARNUNG: Möglicher Zombie oder JavaScript-Entwickler."
 *
 * =============================================================
 * BONUS 5 - DER LETZTE FUNKSPRUCH
 * =============================================================
 *
 * Fragt den Spieler am Ende nach seinem letzten Funkspruch.
 *
 * Der Funkspruch darf aus mehreren Wörtern bestehen.
 *
 * Beispiel:
 *
 * "Hier ist Max. Ich lebe noch, aber mein Akku ist leer."
 *
 * Verwendet nextLine() und gebt den Funkspruch aus.
 *
 * Denkt an die nextLine()-Falle!
 *
 * =============================================================
 * BONUS 6 - DAS GEHEIME ENDE
 * =============================================================
 *
 * Wenn der Spieler gerettet wurde UND mindestens
 * zehn Konservendosen besitzt, erscheint:
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * Du gründest ein neues Unternehmen:
 *
 * Zombie Survival Solutions GmbH
 *
 * Geschäftsmodell:
 *
 * Dosenravioli als monatliches Software-Abonnement.
 *
 * Die Menschheit ist gerettet.
 * Der Kapitalismus leider auch.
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
 * Energie und Vorräten dauerhaft in den entsprechenden
 * Variablen gespeichert werden.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG, ÜBERLEBENDE!
 * =============================================================
 *
 * Regeln für die Zombie-Apokalypse:
 *
 * 1. Niemals freitags deployen.
 * 2. Niemals ohne Backup arbeiten.
 * 3. Niemals Strings mit == vergleichen.
 * 4. Niemals einem Zombie Administratorrechte geben.
 * 5. Niemals nextLine() nach nextInt() vergessen.
 *
 * Der Unterschied zwischen einem Zombie und einem
 * Java-Entwickler nach acht Stunden Debugging:
 *
 * Der Zombie hat Feierabend.
 *
 * =============================================================
 */
}
