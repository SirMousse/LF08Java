package tag06.uebungen;

public class MethodenGuenther {
    /*
 * ============================================================
 *          GÜNTHER UND SEIN FUTTERSKLAVE
 *          Die Simulation einer Katzen-Diktatur
 * ============================================================
 *
 * Günther ist ein Kater mit großen Ambitionen.
 *
 * Er besitzt eine Wohnung, einen Kratzbaum, drei Schlafplätze
 * und einen Menschen, den er liebevoll als Futtersklaven
 * bezeichnet.
 *
 * Sein Tagesablauf besteht aus:
 *
 * - Fressen
 * - Schlafen
 * - Menschen verurteilen
 * - Dinge vom Tisch werfen
 * - Nachts um 03:00 Uhr durch die Wohnung rennen
 * - Die Übernahme der Weltherrschaft vorbereiten
 *
 * Leider funktioniert sein Futtersklave nicht zuverlässig.
 * Manchmal geht er arbeiten, anstatt Günther zu füttern.
 *
 * Entwickelt eine objektorientierte Java-Simulation,
 * die den Alltag von Günther und seinem Futtersklaven
 * nachstellt.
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
 * Erstellt ein neues Package namens "guenther".
 *
 * Erstellt alle benötigten Klassen selbstständig.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 *
 * Für Mengen, Zeiten und Kosten könnt ihr davon ausgehen,
 * dass nur positive Werte übergeben werden.
 */


// ============================================================
// Aufgabe 1 – Günthers Personalakte (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Katzenhaushalt
// - Kater
// - Futtersklave
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Kater besitzt folgende Attribute:
//
// - name       (String)
// - alter      (int)
// - hunger     (int)
// - laune      (int)
// - energie    (int)
//
// Die Klasse Futtersklave besitzt folgende Attribute:
//
// - name       (String)
// - geld       (int)
// - nerven     (int)
// - futterDosen (int)
//
// Erstellt für beide Klassen jeweils einen Konstruktor.
//
// Beim Kater werden Name und Alter übergeben.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// - hunger: 80
// - laune: 30
// - energie: 100
//
// Beim Futtersklaven werden Name und Geld übergeben.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// - nerven: 100
// - futterDosen: 5
//
// Erstellt in der Main folgende Objekte:
//
// Kater: Günther, 4 Jahre alt
// Futtersklave: Kevin, 50 Euro
//
// Optional könnt ihr einen weiteren Kater erstellen,
// um zu überprüfen, ob jedes Objekt eigene Attribute besitzt.






// ============================================================
// Aufgabe 2 – Wer ist hier eigentlich der Chef? (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Katzenhaushalt eine Klassenmethode
// namens tagesablaufStarten().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "Willkommen in Günthers Königreich!"
// "Besitzer der Wohnung: Günther"
// "Angestellter: Kevin"
// "Arbeitszeit: 24 Stunden täglich"
// "Gehalt: Gelegentliches Schnurren"
// "Urlaubsanspruch: 0 Tage"
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Katzenhaushalt zu erstellen.
//
// Erstellt anschließend in Kater und Futtersklave jeweils
// eine Objektmethode namens statusAnzeigen().
//
// Die Methode soll alle aktuellen Attribute des jeweiligen
// Objekts ausgeben.
//
// Ruft beide Methoden in der Main auf.






// ============================================================
// Aufgabe 3 – Der Thunfischvernichter (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Kater eine Methode namens fressen().
//
// Die Methode besitzt folgende Parameter:
//
// - futter (String)
// - dosen  (int)
//
// Pro Dose Futter:
//
// - Sinkt der Hunger um 20 Punkte.
// - Steigt die Laune um 10 Punkte.
//
// Der Hunger darf niemals unter 0 sinken.
// Die Laune darf maximal 100 betragen.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielaufruf:
//
// guenther.fressen("Premium-Thunfisch", 2);
//
// Beispielausgabe:
//
// Günther vernichtet 2 Dosen Premium-Thunfisch.
// Hunger: 40
// Laune: 50
//
// Testet die Methode mit unterschiedlichen Futtersorten.
//
// Mögliche Futtersorten:
//
// - Thunfisch
// - Lachs
// - Überteuertes Bio-Hühnchen
// - Das Abendessen des Futtersklaven
//
// Überprüft, ob die Attribute korrekt verändert werden.






// ============================================================
// Aufgabe 4 – Der Futtersklave muss einkaufen (6 Minuten)
// ============================================================
//
// Erstellt in der Klasse Futtersklave eine Methode
// namens futterKaufen().
//
// Die Methode besitzt folgende Parameter:
//
// - anzahl (int)
// - preisProDose (int)
//
// Berechnet zunächst den Gesamtpreis.
//
// Hat der Futtersklave genügend Geld:
//
// - Wird der Gesamtpreis vom Geld abgezogen.
// - Wird die Anzahl der Futterdosen erhöht.
// - Wird eine Kaufbestätigung ausgegeben.
//
// Hat der Futtersklave nicht genügend Geld:
//
// - Bleiben alle Attribute unverändert.
// - Wird eine Fehlermeldung ausgegeben.
//
// Die Methode soll den aktuellen Geldbestand als int
// zurückgeben.
//
// Beispielaufruf:
//
// kevin.futterKaufen(5, 3);
//
// Beispielausgabe:
//
// Kevin kauft 5 Dosen Katzenfutter.
// Kosten: 15 Euro
// Verbleibendes Geld: 35 Euro
//
// Speichert den Rückgabewert in der Main in einer Variable
// und gebt ihn anschließend aus.
//
// Testet auch einen Einkauf, den Kevin sich nicht leisten kann.
//
// "ERROR 402: Futtersklave finanziell erschöpft."
//
// Achtung:
// Diese Methode verändert zwei Attribute und besitzt
// gleichzeitig einen Rückgabewert!






// ============================================================
// Aufgabe 5 – Die tägliche Fütterung (8 Minuten)
// ============================================================
//
// Erstellt in der Klasse Futtersklave eine Methode
// namens futterBereitstellen().
//
// Die Methode besitzt einen int-Parameter namens anzahl.
//
// Sind genügend Futterdosen vorhanden:
//
// - Wird die gewünschte Anzahl vom Vorrat abgezogen.
// - Gibt die Methode die bereitgestellte Anzahl zurück.
//
// Sind nicht genügend Futterdosen vorhanden:
//
// - Bleibt der Vorrat unverändert.
// - Gibt die Methode 0 zurück.
//
// Beispielausgabe:
//
// "Kevin öffnet unter strenger Aufsicht 2 Futterdosen."
//
// Oder:
//
// "ERROR 404: Thunfisch nicht gefunden."
// "Günther bereitet eine schriftliche Beschwerde vor."
//
// ------------------------------------------------------------
//
// Erstellt anschließend in der Klasse Kater eine Methode
// namens istZufrieden().
//
// Die Methode besitzt keine Parameter.
//
// Günther ist zufrieden, wenn:
//
// - Sein Hunger maximal 20 beträgt.
// - Seine Laune mindestens 70 beträgt.
//
// Sind beide Bedingungen erfüllt, soll true zurückgegeben
// werden, ansonsten false.
//
// Die Methode soll keine Attribute verändern.
//
// ------------------------------------------------------------
//
// Simuliert nun in der Main eine Fütterung:
//
// 1. Kevin stellt zwei Futterdosen bereit.
// 2. Speichert den Rückgabewert in einer Variable.
// 3. Prüft, ob tatsächlich Futter bereitgestellt wurde.
// 4. Falls ja, übergebt die Anzahl an Günthers Methode
//    fressen().
// 5. Prüft anschließend mit istZufrieden(), ob Günther
//    zufrieden ist.
//
// Verwendet hierfür eine if-else-Abfrage.
//
// Bei true:
//
// "Achievement unlocked: Günther toleriert deine Existenz."
//
// Bei false:
//
// "Günther ist unzufrieden."
// "Deine Bewertung als Futtersklave: 1 von 5 Sternen."
//
// Testet sowohl eine erfolgreiche Fütterung als auch
// eine Fütterung mit zu wenig Futtervorrat.






// ============================================================
// Aufgabe 6 – Nachts um 03:00 Uhr (6 Minuten)
// ============================================================
//
// Erstellt in der Klasse Kater eine Methode namens
// durchWohnungRennen().
//
// Die Methode besitzt keine Parameter.
//
// Hat Günther mindestens 20 Energiepunkte:
//
// - Verliert er 20 Energiepunkte.
// - Wird eine lustige Nachricht ausgegeben.
// - Gibt die Methode 15 als int zurück.
//
// Hat Günther weniger als 20 Energiepunkte:
//
// - Bleibt die Energie unverändert.
// - Gibt die Methode 0 zurück.
//
// Der Rückgabewert gibt an, wie viele Nervenpunkte
// der Futtersklave durch diese Aktion verliert.
//
// Beispielausgabe:
//
// "03:00 Uhr: Günther aktiviert den Turbo-Modus!"
// "Ein Blumentopf wurde erfolgreich deinstalliert."
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Futtersklave eine Methode
// namens nervenVerlieren().
//
// Die Methode besitzt einen int-Parameter namens punkte.
//
// Die Nerven werden um die übergebenen Punkte reduziert.
//
// Die Nerven dürfen niemals unter 0 sinken.
//
// Die Methode besitzt keinen Rückgabewert.
//
// ------------------------------------------------------------
//
// Lasst Günther mithilfe einer Schleife siebenmal
// durch die Wohnung rennen.
//
// Speichert bei jedem Durchlauf den Rückgabewert von
// durchWohnungRennen() und übergebt diesen an Kevins
// Methode nervenVerlieren().
//
// Gebt anschließend den Status beider Objekte aus.
//
// Erwarteter Zustand nach sieben Durchläufen,
// ausgehend von den ursprünglichen Startwerten:
//
// Günthers Energie: 0
// Kevins Nerven: 25
//
// Beispielausgabe:
//
// "Günther schläft zufrieden auf dem Sofa."
// "Kevin muss in zwei Stunden aufstehen."
// "Günther sieht darin kein Problem."
//
// "BUILD SUCCESSFUL – Futtersklave teilweise funktionsfähig!"






// ============================================================
// BONUS – Günther plant die Weltherrschaft
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Erweitert die Klasse Kater um zwei weitere Attribute:
//
// - weltherrschaft (int) mit dem Startwert 0
// - weltherrscher  (boolean) mit dem Startwert false
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens schlafen().
//
// Die Methode besitzt einen int-Parameter namens stunden.
//
// Pro Stunde erhält Günther 20 Energiepunkte.
//
// Die Energie darf maximal 100 betragen.
//
// Die Methode gibt die aktuelle Energie zurück.
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens weltherrschaftPlanen().
//
// Die Methode besitzt keine Parameter.
//
// Hat Günther mindestens 10 Energiepunkte:
//
// - Verliert er 10 Energiepunkte.
// - Steigt die Weltherrschaft um 20 Punkte.
//
// Hat Günther weniger als 10 Energiepunkte:
//
// - Bleiben alle Attribute unverändert.
//
// Die Weltherrschaft darf maximal 100 betragen.
//
// Sobald die Weltherrschaft 100 erreicht, wird das
// Attribut weltherrscher auf true gesetzt.
//
// Die Methode gibt den aktuellen Fortschritt als int zurück.
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens istWeltherrscher().
//
// Die Methode besitzt keine Parameter und gibt den
// aktuellen Wert des Attributs weltherrscher zurück.
//
// ------------------------------------------------------------
//
// Lasst Günther zunächst fünf Stunden schlafen.
//
// Verwendet anschließend eine while-Schleife, um Günther
// so lange die Weltherrschaft planen zu lassen,
// bis er Weltherrscher ist.
//
// Gebt bei jedem Durchlauf den aktuellen Fortschritt aus.
//
// Beispielausgabe:
//
// Weltherrschaft: 20 %
// Günther übernimmt die Wohnung.
//
// Weltherrschaft: 40 %
// Günther übernimmt die Nachbarschaft.
//
// Weltherrschaft: 60 %
// Günther übernimmt das Internet.
//
// Weltherrschaft: 80 %
// Günther übernimmt die Bundesregierung.
//
// Weltherrschaft: 100 %
// Günther übernimmt den Planeten.
//
// ------------------------------------------------------------
//
// DIE NEUE WELTORDNUNG:
//
// Paragraph 1:
// Jeder Mensch ist verpflichtet, eine Katze zu bedienen.
//
// Paragraph 2:
// Thunfisch ist offizielles Zahlungsmittel.
//
// Paragraph 3:
// Geschlossene Türen sind illegal.
//
// Paragraph 4:
// Kartons dürfen niemals weggeworfen werden.
//
// Paragraph 5:
// Java heißt ab sofort Miau++.
//
// Paragraph 6:
// Der Futtersklave hat grundsätzlich Unrecht.
//
// Kevin wird zum obersten Minister für Dosenöffnungen
// ernannt.
//
// Sein Gehalt bleibt unverändert.
//
// Achievement unlocked: Günther – Lord of the Tuna.
//
// THE END.
}
