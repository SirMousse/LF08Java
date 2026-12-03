package tag04.uebungen.benutzereingaben;

public class JapanischesKernkraftwerk {
    /*
 * =============================================================
 * ÜBUNG: NIPPON REACTOR OS - PANIK IM KONTROLLRAUM
 * Java statt JavaScript. Reaktor statt Produktivserver.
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
 * Willkommen im fiktiven japanischen Kernkraftwerk
 * "NullPointer Energy" irgendwo in Japan.
 *
 * Das Kraftwerk besitzt ein neues digitales Kontrollsystem.
 * Zumindest steht das so in der Präsentation der Geschäftsleitung.
 *
 * In Wirklichkeit besteht das System aus:
 *
 * - Einem Windows-XP-Rechner
 * - Einer Excel-Tabelle aus dem Jahr 2003
 * - Einem Taschenrechner
 * - Einer Katze namens Godzilla
 *
 * Der bisherige Systemadministrator hat versehentlich
 * den gesamten Quellcode gelöscht.
 *
 * Sein letzter Git-Commit lautete:
 *
 * "Wird schon funktionieren."
 *
 * Seitdem befindet er sich im Urlaub.
 *
 * Eure Aufgabe ist es, einen vereinfachten, fiktiven
 * Kontrollraum-Simulator in Java zu entwickeln.
 *
 * Alle Werte, Einheiten und Regeln dieser Aufgabe sind
 * frei erfundene Spielmechaniken und haben nichts mit
 * der tatsächlichen Steuerung eines Kernkraftwerks zu tun.
 *
 * =============================================================
 * AUFGABE 1 - SCHICHTBEGINN (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens ReactorOS.
 *
 * Erstellt einen Scanner und fragt folgende Informationen ab:
 *
 * - Name des Mitarbeiters       (String)
 * - Mitarbeiter-ID              (int)
 * - Sicherheitslevel            (int)
 * - Anzahl getrunkener Kaffees  (int)
 * - Sicherheitsfreigabe         (boolean)
 *
 * Bei der Sicherheitsfreigabe soll der Mitarbeiter
 * true oder false eingeben.
 *
 * Gebt anschließend eine persönliche Begrüßung aus.
 *
 * BEISPIEL:
 *
 * Willkommen bei Nippon Reactor OS!
 *
 * Name: Takeshi Tanaka
 * Mitarbeiter-ID: 1337
 * Sicherheitslevel: 4
 * Anzahl Kaffee: 3
 * Sicherheitsfreigabe vorhanden? true
 *
 * Konnichiwa, Takeshi Tanaka!
 * Deine Schicht beginnt jetzt.
 *
 * =============================================================
 * AUFGABE 2 - ZUGANG ZUM SIMULATOR (5 Minuten)
 * =============================================================
 *
 * Nicht jeder Mitarbeiter darf den Simulator bedienen.
 *
 * Ein Mitarbeiter erhält Zugang, wenn:
 *
 * - Seine Mitarbeiter-ID größer als 0 ist.
 * - Sein Sicherheitslevel zwischen 3 und 5 liegt.
 * - Eine Sicherheitsfreigabe vorhanden ist.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Bei erfolgreicher Anmeldung erscheint:
 *
 * "ACCESS GRANTED: Willkommen im Kontrollraum!"
 *
 * Andernfalls erscheint:
 *
 * "ACCESS DENIED: Bitte zurück zum Drucker-Support."
 *
 * Überprüft zusätzlich den Kaffeekonsum:
 *
 * 0 Kaffee:
 * "WARNUNG: Mitarbeiter befindet sich im Energiesparmodus."
 *
 * 1 bis 3 Kaffee:
 * "Mitarbeiter ist betriebsbereit."
 *
 * 4 bis 5 Kaffee:
 * "Mitarbeiter befindet sich im Turbo-Modus."
 *
 * Mehr als 5 Kaffee:
 * "Mitarbeiter vibriert mit 60 Hertz."
 *
 * Negative Anzahl:
 * "ERROR: Negativer Kaffee wurde noch nicht erfunden."
 *
 * =============================================================
 * AUFGABE 3 - SIMULATORSTATUS ERFASSEN (5 Minuten)
 * =============================================================
 *
 * Nur bei erfolgreicher Anmeldung sollen weitere
 * Benutzereingaben abgefragt werden.
 *
 * Fragt folgende simulierte Werte ab:
 *
 * - Energiepunkte           (double)
 * - Systemstabilität        (int)
 * - Anzahl aktiver Alarme   (int)
 * - Godzilla gesichtet?     (boolean)
 *
 * Die Energiepunkte und die Systemstabilität müssen
 * jeweils zwischen 0 und 100 liegen.
 *
 * Die Anzahl der Alarme darf nicht negativ sein.
 *
 * Bei ungültigen Werten erscheint:
 *
 * "ERROR 400: Ungültige Simulatordaten!"
 * "Bitte keine Werte mit der Stirn eingeben."
 *
 * =============================================================
 * AUFGABE 4 - SYSTEMSTATUS BESTIMMEN (5 Minuten)
 * =============================================================
 *
 * Bestimmt anhand der eingegebenen Spielwerte einen
 * Status für den Kontrollraum-Simulator.
 *
 * Verwendet if, else if und else.
 *
 * STATUS 1 - GODZILLA
 *
 * Wenn Godzilla gesichtet wurde:
 *
 * "ERROR 666: Godzilla vor dem Gebäude!"
 * "Der Simulator wechselt in den Kaiju-Modus."
 *
 * STATUS 2 - CHAOS
 *
 * Wenn mindestens 5 Alarme aktiv sind:
 *
 * "STATUS: ABSOLUTES CHAOS"
 * "Hat jemand versucht, Windows zu aktualisieren?"
 *
 * STATUS 3 - INSTABIL
 *
 * Wenn die Systemstabilität unter 50 liegt:
 *
 * "STATUS: INSTABIL"
 * "Der Praktikant hat vermutlich etwas angefasst."
 *
 * STATUS 4 - WARNUNG
 *
 * Wenn mindestens ein Alarm aktiv ist:
 *
 * "STATUS: WARNUNG"
 * "Irgendwo blinkt etwas. Sehr professionell."
 *
 * STATUS 5 - NORMALBETRIEB
 *
 * Wenn keine der vorherigen Bedingungen zutrifft:
 *
 * "STATUS: NORMALBETRIEB"
 * "Alles funktioniert. Das ist verdächtig."
 *
 * WICHTIG:
 *
 * Es soll nur ein Status ausgegeben werden.
 *
 * Ungültige Simulatordaten müssen vorher abgefangen werden.
 *
 * Achtet auf die richtige Reihenfolge der Bedingungen.
 *
 * =============================================================
 * AUFGABE 5 - ENERGIEPUNKTE UND UMSATZ (5 Minuten)
 * =============================================================
 *
 * Die Geschäftsleitung möchte wissen, wie erfolgreich
 * die aktuelle Spielrunde des Simulators war.
 *
 * Fragt den Mitarbeiter nach der simulierten Spieldauer
 * in Stunden.
 *
 * Verwendet dafür den Datentyp int.
 *
 * Die Spieldauer muss größer als 0 sein.
 *
 * Berechnet anschließend:
 *
 * Gesamtpunkte = Energiepunkte * Spieldauer
 *
 * Virtueller Umsatz = Gesamtpunkte * 25
 *
 * Virtuelle Betriebskosten = Spieldauer * 500
 *
 * Virtueller Gewinn = Umsatz - Betriebskosten
 *
 * Alle Geldbeträge werden in Spiel-Yen angegeben.
 *
 * Wenn der Gewinn größer als 0 ist:
 *
 * "Geschäftsleitung zufrieden."
 *
 * Wenn der Gewinn genau 0 ist:
 *
 * "Herzlichen Glückwunsch. Du hast umsonst gearbeitet."
 *
 * Wenn der Gewinn kleiner als 0 ist:
 *
 * "Geschäftsleitung hat den Praktikanten entlassen."
 *
 * =============================================================
 * AUFGABE 6 - SCHICHTBERICHT (5 Minuten)
 * =============================================================
 *
 * Gebt bei gültigen Eingaben einen übersichtlichen
 * Schichtbericht auf der Konsole aus.
 *
 * BEISPIEL EINES VOLLSTÄNDIGEN PROGRAMMABLAUFS:
 *
 * =============================================================
 *                    NIPPON REACTOR OS
 *                    VERSION 0.0.1 BETA
 * =============================================================
 *
 * Systemstatus: Hoffentlich stabil.
 *
 * Name: Takeshi Tanaka
 * Mitarbeiter-ID: 1337
 * Sicherheitslevel: 4
 * Anzahl Kaffee: 3
 * Sicherheitsfreigabe vorhanden? true
 *
 * ACCESS GRANTED: Willkommen im Kontrollraum!
 * Mitarbeiter ist betriebsbereit.
 *
 * Energiepunkte: 80
 * Systemstabilität: 95
 * Anzahl aktiver Alarme: 0
 * Godzilla gesichtet? false
 * Spieldauer in Stunden: 8
 *
 * =============================================================
 *                     SCHICHTBERICHT
 * =============================================================
 *
 * Mitarbeiter:          Takeshi Tanaka
 * Mitarbeiter-ID:       1337
 * Sicherheitslevel:     4
 * Kaffee:               3
 *
 * ------------------- SIMULATOR -------------------------------
 *
 * Energiepunkte:        80.0
 * Systemstabilität:     95
 * Aktive Alarme:        0
 * Godzilla gesichtet:   false
 *
 * STATUS: NORMALBETRIEB
 *
 * ------------------- BUCHHALTUNG -----------------------------
 *
 * Spieldauer:           8 Stunden
 * Gesamtpunkte:         640.0
 * Virtueller Umsatz:    16000.0 Yen
 * Betriebskosten:       4000.0 Yen
 * Gewinn:               12000.0 Yen
 *
 * Geschäftsleitung zufrieden.
 *
 * =============================================================
 *
 * Schicht erfolgreich beendet.
 *
 * Bitte speichern, bevor Windows ein Update installiert.
 *
 * Sayonara!
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TESTFALL 1 - DER MUSTERMITARBEITER
 *
 * Mitarbeiter-ID: 1337
 * Sicherheitslevel: 4
 * Sicherheitsfreigabe: true
 * Kaffee: 3
 * Energiepunkte: 80
 * Systemstabilität: 95
 * Alarme: 0
 * Godzilla: false
 * Spieldauer: 8
 *
 * Erwartung:
 * Zugang erlaubt, Normalbetrieb, Gewinn 12000 Yen.
 *
 * TESTFALL 2 - DER PRAKTIKANT
 *
 * Mitarbeiter-ID: 42
 * Sicherheitslevel: 1
 * Sicherheitsfreigabe: true
 *
 * Erwartung:
 * Zugang verweigert.
 *
 * TESTFALL 3 - DER UNBEFUGTE MITARBEITER
 *
 * Mitarbeiter-ID: 42
 * Sicherheitslevel: 5
 * Sicherheitsfreigabe: false
 *
 * Erwartung:
 * Zugang verweigert.
 *
 * TESTFALL 4 - GODZILLA IST ZURÜCK
 *
 * Bei erfolgreicher Anmeldung:
 *
 * Energiepunkte: 80
 * Systemstabilität: 95
 * Alarme: 0
 * Godzilla: true
 *
 * Erwartung:
 * Kaiju-Modus, obwohl alle anderen Werte normal sind.
 *
 * TESTFALL 5 - WINDOWS UPDATE
 *
 * Bei erfolgreicher Anmeldung:
 *
 * Energiepunkte: 80
 * Systemstabilität: 90
 * Alarme: 8
 * Godzilla: false
 *
 * Erwartung:
 * Absolutes Chaos.
 *
 * TESTFALL 6 - CHEAT ENGINE
 *
 * Bei erfolgreicher Anmeldung:
 *
 * Energiepunkte: 99999
 * Systemstabilität: 150
 * Alarme: -5
 *
 * Erwartung:
 * Ungültige Simulatordaten.
 *
 * =============================================================
 * BONUS 1 - DAS GEHEIME PASSWORT
 * =============================================================
 *
 * Fragt den Mitarbeiter zusätzlich nach einem Passwort.
 *
 * Das Passwort für unseren Spielsimulator lautet:
 *
 * Sushi1337
 *
 * Nur bei korrektem Passwort darf sich der Mitarbeiter
 * anmelden, sofern auch alle anderen Bedingungen stimmen.
 *
 * Das Passwort soll zwischen Groß- und Kleinschreibung
 * unterscheiden.
 *
 * HINWEIS:
 *
 * equals()
 *
 * Achtet auf die nextLine()-Falle nach Zahleneingaben.
 *
 * =============================================================
 * BONUS 2 - DIE KATZE IM KONTROLLRAUM
 * =============================================================
 *
 * Wenn der Mitarbeitername "Godzilla" lautet,
 * erscheint eine zusätzliche Meldung:
 *
 * "WARNUNG: Katze auf der Tastatur erkannt!"
 * "Bitte entfernen, bevor sie Enter drückt."
 *
 * Groß- und Kleinschreibung sollen egal sein.
 *
 * =============================================================
 * BONUS 3 - DAS KAFFEEBUDGET
 * =============================================================
 *
 * Ein Kaffee kostet 150 Yen.
 *
 * Berechnet die gesamten Kaffeekosten des Mitarbeiters
 * und zieht sie vom virtuellen Gewinn ab.
 *
 * Wenn die Kaffeekosten höher als der ursprüngliche
 * Gewinn sind, erscheint:
 *
 * "Das Kraftwerk finanziert offenbar nur deinen Koffeinkonsum."
 *
 * =============================================================
 * BONUS 4 - DER MITARBEITERRANG
 * =============================================================
 *
 * Vergebt abhängig vom Sicherheitslevel einen Rang:
 *
 * Level 5: Supreme Administrator
 * Level 4: Senior Developer
 * Level 3: Junior Developer
 * Level 2: Kabelsortierer
 * Level 1: Drucker-Neustart-Beauftragter
 * Level 0: Praktikant ohne WLAN-Passwort
 *
 * Andere Werte sind ungültig.
 *
 * =============================================================
 * BONUS 5 - DER SCHICHTKOMMENTAR
 * =============================================================
 *
 * Fragt am Ende nach einem persönlichen Schichtkommentar.
 *
 * Der Mitarbeiter soll einen vollständigen Satz
 * eingeben können.
 *
 * Beispiel:
 *
 * Schichtkommentar: Godzilla hat meinen Laptop gefressen.
 *
 * Gebt diesen Kommentar im Schichtbericht aus.
 *
 * Verwendet nextLine() und denkt daran, dass nach
 * vorherigen Zahleneingaben ein Zeilenrest vorhanden
 * sein kann.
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
 * Ihr dürft davon ausgehen, dass bei Zahleneingaben
 * tatsächlich Zahlen eingegeben werden.
 *
 * Eine Exception-Behandlung ist noch nicht erforderlich.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG!
 * =============================================================
 *
 * Möge euer Code kompilieren.
 * Möge euer Kaffee niemals leer werden.
 * Möge Godzilla niemals Zugriff auf Git erhalten.
 *
 * Mit freundlichen Grüßen
 *
 * Takeshi Tanaka
 * Chief Nuclear Coffee Officer
 * Senior StackOverflow Engineer
 * Certified Godzilla Debugger
 *
 * Nippon NullPointer Energy
 *
 * "Unsere Software strahlt vor Qualität."
 *
 * =============================================================
 */
}
