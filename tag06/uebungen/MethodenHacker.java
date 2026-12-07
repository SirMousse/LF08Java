package tag06.uebungen;

public class MethodenHacker {
    /*
 * ============================================================
 *           HACKER-SIMULATOR – ACCESS DENIED
 * ============================================================
 *
 * Das Jahr ist 2077.
 *
 * Der Megakonzern NullCorp kontrolliert das gesamte Internet.
 * WLAN kostet 99 Euro pro Minute, Passwörter müssen 128 Zeichen
 * lang sein und sogar der Toaster benötigt ein Softwareupdate.
 *
 * Eine geheime Hackergruppe namens "Die Semikolon-Rebellen"
 * versucht, die digitale Freiheit zurückzugewinnen.
 *
 * Leider besteht die bisherige Hacker-Software nur aus
 * einer Main-Klasse mit 42.000 Zeilen Code.
 *
 * Eure Aufgabe ist es, einen objektorientierten
 * Hacker-Simulator zu entwickeln.
 *
 * Alle Aktionen finden ausschließlich in einer fiktiven
 * Spielsimulation statt. Es werden keine echten Systeme
 * oder Netzwerke angegriffen.
 *
 * Bearbeitungszeit: ca. 40 Minuten
 *
 * Wiederholung:
 * - Packages, Klassen und Objekte
 * - Attribute und Konstruktoren
 * - Klassenmethoden und Objektmethoden
 * - Parameter und Argumente
 * - Methoden mit und ohne Rückgabewert
 * - Attribute innerhalb von Methoden verändern
 * - Bedingungen und Schleifen
 *
 * Erstellt ein neues Package namens "hacker".
 *
 * Erstellt alle benötigten Klassen selbstständig.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 */


// ============================================================
// Aufgabe 1 – Die Hackergruppe entsteht (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - HackerZentrale
// - Hacker
// - Server
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Hacker besitzt folgende Attribute:
//
// - alias      (String)
// - skillLevel (int)
// - energie    (int)
// - bitcoins   (int)
//
// Die Klasse Server besitzt folgende Attribute:
//
// - name             (String)
// - sicherheitspunkte (int)
// - belohnung        (int)
//
// Erstellt für beide Klassen jeweils einen Konstruktor.
//
// Beim Hacker werden Alias und Skill-Level übergeben.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// - energie: 100
// - bitcoins: 0
//
// Beim Server werden alle Attribute übergeben.
//
// Erstellt in der Main folgende Objekte:
//
// Hacker: "DarkToast", Skill-Level 20
// Hacker: "Oma.exe", Skill-Level 50
//
// Server: "Smart-Toaster", 30 Sicherheitspunkte, 10 Bitcoins
// Server: "NullCorp", 100 Sicherheitspunkte, 50 Bitcoins






// ============================================================
// Aufgabe 2 – Willkommen im Darknet (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse HackerZentrale eine Klassenmethode
// namens systemStarten().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "INITIALIZING HACKER SYSTEM ..."
// "Verbindung zur geheimen Zentrale hergestellt."
// "Kaffeemaschine online."
// "Mama hat das WLAN-Passwort geändert."
// "MISSION STARTED!"
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse HackerZentrale zu erstellen.
//
// Erstellt anschließend in Hacker und Server jeweils
// eine Objektmethode namens statusAnzeigen().
//
// Die Methode soll alle Attribute des jeweiligen
// Objekts ausgeben.
//
// Ruft die Methode für alle vier Objekte auf.






// ============================================================
// Aufgabe 3 – Hacker müssen auch lernen (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hacker eine Methode namens lernen().
//
// Die Methode besitzt folgende Parameter:
//
// - thema   (String)
// - stunden (int)
//
// Pro Stunde steigt das Skill-Level um 5 Punkte.
//
// Gleichzeitig sinkt die Energie pro Stunde um 10 Punkte.
//
// Das Skill-Level darf maximal 100 betragen.
// Die Energie darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielaufruf:
//
// darkToast.lernen("Java", 3);
//
// Beispielausgabe:
//
// DarkToast lernt 3 Stunden Java.
// Skill-Level: 35
// Energie: 70
//
// Lasst beide Hacker unterschiedliche Themen lernen.
//
// Mögliche Themen:
//
// - Java
// - Objektorientierte Programmierung
// - Drucker anschließen
// - Stack Overflow richtig benutzen
// - Wie man Vim wieder verlässt
//
// Überprüft, ob sich die Attribute der beiden Hacker
// unabhängig voneinander verändern.






// ============================================================
// Aufgabe 4 – Koffein-Update installieren (6 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hacker eine Methode namens
// energyDrinkTrinken().
//
// Die Methode besitzt folgende Parameter:
//
// - getraenk (String)
// - menge    (int)
//
// Pro Getränk erhält der Hacker 20 Energiepunkte.
//
// Die Energie darf maximal 100 betragen.
//
// Die Methode soll die aktuelle Energie nach dem Trinken
// als int zurückgeben.
//
// Beispielaufruf:
//
// darkToast.energyDrinkTrinken("Java Juice", 2);
//
// Beispielausgabe:
//
// DarkToast trinkt 2 Dosen Java Juice.
// Koffein-Update erfolgreich installiert.
//
// Speichert den Rückgabewert in der Main in einer Variable
// und gebt ihn anschließend aus.
//
// Mögliche Getränke:
//
// - Java Juice
// - Red Bull der Rekursion
// - Flüssiges WLAN
// - Omas Hacker-Kaffee
// - NullPointer Espresso
//
// Achtung:
// Die Methode soll gleichzeitig ein Attribut verändern
// und einen Wert zurückgeben!






// ============================================================
// Aufgabe 5 – Die geheime Hackermission (10 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hacker eine Methode namens
// hackVersuch().
//
// Die Methode besitzt keine Parameter.
//
// Hat der Hacker mindestens 20 Energiepunkte:
//
// - Verliert er 20 Energiepunkte.
// - Gibt er sein aktuelles Skill-Level als int zurück.
//
// Hat der Hacker weniger als 20 Energiepunkte:
//
// - Bleibt die Energie unverändert.
// - Wird eine Fehlermeldung ausgegeben.
// - Gibt die Methode 0 zurück.
//
// Beispielausgabe:
//
// "DarkToast startet die simulierte Hackermission!"
//
// Oder:
//
// "ERROR 503: Hacker benötigt dringend Koffein."
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Server eine Methode namens
// hackEmpfangen().
//
// Die Methode besitzt einen int-Parameter namens staerke.
//
// Die Sicherheitspunkte des simulierten Servers werden
// um den übergebenen Wert reduziert.
//
// Die Sicherheitspunkte dürfen niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// ------------------------------------------------------------
//
// Erstellt anschließend in der Klasse Server eine Methode
// namens istGehackt().
//
// Die Methode besitzt keine Parameter.
//
// Betragen die Sicherheitspunkte 0, soll true
// zurückgegeben werden, ansonsten false.
//
// Die Methode soll keine Attribute verändern.
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Hacker eine weitere Methode
// namens belohnungErhalten().
//
// Die Methode besitzt einen int-Parameter namens menge.
//
// Die übergebene Menge wird zum Bitcoin-Bestand addiert.
//
// Die Methode gibt den aktuellen Bitcoin-Bestand zurück.
//
// ------------------------------------------------------------
//
// Simuliert nun in der Main eine Hackermission.
//
// 1. Erstellt eine Variable für die Stärke des Hackversuchs.
// 2. Ruft hackVersuch() auf und speichert den Rückgabewert.
// 3. Übergebt diesen Wert an hackEmpfangen() des Servers.
// 4. Wiederholt die Schritte 2 und 3 mit einer Schleife
//    insgesamt dreimal.
// 5. Prüft mithilfe von istGehackt(), ob der Server
//    erfolgreich gehackt wurde.
//
// Verwendet hierfür eine if-else-Abfrage.
//
// Wenn der Server erfolgreich gehackt wurde:
//
// - Erhält der Hacker die Bitcoin-Belohnung des Servers.
// - Wird der aktuelle Bitcoin-Bestand ausgegeben.
//
// Beispielausgabe:
//
// "ACCESS GRANTED!"
// "Achievement unlocked: Toaster erfolgreich gehackt!"
//
// Ansonsten:
//
// "ACCESS DENIED!"
// "Der Toaster hat deine IP-Adresse ausgelacht."






// ============================================================
// Aufgabe 6 – Bin ich jetzt ein Elite-Hacker? (4 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hacker eine Methode namens
// istEliteHacker().
//
// Die Methode besitzt keine Parameter.
//
// Ein Hacker ist ein Elite-Hacker, wenn:
//
// - Sein Skill-Level mindestens 50 beträgt.
// - Er mindestens 10 Bitcoins besitzt.
// - Er mehr als 0 Energiepunkte besitzt.
//
// Sind alle Bedingungen erfüllt, soll true zurückgegeben
// werden, ansonsten false.
//
// Prüft in der Main beide Hacker.
//
// Bei true:
//
// "Achievement unlocked: Elite-Hacker!"
//
// Bei false:
//
// "Du bist aktuell nur ein Script-Kiddie."
//
// Gebt anschließend den Status aller Objekte aus.
//
// Gebt zum Abschluss folgende Nachricht aus:
//
// "BUILD SUCCESSFUL – Mission abgeschlossen!"






// ============================================================
// BONUS – Der Schwarzmarkt für Hacker-Ausrüstung
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Die Hacker besuchen einen geheimen Online-Shop
// namens "Hackazon Prime".
//
// Erstellt in der Klasse Hacker eine Methode namens kaufen().
//
// Die Methode besitzt folgende Parameter:
//
// - gegenstand (String)
// - preis      (int)
//
// Hat der Hacker genügend Bitcoins:
//
// - Wird der Preis vom Bitcoin-Bestand abgezogen.
// - Wird eine Kaufbestätigung ausgegeben.
// - Gibt die Methode true zurück.
//
// Hat der Hacker nicht genügend Bitcoins:
//
// - Bleibt der Bitcoin-Bestand unverändert.
// - Wird eine Fehlermeldung ausgegeben.
// - Gibt die Methode false zurück.
//
// Testet die Methode mit verschiedenen Gegenständen:
//
// - Schwarzer Kapuzenpullover: 5 Bitcoins
// - RGB-Tastatur mit 9000 Farben: 10 Bitcoins
// - Gaming-Toaster: 15 Bitcoins
// - Internet Explorer 6 Premium: 20 Bitcoins
// - Legendärer USB-Stick der Weisheit: 50 Bitcoins
//
// Verwendet die Rückgabewerte in if-else-Abfragen.
//
// Beispielausgabe:
//
// Oma.exe kauft einen schwarzen Kapuzenpullover.
//
// ERROR 402: Nicht genügend Bitcoins.
// Bitte wenden Sie sich an Ihre örtliche Hacker-Bank.
//
// ------------------------------------------------------------
//
// EPILOG:
//
// Oma.exe hat NullCorp besiegt.
// DarkToast hat versehentlich seinen Toaster formatiert.
//
// Das Internet ist wieder frei.
//
// Die Hackergruppe eröffnet eine IT-Beratungsfirma.
//
// Ihre erste Kundenanfrage:
//
// "Haben Sie schon versucht, das Gerät aus- und
//  wieder einzuschalten?"
//
// Achievement unlocked: Hello World Domination.
//
// THE END.
}
