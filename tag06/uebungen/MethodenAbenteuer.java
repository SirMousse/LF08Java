package tag06.uebungen;

public class MethodenAbenteuer {
    /*
 * ============================================================
 *          QUEST FOR THE LOST SEMICOLON
 *             Das Abenteuer der Java-Helden
 * ============================================================
 *
 * Im Königreich Javania herrscht Chaos!
 *
 * Der böse Magier Nullpointer hat das legendäre Semikolon
 * gestohlen. Seitdem lässt sich nichts mehr kompilieren.
 *
 * Zwei mutige Abenteurer machen sich auf den Weg, um das
 * Königreich zu retten. Auf ihrer Reise müssen sie Monster
 * besiegen, Schätze sammeln und dubiose Heiltränke trinken.
 *
 * Ob sie überleben, hängt von euren Programmierkünsten ab.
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
 * Erstellt ein neues Package namens "abenteuer".
 *
 * Erstellt alle benötigten Klassen selbstständig.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 */


// ============================================================
// Aufgabe 1 – Charaktererstellung (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Abenteuer
// - Held
// - Monster
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Held besitzt folgende Attribute:
//
// - name     (String)
// - beruf    (String)
// - leben    (int)
// - gold     (int)
// - erfahrung (int)
//
// Die Klasse Monster besitzt folgende Attribute:
//
// - name      (String)
// - leben     (int)
// - belohnung (int)
//
// Erstellt für beide Klassen jeweils einen Konstruktor.
//
// Beim Helden werden Name und Beruf übergeben.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// - leben: 100
// - gold: 0
// - erfahrung: 0
//
// Beim Monster werden alle Attribute übergeben.
//
// Erstellt in der Main folgende Objekte:
//
// Held: Kevin, Krieger
// Held: Gandalf, Fachinformatiker
//
// Monster: Schleim, 30 Leben, 20 Gold
// Monster: Drache, 100 Leben, 100 Gold






// ============================================================
// Aufgabe 2 – Das Abenteuer beginnt (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Abenteuer eine Klassenmethode
// namens starten().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "Willkommen im Königreich Javania!"
// "Schwierigkeitsgrad: Java-Anfänger"
// "Empfohlene Ausrüstung: Kaffee und Geduld."
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Abenteuer zu erstellen.
//
// Erstellt anschließend in Held und Monster jeweils
// eine Objektmethode namens vorstellen().
//
// Die Methode soll alle Attribute des jeweiligen
// Objekts ausgeben.
//
// Ruft die Methode für alle vier Objekte auf.






// ============================================================
// Aufgabe 3 – Die Gefahren des Abenteurerlebens (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Held eine Methode namens
// schadenErhalten().
//
// Die Methode besitzt folgende Parameter:
//
// - ursache (String)
// - schaden (int)
//
// Die Methode besitzt keinen Rückgabewert.
//
// Das Leben des Helden wird um den übergebenen
// Schadenswert reduziert.
//
// Das Leben darf niemals unter 0 sinken.
//
// Beispielaufruf:
//
// kevin.schadenErhalten("Auf eine Bananenschale getreten", 20);
//
// Beispielausgabe:
//
// Kevin erhält 20 Schaden.
// Ursache: Auf eine Bananenschale getreten
// Verbleibendes Leben: 80
//
// Lasst eure Helden unterschiedliche Abenteuer erleben.
//
// Mögliche Schadensursachen:
//
// - Von einem Goblin beleidigt
// - Auf einen LEGO-Stein getreten
// - Einen Windows-98-PC gestartet
// - Eine NullPointerException persönlich getroffen
//
// Überprüft, ob sich das Leben der Helden unabhängig
// voneinander verändert.






// ============================================================
// Aufgabe 4 – Dubiose Heiltränke (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Held eine Methode namens
// heiltrankTrinken().
//
// Die Methode besitzt folgende Parameter:
//
// - trank (String)
// - heilung (int)
//
// Das Leben des Helden wird um den Heilwert erhöht.
//
// Das Leben darf maximal 100 betragen.
//
// Die Methode soll das aktuelle Leben nach dem Trinken
// zurückgeben.
//
// Beispielaufruf:
//
// kevin.heiltrankTrinken("Magischer Kaffee", 30);
//
// Beispielausgabe:
//
// Kevin trinkt Magischer Kaffee.
// Nebenwirkungen: Plötzliche Lust auf Java.
//
// Speichert den Rückgabewert in der Main in einer Variable
// und gebt ihn anschließend aus.
//
// Testet die Methode mit verschiedenen Heiltränken.
//
// Mögliche Heiltränke:
//
// - Magischer Kaffee
// - Red Bull der Unsterblichkeit
// - Omas mysteriöse Suppe
// - Flüssiges WLAN
//
// Achtung:
// Die Methode soll gleichzeitig ein Attribut verändern
// und einen Wert zurückgeben!






// ============================================================
// Aufgabe 5 – Der Kampf gegen die Monster (9 Minuten)
// ============================================================
//
// Erstellt in der Klasse Monster eine Methode namens
// trefferErhalten().
//
// Die Methode besitzt einen int-Parameter namens schaden.
//
// Das Leben des Monsters wird um den Schaden reduziert.
//
// Das Leben darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielausgabe:
//
// Drache erhält 25 Schaden.
// Verbleibendes Leben: 75
//
// ------------------------------------------------------------
//
// Erstellt anschließend in der Klasse Monster eine
// Methode namens istBesiegt().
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
// Erstellt in der Klasse Held eine Methode namens
// belohnungErhalten().
//
// Die Methode besitzt folgende Parameter:
//
// - goldMenge (int)
// - erfahrungspunkte (int)
//
// Die übergebenen Werte werden zu den entsprechenden
// Attributen des Helden addiert.
//
// Die Methode gibt den aktuellen Goldbestand zurück.
//
// ------------------------------------------------------------
//
// Simuliert nun in der Main einen Kampf gegen den Drachen.
//
// Verwendet eine Schleife, um dem Drachen insgesamt
// viermal 25 Schaden zuzufügen.
//
// Prüft anschließend mithilfe von istBesiegt() und
// einer if-else-Abfrage, ob der Drache besiegt wurde.
//
// Wenn der Drache besiegt wurde:
//
// - Erhält Kevin die Goldbelohnung des Drachen.
// - Erhält Kevin 50 Erfahrungspunkte.
// - Wird Kevins aktueller Goldbestand ausgegeben.
//
// Beispielausgabe:
//
// "Achievement unlocked: Drache erfolgreich deinstalliert!"
//
// Wenn der Drache nicht besiegt wurde:
//
// "Der Drache hat das Problem an den Support weitergeleitet."






// ============================================================
// Aufgabe 6 – Der legendäre Schatz (4 Minuten)
// ============================================================
//
// Erstellt in der Klasse Held eine Methode namens
// istLegendaer().
//
// Die Methode besitzt keine Parameter.
//
// Ein Held ist legendär, wenn:
//
// - Er mindestens 100 Gold besitzt.
// - Er mindestens 50 Erfahrungspunkte besitzt.
// - Er mehr als 0 Lebenspunkte besitzt.
//
// Sind alle Bedingungen erfüllt, soll true zurückgegeben
// werden, ansonsten false.
//
// Prüft in der Main, ob Kevin und Gandalf legendär sind.
//
// Gebt anschließend den aktuellen Status beider Helden aus.
//
// Beispiel:
//
// ===== CHARAKTERSTATUS =====
// Name: Kevin
// Beruf: Krieger
// Leben: 100
// Gold: 100
// Erfahrung: 50
//
// Kevin ist ein legendärer Held!
//
// Gandalf muss leider noch die Probezeit bestehen.
//
// Gebt zum Abschluss folgende Nachricht aus:
//
// "BUILD SUCCESSFUL – Das Königreich wurde gerettet!"






// ============================================================
// BONUS – Der mysteriöse Händler (freiwillig)
// ============================================================
//
// Am Ende des Abenteuers treffen die Helden auf einen
// mysteriösen Händler namens Amazonius Prime.
//
// Er verkauft völlig überteuerte Ausrüstung.
//
// Erweitert die Klasse Held um eine Methode namens kaufen().
//
// Die Methode besitzt folgende Parameter:
//
// - gegenstand (String)
// - preis (int)
//
// Hat der Held genügend Gold:
//
// - Wird der Preis vom Goldbestand abgezogen.
// - Wird eine Kaufbestätigung ausgegeben.
// - Gibt die Methode true zurück.
//
// Hat der Held nicht genügend Gold:
//
// - Bleibt der Goldbestand unverändert.
// - Wird eine Fehlermeldung ausgegeben.
// - Gibt die Methode false zurück.
//
// Testet die Methode mit folgenden Gegenständen:
//
// - Schwert der Rechtschreibprüfung: 30 Gold
// - Helm mit integriertem WLAN: 20 Gold
// - Magische RGB-Rüstung: 40 Gold
// - Legendäres Semikolon: 10 Gold
// - Premium-Drachenversicherung: 999 Gold
//
// Verwendet den Rückgabewert in einer if-else-Abfrage.
//
// Beispielausgabe:
//
// Kevin kauft das legendäre Semikolon.
//
// ERROR 402: Nicht genügend Gold.
// Möchten Sie einen Kredit bei der Goblin-Bank aufnehmen?
//
// Das legendäre Semikolon wurde endlich gefunden.
//
// Der böse Magier Nullpointer wurde besiegt.
// Das Königreich kann wieder kompilieren.
//
// Gandalf eröffnet eine IT-Beratung.
// Kevin wird Scrum Master.
// Der Drache arbeitet jetzt im technischen Support.
//
// Achievement unlocked: Java-Abenteuer abgeschlossen!
//
// THE END.
}
