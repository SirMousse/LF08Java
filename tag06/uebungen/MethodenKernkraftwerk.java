package tag06.uebungen;

public class MethodenKernkraftwerk {
    /*
 * ============================================================
 *          ATOMKRAFTWERK NEKO – NUCLEAR NULL POINTER
 * ============================================================
 *
 * Willkommen im fiktiven japanischen Kernkraftwerk Neko!
 *
 * Es ist Montagmorgen. Die Kaffeemaschine ist kaputt,
 * der Direktor hat sein Passwort vergessen und eine Katze
 * wurde versehentlich zur IT-Abteilungsleiterin befördert.
 *
 * Die bisherige Verwaltungssoftware funktioniert nicht mehr,
 * weil jemand sämtliche Methoden in die Main geschrieben hat.
 *
 * Eure Aufgabe ist es, eine neue, stark vereinfachte
 * Kraftwerkssimulation in Java zu entwickeln.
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
 * Erstellt ein neues Package namens "neko".
 *
 * Erstellt alle Klassen selbstständig und schreibt euren
 * Code in die jeweils passende Java-Datei.
 *
 * Sämtliche Werte sind frei erfundene Spielwerte und
 * haben nichts mit einem echten Kernkraftwerk zu tun.
 */


// ============================================================
// Aufgabe 1 – Das Kraftwerk entsteht (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Kraftwerk
// - Reaktor
// - Mitarbeiter
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Reaktor soll folgende Attribute besitzen:
//
// - name          (String)
// - energiepunkte (int)
// - aktiv         (boolean)
//
// Die Klasse Mitarbeiter soll folgende Attribute besitzen:
//
// - name          (String)
// - beruf         (String)
// - motivation    (int)
// - kaffeetassen  (int)
//
// Erstellt für Reaktor und Mitarbeiter jeweils einen
// Konstruktor.
//
// Beim Reaktor soll der Name übergeben werden.
// Beim Mitarbeiter sollen Name und Beruf übergeben werden.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// Reaktor:
// - energiepunkte: 0
// - aktiv: false
//
// Mitarbeiter:
// - motivation: 50
// - kaffeetassen: 0
//
// Erstellt in der Main folgende Objekte:
//
// Reaktor: Godzilla-01
// Reaktor: Pikachu-02
// Mitarbeiter: Kenji, Ingenieur
// Mitarbeiter: Yuki, Softwareentwicklerin






// ============================================================
// Aufgabe 2 – Willkommen im Kraftwerk (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Kraftwerk eine Klassenmethode
// namens begruessung().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "Willkommen im Kernkraftwerk Neko!"
// "Seit 0 Tagen ohne Softwarefehler."
// "Die IT-Abteilung übernimmt keine Verantwortung."
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Kraftwerk zu erstellen.
//
// Erstellt anschließend in Reaktor und Mitarbeiter jeweils
// eine Objektmethode namens statusAnzeigen().
//
// Die Methode soll alle Attribute des jeweiligen Objekts
// ausgeben.
//
// Testet die Methoden für alle erstellten Objekte.






// ============================================================
// Aufgabe 3 – Reaktor.exe wurde gestartet (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Reaktor eine Methode namens starten().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Das Attribut aktiv soll auf true gesetzt werden.
//
// Ist der Reaktor bereits aktiv, soll stattdessen folgende
// Nachricht erscheinen:
//
// "ERROR 409: Reaktor läuft bereits, du Praktikant!"
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens energieSammeln().
//
// Die Methode besitzt einen int-Parameter namens punkte.
//
// Wenn der Reaktor aktiv ist, werden die übergebenen Punkte
// zum Attribut energiepunkte addiert.
//
// Ist der Reaktor nicht aktiv, bleiben die Punkte unverändert.
//
// Die Methode soll die aktuellen Energiepunkte als int
// zurückgeben.
//
// Beispielaufruf:
//
// int punkte = reaktor.energieSammeln(20);
//
// Testet die Methode vor und nach dem Starten des Reaktors.
// Gebt die Rückgabewerte in der Main aus.

// ============================================================
// Aufgabe 4 – Koffeinbetriebene Mitarbeiter (8 Minuten)
// ============================================================
//
// Erstellt in der Klasse Mitarbeiter eine Methode
// namens arbeiten().
//
// Die Methode besitzt folgende Parameter:
//
// - taetigkeit (String)
// - stunden    (int)
//
// Pro Arbeitsstunde sinkt die Motivation um 10 Punkte.
//
// Die Motivation darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielaufruf:
//
// kenji.arbeiten("Excel-Tabelle reparieren", 3);
//
// Beispielausgabe:
//
// Kenji arbeitet 3 Stunden an: Excel-Tabelle reparieren
// Verbleibende Motivation: 20
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens kaffeeTrinken().
//
// Die Methode besitzt einen int-Parameter namens tassen.
//
// Pro Tasse Kaffee steigt die Motivation um 15 Punkte.
//
// Die Motivation darf maximal 100 betragen.
//
// Außerdem soll das Attribut kaffeetassen entsprechend
// erhöht werden.
//
// Die Methode gibt die aktuelle Motivation als int zurück.
//
// Beispielausgabe:
//
// Kenji installiert das Koffein-Update ...
// Motivation: 65
//
// Speichert den Rückgabewert in der Main in einer Variable
// und gebt ihn anschließend aus.
//
// Achtung:
// Diese Methode verändert zwei Attribute und besitzt
// gleichzeitig einen Rückgabewert!






// ============================================================
// Aufgabe 5 – Mitarbeiter oder Zombie? (8 Minuten)
// ============================================================
//
// Erstellt in der Klasse Mitarbeiter eine Methode
// namens istMotiviert().
//
// Die Methode besitzt keine Parameter.
//
// Beträgt die Motivation mindestens 50 Punkte,
// soll true zurückgegeben werden.
//
// Ansonsten soll false zurückgegeben werden.
//
// Die Methode soll keine Attribute verändern.
//
// Prüft in der Main mithilfe einer if-else-Abfrage,
// ob Kenji noch motiviert ist.
//
// Bei true:
//
// "Kenji ist bereit für weitere Meetings."
//
// Bei false:
//
// "ERROR 503: Mitarbeiter emotional nicht verfügbar."
//
// Lasst Kenji mithilfe einer Schleife fünfmal jeweils
// eine Stunde arbeiten.
//
// Mögliche Tätigkeiten:
//
// - Drucker anschreien
// - Windows-Updates installieren
// - Das Passwort auf einem Post-it suchen
// - Die Katze aus dem Serverraum holen
//
// Prüft anschließend erneut seine Motivation.
//
// Gebt ihm Kaffee und überprüft, ob sich der
// Rückgabewert von istMotiviert() verändert.






// ============================================================
// Aufgabe 6 – Feierabend in Japan (4 Minuten)
// ============================================================
//
// Erstellt in der Klasse Reaktor eine Methode
// namens simulationBeenden().
//
// Die Methode setzt das Attribut aktiv auf false.
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Beendet in der Main beide Reaktorsimulationen.
//
// Gebt anschließend den Status aller Objekte aus.
//
// Berechnet außerdem die Summe der gesammelten Energiepunkte
// beider Reaktorobjekte.
//
// Verwendet hierfür die Rückgabewerte von energieSammeln()
// mit dem Argument 0.
//
// Beispielausgabe:
//
// ===== TAGESBERICHT =====
// Gesammelte Energiepunkte: 120
// Kenjis Motivation: 65
// Yuki hat den ganzen Tag programmiert.
// Die Katze wurde zur Geschäftsführerin befördert.
//
// Überprüft, ob sich die Attribute der einzelnen Objekte
// unabhängig voneinander verändert haben.
//
// Gebt zum Abschluss folgende Nachricht aus:
//
// "BUILD SUCCESSFUL – Sayonara, Feierabend!"






// ============================================================
// BONUS – Godzilla erscheint zum Vorstellungsgespräch
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Godzilla möchte nicht länger Tokio zerstören.
// Stattdessen bewirbt er sich in der IT-Abteilung.
//
// Erstellt eine weitere Klasse namens Godzilla.
//
// Attribute:
//
// - name           (String)
// - groesse        (int)
// - zerstoerungswut (int)
//
// Erstellt einen passenden Konstruktor.
//
// Die Zerstoerungswut besitzt den Startwert 100.
//
// Erstellt eine Methode namens ramenEssen().
//
// Die Methode soll die Anzahl der Portionen als
// int-Parameter entgegennehmen.
//
// Pro Portion Ramen sinkt die Zerstoerungswut um 20 Punkte.
//
// Die Zerstoerungswut darf niemals negativ werden.
//
// Die Methode gibt die aktuelle Zerstoerungswut zurück.
//
// Erstellt anschließend eine Methode namens istFriedlich().
//
// Die Methode gibt true zurück, wenn die Zerstoerungswut
// bei 0 liegt, ansonsten false.
//
// Erstellt in der Main ein Godzilla-Objekt.
//
// Verwendet eine while-Schleife und istFriedlich(),
// um Godzilla so lange Ramen essen zu lassen,
// bis er friedlich ist.
//
// Beispielausgabe:
//
// Godzilla isst Ramen.
// Zerstoerungswut: 80
// Zerstoerungswut: 60
// Zerstoerungswut: 40
// Zerstoerungswut: 20
// Zerstoerungswut: 0
//
// Achievement unlocked: Godzilla erfolgreich besänftigt!
//
// Godzilla wird als Junior Java Developer eingestellt.
//
// Seine Qualifikationen:
//
// - Kann problemlos große Datenmengen vernichten.
// - Hat Erfahrung mit Legacy-Systemen.
// - Benötigt lediglich 400 Portionen Ramen pro Woche.
// - Ist weniger gefährlich als ein ungeprüfter Git-Push.
//
// BUILD SUCCESSFUL
//
// 日本へようこそ – Willkommen in Japan!
}
