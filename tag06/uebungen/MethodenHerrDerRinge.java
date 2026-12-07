package tag06.uebungen;

public class MethodenHerrDerRinge {
    /*
 * ============================================================
 *       DER HERR DER RINGE – DIE GEFÄHRTEN DES CODES
 * ============================================================
 *
 * Drei Ringe den Elbenkönigen,
 * sieben den Zwergenherrschern,
 * neun den Menschen
 * und eine NullPointerException, sie alle zu knechten.
 *
 * Sauron hat den Einen Ring wiedergefunden und möchte
 * ganz Mittelerde unter seine Kontrolle bringen.
 *
 * Frodo und Sam müssen den Ring zum Schicksalsberg bringen.
 * Gandalf ist währenddessen damit beschäftigt, Java
 * auf seinem magischen Zauberstab zu installieren.
 *
 * Eure Aufgabe ist es, eine kleine objektorientierte
 * Simulation der Reise durch Mittelerde zu entwickeln.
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
 * Erstellt ein neues Package namens "mittelerde".
 *
 * Erstellt alle benötigten Klassen selbstständig.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 */


// ============================================================
// Aufgabe 1 – Die Gefährten versammeln sich (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Mittelerde
// - Hobbit
// - Ork
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Hobbit besitzt folgende Attribute:
//
// - name        (String)
// - alter       (int)
// - leben       (int)
// - ausdauer    (int)
// - ringEinfluss (int)
//
// Die Klasse Ork besitzt folgende Attribute:
//
// - name         (String)
// - leben        (int)
// - angriffskraft (int)
//
// Erstellt für beide Klassen jeweils einen Konstruktor.
//
// Beim Hobbit werden Name und Alter übergeben.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// - leben: 100
// - ausdauer: 100
// - ringEinfluss: 0
//
// Beim Ork werden alle Attribute übergeben.
//
// Erstellt in der Main folgende Objekte:
//
// Hobbit: Frodo, 50 Jahre alt
// Hobbit: Sam, 38 Jahre alt
//
// Ork: Ugluk, 60 Leben, 20 Angriffskraft
// Ork: Grishnakh, 40 Leben, 15 Angriffskraft






// ============================================================
// Aufgabe 2 – Eine unerwartete Reise (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Mittelerde eine Klassenmethode
// namens abenteuerStarten().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "Willkommen in Mittelerde!"
// "Sauron.exe wurde gestartet."
// "Gandalf: Du kannst nicht kompilieren!"
// "Frodo: Haben wir wenigstens WLAN in Mordor?"
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Mittelerde zu erstellen.
//
// Erstellt anschließend in Hobbit und Ork jeweils eine
// Objektmethode namens statusAnzeigen().
//
// Die Methode soll alle aktuellen Attribute des jeweiligen
// Objekts ausgeben.
//
// Ruft die Methode für alle vier Objekte in der Main auf.






// ============================================================
// Aufgabe 3 – Man läuft nicht einfach nach Mordor (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hobbit eine Methode namens wandern().
//
// Die Methode besitzt folgende Parameter:
//
// - ziel      (String)
// - kilometer (int)
//
// Pro gewandertem Kilometer verliert der Hobbit
// 5 Ausdauerpunkte.
//
// Die Ausdauer darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielaufruf:
//
// frodo.wandern("Bruchtal", 10);
//
// Beispielausgabe:
//
// Frodo wandert 10 Kilometer in Richtung Bruchtal.
// Verbleibende Ausdauer: 50
//
// Lasst Frodo und Sam unterschiedliche Strecken wandern.
//
// Mögliche Reiseziele:
//
// - Bruchtal
// - Moria
// - Isengart
// - Mordor
// - Der nächste McDonald's
//
// Überprüft, ob sich die Ausdauer der beiden Hobbits
// unabhängig voneinander verändert.






// ============================================================
// Aufgabe 4 – Was ist mit dem zweiten Frühstück? (6 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hobbit eine Methode namens essen().
//
// Die Methode besitzt folgende Parameter:
//
// - gericht   (String)
// - portionen (int)
//
// Pro Portion erhält der Hobbit 20 Ausdauerpunkte
// und 10 Lebenspunkte.
//
// Beide Attribute dürfen maximal 100 betragen.
//
// Die Methode soll die aktuelle Ausdauer als int zurückgeben.
//
// Beispielaufruf:
//
// sam.essen("Lembasbrot", 2);
//
// Beispielausgabe:
//
// Sam isst 2 Portionen Lembasbrot.
// Das zweite Frühstück wurde erfolgreich installiert.
//
// Speichert den Rückgabewert in der Main in einer Variable
// und gebt ihn anschließend aus.
//
// Mögliche Gerichte:
//
// - Lembasbrot
// - Kartoffeln
// - Zweites Frühstück
// - Drittes Frühstück
// - Gollums dubioses Sushi
//
// Achtung:
// Diese Methode soll zwei Attribute verändern und
// gleichzeitig einen Wert zurückgeben!






// ============================================================
// Aufgabe 5 – Die Orks greifen an (10 Minuten)
// ============================================================
//
// Erstellt in der Klasse Ork eine Methode namens angreifen().
//
// Die Methode besitzt keine Parameter.
//
// Hat der Ork mehr als 0 Lebenspunkte:
//
// - Wird eine Angriffsnachricht ausgegeben.
// - Gibt die Methode seine Angriffskraft als int zurück.
//
// Hat der Ork keine Lebenspunkte mehr:
//
// - Wird eine entsprechende Nachricht ausgegeben.
// - Gibt die Methode 0 zurück.
//
// Beispielausgabe:
//
// "Ugluk greift an!"
//
// Oder:
//
// "ERROR 404: Ork nicht mehr verfügbar."
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Hobbit eine Methode namens
// schadenErhalten().
//
// Die Methode besitzt einen int-Parameter namens schaden.
//
// Das Leben des Hobbits wird um den übergebenen
// Schadenswert reduziert.
//
// Das Leben darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Ork eine Methode namens
// trefferErhalten().
//
// Die Methode besitzt einen int-Parameter namens schaden.
//
// Das Leben des Orks wird um den Schadenswert reduziert.
//
// Das Leben darf niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Ork eine Methode namens istBesiegt().
//
// Die Methode besitzt keine Parameter.
//
// Hat der Ork 0 Lebenspunkte, soll true zurückgegeben
// werden, ansonsten false.
//
// Die Methode soll keine Attribute verändern.
//
// ------------------------------------------------------------
//
// Simuliert nun in der Main einen kleinen Kampf:
//
// 1. Lasst Ugluk angreifen.
// 2. Speichert die zurückgegebene Angriffskraft.
// 3. Übergebt diesen Wert an Frodos Methode schadenErhalten().
// 4. Lasst Ugluk anschließend 20 Schaden erhalten.
// 5. Wiederholt die Schritte 1 bis 4 insgesamt dreimal
//    mithilfe einer Schleife.
// 6. Prüft mit einer if-else-Abfrage, ob Ugluk besiegt wurde.
//
// Bei true:
//
// "Achievement unlocked: Ork erfolgreich deinstalliert!"
//
// Bei false:
//
// "Der Ork hat noch einen gültigen Wartungsvertrag."
//
// Gebt anschließend den Status von Frodo und Ugluk aus.
//
// Überprüft auch, was angreifen() zurückgibt, wenn
// Ugluk bereits besiegt wurde.






// ============================================================
// Aufgabe 6 – Mein Schatz! (4 Minuten)
// ============================================================
//
// Erstellt in der Klasse Hobbit eine Methode namens
// ringBenutzen().
//
// Die Methode besitzt keine Parameter.
//
// Bei jeder Benutzung des Einen Rings steigt der
// ringEinfluss um 25 Punkte.
//
// Der ringEinfluss darf maximal 100 betragen.
//
// Die Methode gibt den aktuellen ringEinfluss zurück.
//
// ------------------------------------------------------------
//
// Erstellt anschließend eine Methode namens
// istVomRingBesessen().
//
// Die Methode besitzt keine Parameter.
//
// Beträgt der ringEinfluss mindestens 75 Punkte,
// soll true zurückgegeben werden, ansonsten false.
//
// Die Methode soll keine Attribute verändern.
//
// Lasst Frodo den Ring mithilfe einer Schleife dreimal
// benutzen und gebt jeweils den Rückgabewert aus.
//
// Prüft anschließend mit einer if-else-Abfrage,
// ob Frodo bereits vom Ring besessen ist.
//
// Bei true:
//
// "Frodo: MEIN SCHAAAAATZ!"
// "Sam: Herr Frodo, Sie brauchen dringend Urlaub."
//
// Bei false:
//
// "Frodo hat seine geistige Stabilität behalten."
//
// Gebt zum Abschluss den Status aller Objekte aus.
//
// "BUILD SUCCESSFUL – Mittelerde wurde kompiliert!"






// ============================================================
// BONUS – Gollum.exe (freiwillig)
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Erstellt eine weitere Klasse namens Gollum.
//
// Die Klasse besitzt folgende Attribute:
//
// - name           (String)
// - hunger         (int)
// - wahnsinn       (int)
// - besitztRing    (boolean)
//
// Erstellt einen Konstruktor, der den Namen entgegennimmt.
//
// Startwerte:
//
// - hunger: 100
// - wahnsinn: 50
// - besitztRing: false
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens fischEssen().
//
// Die Methode besitzt einen int-Parameter namens anzahl.
//
// Pro Fisch sinkt der Hunger um 20 Punkte und
// der Wahnsinn um 5 Punkte.
//
// Beide Attribute dürfen niemals unter 0 sinken.
//
// Die Methode gibt den aktuellen Hunger zurück.
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens ringFinden().
//
// Die Methode besitzt keine Parameter.
//
// Besitzt Gollum den Ring noch nicht:
//
// - Wird besitztRing auf true gesetzt.
// - Steigt der Wahnsinn um 30 Punkte.
// - Gibt die Methode true zurück.
//
// Besitzt Gollum den Ring bereits:
//
// - Bleiben die Attribute unverändert.
// - Gibt die Methode false zurück.
//
// Der Wahnsinn darf maximal 100 betragen.
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens istEntspannt().
//
// Gollum ist entspannt, wenn:
//
// - Sein Hunger bei 0 liegt.
// - Sein Wahnsinn maximal 20 beträgt.
// - Er den Ring nicht besitzt.
//
// Die Methode gibt entsprechend true oder false zurück.
//
// Erstellt in der Main ein Gollum-Objekt.
//
// Verwendet eine while-Schleife und istEntspannt(),
// um Gollum so lange Fische essen zu lassen,
// bis er entspannt ist.
//
// Gebt ihm anschließend den Ring und überprüft erneut,
// ob er noch entspannt ist.
//
// Beispielausgabe:
//
// Gollum isst einen Fisch.
// Gollum isst einen Fisch.
// Gollum isst einen Fisch.
// ...
//
// Achievement unlocked: Gollum emotional stabil.
//
// Gollum findet den Einen Ring.
//
// SYSTEMWARNUNG: Gollum.exe reagiert nicht mehr.
//
// "MEIN SCHAAAAATZ!"
//
// ------------------------------------------------------------
//
// EPILOG:
//
// Sauron wurde erfolgreich deinstalliert.
// Der Eine Ring wurde im Schicksalsberg entsorgt.
//
// Gandalf arbeitet jetzt als Systemadministrator.
// Legolas entwickelt eine Pfeil-API.
// Gimli betreibt einen Minecraft-Server.
// Sam eröffnet ein Frühstücksbuffet.
// Gollum moderiert ein Java-Forum.
//
// Aragorn wird König von Gondor und Product Owner.
//
// Ein Ring, sie zu knechten,
// sie alle zu finden,
// ins Debugging zu treiben
// und ewig an Java zu binden.
//
// Achievement unlocked: Lord of the Strings.
//
// THE END.
}
