package tag06.uebungen;

public class MethodenZombies {
    /*
 * ============================================================
 *          ZOMBIE-APOKALYPSE – THE WALKING DEADLINE
 * ============================================================
 *
 * Es ist Montagmorgen, 08:00 Uhr.
 *
 * Ein Entwickler hat seinen Code ungeprüft auf den
 * Produktionsserver geladen. Seitdem verwandeln sich
 * Menschen in Zombies.
 *
 * Die letzten Überlebenden haben sich in einem Bunker
 * verschanzt. Leider wurde die Verwaltungssoftware des
 * Bunkers ebenfalls gelöscht.
 *
 * Eure Aufgabe ist es, eine neue Software zu entwickeln,
 * um das Überleben der Menschheit sicherzustellen.
 *
 * Kein Druck. Es geht nur um das Ende der Welt.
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
 * Erstellt ein neues Package namens "zombieapokalypse".
 *
 * Alle Klassen müssen selbstständig erstellt werden.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 */


// ============================================================
// Aufgabe 1 – Charaktererstellung (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Bunker
// - Ueberlebender
// - Zombie
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Ueberlebender soll folgende Attribute besitzen:
//
// - name       (String)
// - alter      (int)
// - gesundheit (int)
// - energie    (int)
//
// Die Klasse Zombie soll folgende Attribute besitzen:
//
// - name          (String)
// - gehirnHunger  (int)
// - gefaehrlich   (boolean)
//
// Erstellt für beide Klassen jeweils einen Konstruktor.
//
// Beim Überlebenden sollen Name und Alter übergeben werden.
// Beim Zombie sollen Name und Gefährlichkeit übergeben werden.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// Ueberlebender:
// - gesundheit: 100
// - energie: 100
//
// Zombie:
// - gehirnHunger: 50
//
// Erstellt in der Main folgende Objekte:
//
// Überlebender: Kevin, 28 Jahre alt
// Zombie: Günther, gefährlich
// Zombie: Herbert, nicht gefährlich






// ============================================================
// Aufgabe 2 – Willkommen im Bunker (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Bunker eine Klassenmethode
// namens alarmAusloesen().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "!!! ZOMBIE-ALARM !!!"
// "Die Menschheit befindet sich im Debug-Modus."
// "Bitte Ruhe bewahren und Kaffee rationieren."
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Bunker zu erstellen.
//
// Erstellt anschließend in Ueberlebender und Zombie
// jeweils eine Objektmethode namens vorstellen().
//
// Beispielausgaben:
//
// "Ich bin Kevin, 28 Jahre alt und noch nicht infiziert!"
// "Ich bin Günther. BRAAAAIN.exe wurde gestartet!"
//
// Ruft die Methoden aller drei Objekte in der Main auf.






// ============================================================
// Aufgabe 3 – Zombie mit Heißhunger (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Zombie eine Methode namens fressen().
//
// Die Methode soll folgende Parameter besitzen:
//
// - futter (String)
// - menge  (int)
//
// Die Methode besitzt keinen Rückgabewert.
//
// Der Gehirnhunger des Zombies soll um die übergebene
// Menge reduziert werden.
//
// Der Gehirnhunger darf niemals unter 0 sinken.
//
// Gebt aus, was der Zombie frisst und wie hoch sein
// aktueller Gehirnhunger ist.
//
// Beispielaufruf:
//
// zombie.fressen("Das Gehirn eines Java-Entwicklers", 10);
//
// Beispielausgabe:
//
// Günther frisst das Gehirn eines Java-Entwicklers.
// Aktueller Gehirnhunger: 40
//
// Füttert Günther mit drei verschiedenen Lebensmitteln.
//
// Mögliche Lebensmittel:
//
// - Gehirn eines Praktikanten
// - Gehirn eines Projektmanagers
// - Veganes Ersatzgehirn
//
// Überprüft, ob sich das Attribut tatsächlich verändert
// und der Gehirnhunger niemals negativ wird.






// ============================================================
// Aufgabe 4 – Flucht vor den Zombies (8 Minuten)
// ============================================================
//
// Erstellt in der Klasse Ueberlebender eine Methode
// namens wegrennen().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Bei jedem Wegrennen verliert der Überlebende
// 20 Energiepunkte.
//
// Hat der Überlebende mindestens 20 Energiepunkte,
// soll er wegrennen und entsprechend Energie verlieren.
//
// Beispielausgabe:
//
// "Kevin rennt um sein Leben!"
//
// Hat der Überlebende weniger als 20 Energiepunkte,
// erscheint stattdessen:
//
// "ERROR 503: Kevin ist nicht mehr verfügbar."
//
// Die Energie darf niemals negativ werden.
//
// Lasst Kevin in der Main mithilfe einer Schleife
// insgesamt 7-mal wegrennen.
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens kaffeeTrinken().
//
// Die Methode soll die Anzahl der Tassen als int-Parameter
// entgegennehmen.
//
// Pro Tasse Kaffee erhält der Überlebende 15 Energiepunkte.
//
// Die Energie darf maximal 100 betragen.
//
// Die Methode soll die aktuelle Energie nach dem
// Kaffeetrinken als int zurückgeben.
//
// Ruft die Methode in der Main auf und speichert
// den Rückgabewert in einer Variable.
//
// Gebt anschließend die neue Energie aus.
//
// Beispiel bei vorher 0 Energiepunkten:
//
// Kevin installiert das Koffein-Update ...
// Energie nach dem Update: 45
//
// Achtung:
// Die Methode soll sowohl das Attribut verändern
// als auch einen Wert zurückgeben!






// ============================================================
// Aufgabe 5 – Ist Kevin noch zu retten? (8 Minuten)
// ============================================================
//
// Erstellt in der Klasse Ueberlebender eine Methode
// namens schadenErhalten().
//
// Die Methode soll folgende Parameter besitzen:
//
// - ursache (String)
// - schaden (int)
//
// Die Methode besitzt keinen Rückgabewert.
//
// Die Gesundheit des Überlebenden wird um den
// übergebenen Schaden reduziert.
//
// Die Gesundheit darf niemals unter 0 sinken.
//
// Beispielaufruf:
//
// kevin.schadenErhalten("Auf einen LEGO-Stein getreten", 30);
//
// Beispielausgabe:
//
// Kevin erhält 30 Schaden.
// Ursache: Auf einen LEGO-Stein getreten
// Gesundheit: 70
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens istAmLeben().
//
// Die Methode besitzt keine Parameter.
//
// Sie soll einen boolean-Rückgabewert besitzen.
//
// Hat der Überlebende mehr als 0 Gesundheitspunkte,
// soll true zurückgegeben werden.
//
// Ansonsten soll false zurückgegeben werden.
//
// Die Methode soll keine Attribute verändern.
//
// Testet die Methode in der Main mithilfe von if-else.
//
// Bei true:
//
// "Kevin lebt! Die Menschheit hat noch Hoffnung."
//
// Bei false:
//
// "GAME OVER: Kevin ist jetzt Teil der Konkurrenz."
//
// Testet beide möglichen Rückgabewerte, indem Kevin
// weiteren Schaden erhält.






// ============================================================
// Aufgabe 6 – Der finale Systemcheck (4 Minuten)
// ============================================================
//
// Erstellt in Ueberlebender und Zombie jeweils eine
// Methode namens statusAnzeigen().
//
// Die Methode besitzt weder Parameter noch einen
// Rückgabewert.
//
// Die Methode soll alle aktuellen Attribute des
// jeweiligen Objekts ausgeben.
//
// Beispiel:
//
// ===== ÜBERLEBENDER =====
// Name: Kevin
// Alter: 28
// Gesundheit: 70
// Energie: 45
//
// ===== ZOMBIE =====
// Name: Günther
// Gehirnhunger: 20
// Gefährlich: true
//
// Ruft die Methode für alle erstellten Objekte auf.
//
// Überprüft, ob sich die Attribute korrekt verändert haben.
//
// Gebt zum Abschluss folgende Nachricht aus:
//
// "BUILD SUCCESSFUL – Apokalypse erfolgreich kompiliert!"






// ============================================================
// BONUS – Der Zombie entwickelt Intelligenz
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Günther hat versehentlich das Gehirn eines
// Senior-Java-Entwicklers gefressen.
//
// Er beginnt plötzlich, selbst zu programmieren.
//
// Erweitert die Klasse Zombie um ein weiteres Attribut:
//
// - intelligenz (int) mit dem Startwert 0
//
// Erstellt eine Methode namens javaLernen().
//
// Die Methode besitzt keine Parameter.
//
// Bei jedem Aufruf steigt die Intelligenz um 20 Punkte.
//
// Die Methode gibt die aktuelle Intelligenz als int zurück.
//
// Verwendet in der Main eine while-Schleife und den
// Rückgabewert der Methode, um Günther so lange lernen
// zu lassen, bis er 100 Intelligenzpunkte erreicht.
//
// Beispielausgabe:
//
// Intelligenz: 20 % – Günther entdeckt System.out.println.
// Intelligenz: 40 % – Günther versteht Schleifen.
// Intelligenz: 60 % – Günther versteht Methoden.
// Intelligenz: 80 % – Günther versteht Objekte.
// Intelligenz: 100 % – Günther wird Senior Developer.
//
// SYSTEMWARNUNG:
//
// Günther hat die Menschheit übernommen.
//
// - Gehirne sind jetzt eine REST-API.
// - Menschen werden als deprecated markiert.
// - Die Zombie-Apokalypse läuft jetzt in der Cloud.
// - Kevin muss ab Montag ins Daily Scrum.
//
// Achievement unlocked:
// "From Zombie to Senior Developer"
//
// GAME OVER.
}
