package tag06.uebungen;

public class MethodenZelda {
    /*
 * ============================================================
 *       THE LEGEND OF ZELDA – BREATH OF THE BUG
 * ============================================================
 *
 * Hyrule befindet sich erneut in großer Gefahr!
 *
 * Ganondorf hat den Quellcode des Königreichs gelöscht.
 * Link hat sein Master-Schwert vergessen und Zelda wartet
 * seit drei Stunden darauf, dass das Programm kompiliert.
 *
 * Die einzige Hoffnung für Hyrule seid ihr!
 *
 * Entwickelt eine kleine Java-Simulation, in der Link
 * kämpfen, essen, sich heilen und Gegner besiegen kann.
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
 * Erstellt ein neues Package namens "hyrule".
 *
 * Alle Klassen müssen selbstständig erstellt werden.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 */


// ============================================================
// Aufgabe 1 – Ein neues Abenteuer beginnt (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Hyrule
// - Held
// - Monster
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Held soll folgende Attribute besitzen:
//
// - name       (String)
// - waffe      (String)
// - leben      (int)
// - ausdauer   (int)
// - rubine     (int)
//
// Die Klasse Monster soll folgende Attribute besitzen:
//
// - name       (String)
// - leben      (int)
// - boss       (boolean)
//
// Erstellt für beide Klassen jeweils einen Konstruktor.
//
// Beim Helden sollen Name und Waffe übergeben werden.
// Beim Monster sollen alle drei Attribute übergeben werden.
//
// Die restlichen Attribute des Helden erhalten folgende
// Startwerte:
//
// - leben: 100
// - ausdauer: 100
// - rubine: 0
//
// Erstellt in der Main folgende Objekte:
//
// Held: Link, Master-Schwert
// Monster: Bokblin, 50 Leben, kein Boss
// Monster: Ganondorf, 200 Leben, Boss






// ============================================================
// Aufgabe 2 – Willkommen in Hyrule (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hyrule eine Klassenmethode
// namens spielStarten().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "THE LEGEND OF ZELDA – BREATH OF THE BUG"
// "Ein neues Abenteuer beginnt!"
// "Zelda: Link, bitte rette Hyrule!"
// "Link: ..."
// "Zelda: Sehr konstruktiver Beitrag, danke."
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Hyrule zu erstellen.
//
// Erstellt anschließend in Held und Monster jeweils
// eine Objektmethode namens vorstellen().
//
// Die Methode soll die jeweiligen Attribute ausgeben.
//
// Beispiel:
//
// Name: Link
// Waffe: Master-Schwert
// Leben: 100
// Ausdauer: 100
// Rubine: 0
//
// Ruft die Methode für alle drei Objekte in der Main auf.






// ============================================================
// Aufgabe 3 – Link braucht eine Pause (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Held eine Methode namens angreifen().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Bei jedem Angriff verliert Link 20 Ausdauerpunkte.
//
// Hat Link mindestens 20 Ausdauerpunkte, soll folgende
// Nachricht erscheinen:
//
// "Link greift mit Master-Schwert an! HYAAAH!"
//
// Hat Link weniger als 20 Ausdauerpunkte, erscheint:
//
// "ERROR 503: Link hat keine Ausdauer mehr."
//
// Die Ausdauer darf niemals negativ werden.
//
// Lasst Link in der Main mithilfe einer Schleife
// insgesamt 7-mal angreifen.
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens ausruhen().
//
// Die Methode soll die Anzahl der Minuten als int-Parameter
// entgegennehmen.
//
// Pro Minute erhält der Held 10 Ausdauerpunkte.
//
// Die Ausdauer darf maximal 100 betragen.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Testet die Methode in der Main.






// ============================================================
// Aufgabe 4 – Dubiose Kochkünste (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Held eine Methode namens
// schadenErhalten().
//
// Die Methode besitzt einen int-Parameter namens schaden.
//
// Das Attribut leben wird um den übergebenen Wert reduziert.
//
// Das Leben darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Lasst Link in der Main 60 Schadenspunkte erhalten.
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens essen().
//
// Die Methode soll zwei Parameter besitzen:
//
// - gericht (String)
// - heilung (int)
//
// Das Leben des Helden steigt um den übergebenen Heilwert.
//
// Das Leben darf maximal 100 betragen.
//
// Die Methode soll das aktuelle Leben nach dem Essen
// als int zurückgeben.
//
// Beispielaufruf:
//
// link.essen("Dubioses Essen", 15);
//
// Beispielausgabe:
//
// Link isst Dubioses Essen.
// Das sieht illegal aus, aber es funktioniert.
//
// Ruft die Methode mit verschiedenen Gerichten auf.
//
// Speichert den Rückgabewert mindestens einmal in einer
// Variable und gebt ihn anschließend aus.
//
// Mögliche Gerichte:
//
// - Dubioses Essen
// - Überteuerter Apfel
// - Ganondorfs Frühstück
// - Java-Kaffee mit Hyrule-Kräutern
//
// Achtung:
// Die Methode soll sowohl ein Attribut verändern
// als auch einen Wert zurückgeben!






// ============================================================
// Aufgabe 5 – Der Kampf gegen Ganondorf (9 Minuten)
// ============================================================
//
// Erstellt in der Klasse Monster eine Methode namens
// trefferErhalten().
//
// Die Methode soll einen int-Parameter namens schaden
// entgegennehmen.
//
// Das Leben des Monsters wird um den Schaden reduziert.
//
// Das Leben darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielausgabe:
//
// Ganondorf erhält 50 Schaden.
// Verbleibendes Leben: 150
//
// ------------------------------------------------------------
//
// Erstellt anschließend in der Klasse Monster eine Methode
// namens istBesiegt().
//
// Die Methode besitzt keine Parameter.
//
// Hat das Monster 0 Lebenspunkte, soll true zurückgegeben
// werden, ansonsten false.
//
// Die Methode soll keine Attribute verändern.
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Held eine weitere Methode
// namens rubineSammeln().
//
// Die Methode soll einen int-Parameter entgegennehmen,
// der angibt, wie viele Rubine gesammelt werden.
//
// Die Rubine werden zum bestehenden Attribut addiert.
//
// Die Methode soll die Gesamtanzahl der Rubine zurückgeben.
//
// ------------------------------------------------------------
//
// Simuliert nun in der Main einen kleinen Kampf:
//
// 1. Link greift an.
// 2. Der Bokblin erhält 25 Schaden.
// 3. Prüft mithilfe von istBesiegt(), ob er besiegt wurde.
// 4. Wiederholt den Angriff und die Prüfung.
//
// Ist der Bokblin besiegt, erhält Link 50 Rubine.
//
// Verwendet hierfür eine if-else-Abfrage.
//
// Mögliche Ausgaben:
//
// "Der Bokblin lebt noch und ist leicht genervt."
//
// oder:
//
// "Achievement unlocked: Bokblin erfolgreich deinstalliert!"
// "Belohnung: 50 Rubine"
//
// Gebt anschließend Links aktuellen Rubinbestand aus.






// ============================================================
// Aufgabe 6 – Hyrule wurde gerettet ... fast! (4 Minuten)
// ============================================================
//
// Simuliert in der Main einen kleinen Abenteuertag.
//
// 1. Link ruht sich aus.
// 2. Link isst etwas.
// 3. Link greift Ganondorf an.
// 4. Ganondorf erhält 100 Schaden.
// 5. Prüft, ob Ganondorf besiegt wurde.
// 6. Gebt die aktuellen Attribute aller Objekte aus.
//
// Ist Ganondorf noch nicht besiegt, erscheint:
//
// "Ganondorf: Das war nur meine erste Phase!"
// "Link: ..."
// "Zelda: Oh nein, nicht schon wieder."
//
// Überprüft, ob sich die Attribute der einzelnen Objekte
// unabhängig voneinander verändert haben.
//
// Gebt zum Abschluss folgende Nachricht aus:
//
// "BUILD SUCCESSFUL – Hyrule wurde erfolgreich kompiliert!"






// ============================================================
// BONUS – Das Master-Schwert bekommt ein Softwareupdate
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Das Master-Schwert läuft noch mit Java 8 und benötigt
// dringend ein Update.
//
// Erweitert die Klasse Held um ein weiteres Attribut:
//
// - masterSchwertLevel (int) mit dem Startwert 0
//
// Erstellt eine Methode namens waffeVerbessern().
//
// Die Methode besitzt keine Parameter.
//
// Bei jedem Aufruf kostet das Upgrade 10 Rubine.
//
// Hat der Held genügend Rubine:
//
// - Werden 10 Rubine abgezogen.
// - Steigt das masterSchwertLevel um 1.
//
// Hat der Held nicht genügend Rubine:
//
// - Wird eine Fehlermeldung ausgegeben.
// - Die Attribute bleiben unverändert.
//
// Die Methode gibt das aktuelle masterSchwertLevel zurück.
//
// Verwendet eine Schleife in der Main, um die Waffe
// insgesamt 6-mal zu verbessern.
//
// Testet auch, was passiert, wenn Link keine Rubine mehr hat.
//
// Beispielausgabe:
//
// Master-Schwert Level 1: USB-Anschluss freigeschaltet.
// Master-Schwert Level 2: Bluetooth aktiviert.
// Master-Schwert Level 3: RGB-Beleuchtung installiert.
// Master-Schwert Level 4: WLAN-Verbindung hergestellt.
// Master-Schwert Level 5: Java 25 erfolgreich installiert.
//
// ERROR 402: Nicht genügend Rubine.
//
// Ganondorf wurde durch ein Softwareupdate besiegt.
//
// Zelda: "Danke, Link!"
// Link: "..."
// Zelda: "Wir müssen wirklich an deiner Kommunikation arbeiten."
//
// Achievement unlocked: Full Stack Held von Hyrule.
//
// THE END.
}
