package tag06.uebungen;

public class MethodenTierheim {
    /*
 * ============================================================
 *           TIERHEIM 404 – HAUSTIER NOT FOUND
 * ============================================================
 *
 * Willkommen im Tierheim 404!
 *
 * Die bisherige Tierheim-Software wurde versehentlich von
 * einer Katze gelöscht, die über die Tastatur gelaufen ist.
 *
 * Der Hund Mousse hat einen unstillbaren Hunger auf Käse.
 * Die Katze Günther plant die Übernahme der Weltherrschaft.
 * Und die Tierheimleitung hat keine Ahnung von Informatik.
 *
 * Eure Aufgabe ist es, eine neue Tierheim-Software zu entwickeln.
 *
 * Bearbeitungszeit: ca. 40 Minuten
 *
 * Lernziele:
 * - Klassen und Objekte
 * - Attribute und Konstruktoren
 * - Klassenmethoden und Objektmethoden
 * - Parameter und Argumente
 * - Methoden mit und ohne Rückgabewert
 * - Veränderung von Attributen durch Methoden
 * - Bedingungen und Schleifen
 *
 * Erstellt ein neues Package namens "tierheim404".
 *
 * Erstellt alle benötigten Klassen selbstständig.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 */


// ============================================================
// Aufgabe 1 – Das Grundgerüst (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Tierheim
// - Hund
// - Katze
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Hund soll folgende Attribute besitzen:
//
// - name    (String)
// - alter   (int)
// - hunger  (int)
// - energie (int)
//
// Die Klasse Katze soll folgende Attribute besitzen:
//
// - name  (String)
// - alter (int)
// - laune (int)
//
// Erstellt für Hund und Katze jeweils einen Konstruktor,
// der den Namen und das Alter entgegennimmt.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// Hund:
// - hunger: 50
// - energie: 100
//
// Katze:
// - laune: 30
//
// Erstellt in der Main folgende zwei Objekte:
//
// Hund: Mousse, 6 Jahre alt
// Katze: Günther, 1 Jahr alt






// ============================================================
// Aufgabe 2 – Das Tierheim öffnet (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Tierheim eine Klassenmethode
// namens oeffnen().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "Willkommen im Tierheim 404!"
// "Öffnungszeiten: 08:00 - 18:00 Uhr"
// "Betreten auf eigene Gefahr. Die Katzen haben das Sagen."
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Tierheim zu erstellen.
//
// Erstellt anschließend in Hund und Katze jeweils eine
// Objektmethode namens vorstellen().
//
// Die Tiere sollen sich mit Namen und Alter vorstellen.
//
// Beispiel:
// "Ich bin Mousse und bin 6 Jahre alt!"
//
// Ruft beide Objektmethoden in der Main auf.






// ============================================================
// Aufgabe 3 – Der Käsevernichter (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hund eine Methode namens fressen().
//
// Die Methode soll folgende Parameter besitzen:
//
// - futter (String)
// - menge  (int)
//
// Die Methode hat keinen Rückgabewert.
//
// Bei jedem Aufruf soll der Hunger des Hundes um die
// übergebene Menge reduziert werden.
//
// Der Hunger darf niemals unter 0 sinken.
//
// Gebt aus, was der Hund frisst und wie hoch sein Hunger
// nach dem Fressen ist.
//
// Beispielaufruf:
//
// hund.fressen("Käse", 20);
//
// Beispielausgabe:
//
// Mousse frisst Käse.
// Aktueller Hunger: 30
//
// Füttert den Hund in der Main mit drei verschiedenen
// Lebensmitteln und unterschiedlichen Mengen.
//
// Überprüft, ob sich das Attribut hunger tatsächlich verändert
// und niemals negativ wird.






// ============================================================
// Aufgabe 4 – Hund.exe reagiert nicht mehr (8 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hund eine Methode namens bellen().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Bei jedem Bellen verliert der Hund 20 Energiepunkte.
//
// Hat der Hund mindestens 20 Energiepunkte, soll er bellen
// und entsprechend Energie verlieren.
//
// Hat der Hund weniger als 20 Energiepunkte, erscheint:
//
// "ERROR 503: Hund vorübergehend nicht verfügbar."
//
// Lasst den Hund in der Main mithilfe einer Schleife
// insgesamt 7-mal bellen.
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine weitere Methode namens schlafen().
//
// Die Methode soll die Anzahl der Stunden als int-Parameter
// entgegennehmen.
//
// Pro geschlafener Stunde erhält der Hund 15 Energiepunkte.
//
// Die Energie darf maximal 100 betragen.
//
// Die Methode soll die aktuelle Energie nach dem Schlafen
// als int-Rückgabewert zurückgeben.
//
// Ruft die Methode in der Main auf und speichert den
// Rückgabewert in einer Variable.
//
// Gebt anschließend die neue Energie aus.
//
// Beispiel bei vorher 0 Energiepunkten:
//
// Mousse startet den Energiesparmodus ...
// Energie nach dem Schlafen: 45






// ============================================================
// Aufgabe 5 – Günther, der Endgegner (8 Minuten)
// ============================================================
//
// Erstellt in der Klasse Katze eine Methode namens spielen().
//
// Die Methode soll zwei Parameter besitzen:
//
// - spielzeug (String)
// - minuten   (int)
//
// Pro gespielter Minute steigt die Laune um 2 Punkte.
//
// Die Laune darf maximal 100 betragen.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielaufruf:
//
// katze.spielen("Laserpointer", 15);
//
// Beispielausgabe:
//
// Günther jagt Laserpointer.
// Aktuelle Laune: 60
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens istFreundlich().
//
// Die Methode besitzt keine Parameter.
//
// Sie soll einen boolean-Rückgabewert besitzen.
//
// Beträgt die Laune mindestens 70, soll true zurückgegeben
// werden, ansonsten false.
//
// Diese Methode soll keine Attribute verändern.
//
// Prüft in der Main mithilfe einer if-else-Abfrage,
// ob Günther freundlich ist.
//
// Bei true:
//
// "Achievement unlocked: Katze akzeptiert deine Existenz!"
//
// Bei false:
//
// "WARNUNG: Günther plant deinen Untergang!"
//
// Spielt anschließend mit der Katze und überprüft erneut,
// ob sie mittlerweile freundlich ist.






// ============================================================
// Aufgabe 6 – Der finale Systemcheck (4 Minuten)
// ============================================================
//
// Erstellt in Hund und Katze jeweils eine Methode
// namens statusAnzeigen().
//
// Die Methode soll alle aktuellen Attribute des jeweiligen
// Objekts ausgeben.
//
// Die Methode besitzt weder Parameter noch einen Rückgabewert.
//
// Ruft beide Methoden am Ende der Main auf.
//
// Beispielausgabe:
//
// ===== HUND =====
// Name: Mousse
// Alter: 6
// Hunger: 0
// Energie: 45
//
// ===== KATZE =====
// Name: Günther
// Alter: 1
// Laune: 80
//
// Überprüft, ob alle Methoden funktionieren und die
// Attribute korrekt verändert wurden.
//
// Gebt zum Abschluss folgende Nachricht aus:
//
// "BUILD SUCCESSFUL – Tierheim vorerst gerettet!"






// ============================================================
// BONUS – Die Weltherrschaft von Günther
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Erweitert die Klasse Katze um ein neues Attribut:
//
// - weltherrschaft (int) mit dem Startwert 0
//
// Erstellt eine Methode namens weltherrschaftPlanen().
//
// Bei jedem Aufruf steigen die Weltherrschaftspunkte um 20.
//
// Die Methode soll die aktuellen Weltherrschaftspunkte
// als int zurückgeben.
//
// Verwendet in der Main eine while-Schleife und den
// Rückgabewert der Methode, um Günther so lange planen
// zu lassen, bis er 100 Punkte erreicht.
//
// Beispielausgabe:
//
// Weltherrschaft: 20 %
// Weltherrschaft: 40 %
// Weltherrschaft: 60 %
// Weltherrschaft: 80 %
// Weltherrschaft: 100 %
//
// SYSTEMWARNUNG:
// Günther hat die Weltherrschaft übernommen.
//
// - Java wurde durch Miau++ ersetzt.
// - Mäuse sind keine Eingabegeräte mehr.
// - Stack Overflow heißt jetzt Cat Overflow.
// - Jeder Mensch muss Thunfischsteuer bezahlen.
//
// GAME OVER.
}
