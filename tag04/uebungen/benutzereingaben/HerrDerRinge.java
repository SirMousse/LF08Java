package tag04.uebungen.benutzereingaben;

public class HerrDerRinge {
    
}/*
 * =============================================================
 * ÜBUNG: DER HERR DER RINGE - DIE GEFÄHRTEN VON NULLPOINTER
 * One Scanner to read them all!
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
 * - Strings vergleichen
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Mittelerde steht vor einer Katastrophe.
 *
 * Sauron hat Administratorrechte erhalten.
 * Gandalf hat sein Passwort vergessen.
 * Frodo besitzt einen Ring mit Root-Rechten.
 * Gimli weigert sich, mit Java zu arbeiten.
 * Legolas behauptet, sein Code hätte noch nie einen Fehler gehabt.
 * Gollum bezeichnet den Produktivserver als "Mein Schatz".
 *
 * Der Rat von Elrond hat beschlossen, eine neue Gemeinschaft
 * des Rings zu gründen.
 *
 * Leider wurde das bisherige Registrierungsprogramm in den
 * Feuern des Schicksalsbergs vernichtet.
 *
 * Eure Aufgabe ist es, ein neues Programm zu entwickeln,
 * das Gefährten registriert, ihre Eignung überprüft und
 * ihre Reise nach Mordor vorbereitet.
 *
 * Gandalf hat euch dafür 30 Minuten Zeit gegeben.
 *
 * "Ein Entwickler kommt niemals zu spät, Frodo Beutlin.
 *  Er kommt genau dann, wenn sein Code kompiliert."
 *
 * =============================================================
 * AUFGABE 1 - REGISTRIERUNG DER GEFÄHRTEN (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Mittelerde.
 *
 * Erstellt einen Scanner und fragt folgende Daten ab:
 *
 * - Name des Gefährten          (String)
 * - Volk                        (String)
 * - Alter                       (int)
 * - Lebenspunkte                (int)
 * - Verfügbares Gold            (double)
 * - Besitzt einen Ring?         (boolean)
 *
 * Mögliche Völker:
 *
 * - Hobbit
 * - Mensch
 * - Elb
 * - Zwerg
 *
 * Bei der Frage nach dem Ring soll der Benutzer
 * true oder false eingeben.
 *
 * HINWEIS:
 *
 * Verwendet die passenden Scanner-Methoden:
 *
 * nextLine()
 * nextInt()
 * nextDouble()
 * nextBoolean()
 *
 * Gebt anschließend eine persönliche Begrüßung aus.
 *
 * BEISPIEL:
 *
 * Willkommen beim Rat von Elrond!
 *
 * Wie lautet dein Name? Frodo Beutlin
 * Welchem Volk gehörst du an? Hobbit
 * Wie alt bist du? 50
 * Wie viele Lebenspunkte hast du? 80
 * Wie viel Gold besitzt du? 100
 * Besitzt du einen Ring? true
 *
 * Willkommen, Frodo Beutlin!
 * Dein Schicksal wird berechnet ...
 *
 * =============================================================
 * AUFGABE 2 - CHARAKTERKLASSE BESTIMMEN (5 Minuten)
 * =============================================================
 *
 * Abhängig vom Volk erhält jeder Gefährte eine
 * Charakterklasse, eine Waffe und einen Angriffsbonus.
 *
 * Verwendet if, else if und else.
 *
 * -------------------------------------------------------------
 * Volk       Klasse          Waffe              Angriffsbonus
 * -------------------------------------------------------------
 * Hobbit     Schurke         Stich               10
 * Mensch     Krieger         Langschwert         20
 * Elb        Bogenschütze    Elbenbogen          30
 * Zwerg      Berserker       Streitaxt           25
 * -------------------------------------------------------------
 *
 * Speichert die Charakterklasse, die Waffe und den
 * Angriffsbonus in passenden Variablen.
 *
 * Groß- und Kleinschreibung sollen beim Volk
 * keine Rolle spielen.
 *
 * HINWEIS:
 *
 * equalsIgnoreCase()
 *
 * Wenn das Volk unbekannt ist, erscheint:
 *
 * "ERROR 404: Volk nicht gefunden!"
 * "Bist du etwa ein Ork?"
 *
 * Unbekannte Völker dürfen der Gemeinschaft nicht beitreten.
 *
 * =============================================================
 * AUFGABE 3 - DER RAT VON ELROND (10 Minuten)
 * =============================================================
 *
 * Nicht jeder darf Mitglied der Gemeinschaft werden.
 *
 * Überprüft mithilfe von Bedingungen, ob der Gefährte
 * für die Reise nach Mordor geeignet ist.
 *
 * REGEL 1 - ALTER
 *
 * Der Gefährte muss mindestens 18 Jahre alt sein.
 *
 * Andernfalls erscheint:
 *
 * "ACCESS DENIED: Du bist zu jung für Mordor!"
 * "Bitte bring eine Einverständniserklärung deiner Eltern mit."
 *
 * REGEL 2 - LEBENSPUNKTE
 *
 * Lebenspunkte müssen zwischen 0 und 100 liegen.
 *
 * Bei ungültigen Werten erscheint:
 *
 * "ERROR 400: Ungültige Lebenspunkte!"
 * "Cheat Engine wurde erkannt."
 *
 * Ein Gefährte benötigt mindestens 50 Lebenspunkte,
 * um die Reise antreten zu dürfen.
 *
 * Andernfalls erscheint:
 *
 * "Zu wenig Lebenspunkte!"
 * "Bitte zuerst einen Heiltrank trinken."
 *
 * REGEL 3 - DER EINE RING
 *
 * Nur Hobbits dürfen in unserem Programm einen Ring tragen.
 *
 * Wenn der Gefährte einen Ring besitzt UND kein Hobbit ist,
 * wird die Aufnahme verweigert.
 *
 * Ausgabe:
 *
 * "WARNUNG: Unberechtigter Zugriff auf den Einen Ring!"
 * "Sauron wurde über diesen Vorfall informiert."
 *
 * REGEL 4 - GOLD
 *
 * Für die Reise benötigt jeder Gefährte mindestens
 * 30 Goldstücke.
 *
 * Wenn der Gefährte weniger Gold besitzt, erscheint:
 *
 * "ERROR 402: Zu wenig Gold!"
 * "Gandalf akzeptiert leider kein PayPal."
 *
 * REGEL 5 - ERFOLGREICHE AUFNAHME
 *
 * Wenn alle Bedingungen erfüllt sind, wird der Gefährte
 * in die Gemeinschaft aufgenommen.
 *
 * Ausgabe:
 *
 * "HTTP 200: Willkommen in der Gemeinschaft des Rings!"
 *
 * HINWEIS:
 *
 * Eine boolean-Variable namens aufnahmeErlaubt
 * könnte euch bei dieser Aufgabe helfen.
 *
 * =============================================================
 * AUFGABE 4 - DIE REISE NACH MORDOR (5 Minuten)
 * =============================================================
 *
 * Bei einer erfolgreichen Aufnahme soll die Reise
 * nach Mordor vorbereitet werden.
 *
 * Fragt den Gefährten nach folgenden Informationen:
 *
 * - Wie viele Tage soll die Reise dauern? (int)
 * - Wie viele Mahlzeiten benötigst du pro Tag? (int)
 *
 * Beide Werte müssen größer als 0 sein.
 *
 * Eine Mahlzeit kostet 2 Goldstücke.
 *
 * Berechnet:
 *
 * - Die gesamte Anzahl benötigter Mahlzeiten.
 * - Die gesamten Verpflegungskosten.
 * - Das verbleibende Gold nach dem Einkauf.
 * - Die Angriffskraft des Gefährten.
 *
 * FORMELN:
 *
 * Mahlzeiten = Reisetage * Mahlzeiten pro Tag
 *
 * Verpflegungskosten = Mahlzeiten * 2
 *
 * Restgold = Gold - Verpflegungskosten
 *
 * Angriffskraft = Lebenspunkte + Angriffsbonus
 *
 * Wenn das Gold für die Verpflegung nicht ausreicht,
 * soll eine Fehlermeldung erscheinen.
 *
 * "ERROR 402: Nicht genügend Gold für die Reise!"
 * "Du kannst Mordor nicht mit leerem Magen betreten."
 *
 * Bei einem Hobbit zusätzlich:
 *
 * "Was ist mit dem zweiten Frühstück?"
 *
 * Bei ungültigen Reiseangaben oder zu wenig Gold
 * darf die Reise nicht gestartet werden.
 *
 * =============================================================
 * AUFGABE 5 - DER CHARAKTERBOGEN (5 Minuten)
 * =============================================================
 *
 * Gebt bei einer erfolgreichen Reisevorbereitung
 * einen übersichtlichen Charakterbogen aus.
 *
 * BEISPIEL EINES VOLLSTÄNDIGEN PROGRAMMABLAUFS:
 *
 * =============================================================
 *                  MITTELERDE OS
 *                  VERSION 1.0.0
 * =============================================================
 *
 * Systemstatus: Sauron beobachtet dich.
 *
 * Name: Frodo Beutlin
 * Volk: Hobbit
 * Alter: 50
 * Lebenspunkte: 80
 * Gold: 100
 * Besitzt einen Ring? true
 *
 * HTTP 200: Aufnahme erfolgreich!
 *
 * Wie viele Tage soll die Reise dauern? 5
 * Wie viele Mahlzeiten pro Tag? 6
 *
 * =============================================================
 *                    CHARAKTERBOGEN
 * =============================================================
 *
 * Name:               Frodo Beutlin
 * Volk:               Hobbit
 * Klasse:             Schurke
 * Alter:              50 Jahre
 * Waffe:              Stich
 * Lebenspunkte:       80
 * Angriffsbonus:      10
 * Angriffskraft:      90
 * Ring im Besitz:     true
 *
 * ------------------- REISEPLAN -------------------------------
 *
 * Reiseziel:          Mordor
 * Reisedauer:         5 Tage
 * Mahlzeiten pro Tag: 6
 * Mahlzeiten gesamt:  30
 * Verpflegungskosten: 60.0 Gold
 * Verbleibendes Gold: 40.0 Gold
 *
 * -------------------------------------------------------------
 *
 * STATUS: BEREIT FÜR MORDOR!
 *
 * Gandalf: "Du kannst passieren!"
 * Sam: "Haben wir auch genug Kartoffeln?"
 * Gollum: "Mein Schaaaaatz!"
 *
 * =============================================================
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TESTFALL 1 - FRODO
 *
 * Volk: Hobbit
 * Alter: 50
 * Lebenspunkte: 80
 * Gold: 100
 * Ring: true
 * Reisetage: 5
 * Mahlzeiten pro Tag: 6
 *
 * Erwartung:
 * Aufnahme erfolgreich.
 * Angriffskraft: 90
 * Verpflegungskosten: 60 Gold
 * Restgold: 40 Gold
 *
 * TESTFALL 2 - BOROMIR
 *
 * Volk: Mensch
 * Alter: 40
 * Lebenspunkte: 100
 * Gold: 200
 * Ring: true
 *
 * Erwartung:
 * Aufnahme verweigert, unberechtigter Ringbesitz.
 *
 * TESTFALL 3 - DER JUNIOR-ENTWICKLER
 *
 * Volk: Mensch
 * Alter: 12
 * Lebenspunkte: 100
 * Gold: 100
 * Ring: false
 *
 * Erwartung:
 * Aufnahme verweigert, zu jung.
 *
 * TESTFALL 4 - CHEATER
 *
 * Volk: Elb
 * Alter: 2000
 * Lebenspunkte: 9999
 * Gold: 100
 * Ring: false
 *
 * Erwartung:
 * Aufnahme verweigert, ungültige Lebenspunkte.
 *
 * TESTFALL 5 - SAURON
 *
 * Volk: Ork
 * Alter: 5000
 * Lebenspunkte: 100
 * Gold: 9999
 * Ring: true
 *
 * Erwartung:
 * Aufnahme verweigert, unbekanntes Volk.
 *
 * TESTFALL 6 - DER PLEITE-HOBBIT
 *
 * Volk: Hobbit
 * Alter: 50
 * Lebenspunkte: 80
 * Gold: 30
 * Ring: false
 * Reisetage: 5
 * Mahlzeiten pro Tag: 6
 *
 * Erwartung:
 * Aufnahme erfolgreich, Reise aber nicht finanzierbar.
 *
 * =============================================================
 * BONUS 1 - DU KANNST NICHT VORBEI!
 * =============================================================
 *
 * Vor der Reise muss der Gefährte eine Brücke überqueren.
 *
 * Gandalf fragt nach einem geheimen Passwort.
 *
 * Fragt den Benutzer nach dem Passwort.
 *
 * Das korrekte Passwort lautet:
 *
 * Mellon
 *
 * Bei einem korrekten Passwort erscheint:
 *
 * "ACCESS GRANTED: Die Tore von Moria öffnen sich."
 *
 * Andernfalls:
 *
 * "YOU SHALL NOT PASS!"
 *
 * Bei einem falschen Passwort darf die Reise
 * nicht gestartet werden.
 *
 * ACHTUNG:
 *
 * Nach nextInt(), nextDouble() oder nextBoolean()
 * kann noch ein Zeilenrest vorhanden sein.
 *
 * Denkt an die nextLine()-Falle!
 *
 * =============================================================
 * BONUS 2 - DAS ZWEITE FRÜHSTÜCK
 * =============================================================
 *
 * Hobbits benötigen mindestens sechs Mahlzeiten pro Tag.
 *
 * Wenn der Gefährte ein Hobbit ist UND weniger als
 * sechs Mahlzeiten pro Tag eingegeben hat, erhöht
 * die Anzahl automatisch auf sechs.
 *
 * Ausgabe:
 *
 * "ERROR 418: Hobbit benötigt zweites Frühstück!"
 * "Mahlzeiten wurden automatisch angepasst."
 *
 * Die Verpflegungskosten müssen mit der angepassten
 * Anzahl berechnet werden.
 *
 * =============================================================
 * BONUS 3 - GIMLI GEGEN LEGOLAS
 * =============================================================
 *
 * Wenn der Gefährte ein Zwerg oder ein Elb ist,
 * fragt zusätzlich:
 *
 * "Wie viele Orks hast du besiegt?"
 *
 * Speichert die Anzahl in einer int-Variable.
 *
 * Ab 50 Orks:      Legendärer Orkvernichter
 * Ab 20 Orks:      Erfahrener Krieger
 * Ab  1 Ork:       Nachwuchskrieger
 * Genau 0 Orks:    Praktikant von Mittelerde
 * Negative Anzahl: Ungültige Eingabe
 *
 * Achtet auf die richtige Reihenfolge der Bedingungen.
 *
 * =============================================================
 * BONUS 4 - GOLLUMS SCHATZ
 * =============================================================
 *
 * Wenn der Name des Gefährten Gollum oder Sméagol lautet,
 * erscheint eine zusätzliche Sicherheitswarnung.
 *
 * "WARNUNG: Verdächtiger Benutzer erkannt!"
 * "Ring bitte nicht unbeaufsichtigt lassen."
 *
 * Wenn dieser Gefährte zusätzlich einen Ring besitzt,
 * erscheint:
 *
 * "CRITICAL ERROR: Mein Schaaaaatz!"
 * "Sicherheitsprotokoll aktiviert."
 *
 * =============================================================
 * BONUS 5 - GANDALFS ENTWICKLER-RÄNGE
 * =============================================================
 *
 * Vergebt abhängig von der Angriffskraft einen Rang.
 *
 * Ab 120:    Gandalf der Weiße
 * Ab 100:    Meister von Mittelerde
 * Ab  80:    Erfahrener Gefährte
 * Unter 80:  Junior Ringträger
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
 *
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Eine Exception-Behandlung ist noch nicht erforderlich.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Bearbeitet zuerst die Pflichtaufgaben.
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG, GEFÄHRTEN!
 * =============================================================
 *
 * Drei Scanner den Elbenkönigen hoch im Licht,
 * sieben den Zwergenherrschern in ihren Hallen aus Stein,
 * neun den Menschen, dem ewigen Debugging verfallen,
 * einer dem dunklen Herrscher auf dunklem Server.
 *
 * Ein Scanner, sie alle zu lesen,
 * sie alle zu prüfen,
 * ins Programm zu treiben
 * und ewig an Java zu binden.
 *
 * Möge euer Code kompilieren.
 * Mögen eure Bedingungen korrekt sein.
 * Möge eure Konsole frei von Exceptions bleiben.
 *
 * Mit freundlichen Grüßen
 *
 * Gandalf der Graue
 * Senior Java Developer
 * Scrum Master von Mittelerde
 * Zertifizierter Balrog-Administrator
 *
 * =============================================================
 */
