package tag06.uebungen;

public class MethodenDetektive {
    /*
 * ============================================================
 *        DETEKTIVBÜRO 404 – DER FALL DES FEHLENDEN CODES
 * ============================================================
 *
 * Ein mysteriöser Kriminalfall erschüttert die IT-Welt!
 *
 * Das legendäre goldene Semikolon wurde aus dem Museum
 * für Informatik gestohlen.
 *
 * Die Überwachungskameras liefen noch mit Windows 95.
 * Der Wachmann war damit beschäftigt, seinen Drucker
 * einzurichten. Die einzige Zeugin ist eine Katze.
 *
 * Das Detektivbüro 404 übernimmt den Fall!
 *
 * Eure Aufgabe ist es, eine objektorientierte Software
 * zu entwickeln, mit der Detektive Hinweise sammeln,
 * Verdächtige verhören und Kriminalfälle lösen können.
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
 * Erstellt ein neues Package namens "detektivbuero".
 *
 * Erstellt alle benötigten Klassen selbstständig.
 * Schreibt euren Code in die jeweils passende Java-Datei.
 */


// ============================================================
// Aufgabe 1 – Die Ermittlungen beginnen (8 Minuten)
// ============================================================
//
// Erstellt folgende vier Klassen:
//
// - Main
// - Detektivbuero
// - Detektiv
// - Verdaechtiger
//
// Erstellt in der Klasse Main eine main-Methode.
//
// Die Klasse Detektiv besitzt folgende Attribute:
//
// - name        (String)
// - erfahrung   (int)
// - energie     (int)
// - hinweise    (int)
// - geloesteFaelle (int)
//
// Die Klasse Verdaechtiger besitzt folgende Attribute:
//
// - name        (String)
// - beruf       (String)
// - nervositaet (int)
// - gestanden   (boolean)
//
// Erstellt für beide Klassen jeweils einen Konstruktor.
//
// Beim Detektiv werden Name und Erfahrung übergeben.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// - energie: 100
// - hinweise: 0
// - geloesteFaelle: 0
//
// Beim Verdächtigen werden Name, Beruf und Nervosität
// übergeben.
//
// Das Attribut gestanden erhält den Startwert false.
//
// Erstellt in der Main folgende Objekte:
//
// Detektiv: Sherlock Holmes, Erfahrung 80
// Detektiv: Dr. Watson, Erfahrung 40
//
// Verdächtiger: Günther, Systemadministrator, Nervosität 20
// Verdächtiger: Herbert, Museumswärter, Nervosität 10
// Verdächtiger: Kevin, Java-Praktikant, Nervosität 50






// ============================================================
// Aufgabe 2 – Willkommen im Detektivbüro (5 Minuten)
// ============================================================
//
// Erstellt in der Klasse Detektivbuero eine Klassenmethode
// namens fallEroeffnen().
//
// Die Methode besitzt keine Parameter und keinen Rückgabewert.
//
// Folgende Ausgabe soll erscheinen:
//
// "DETEKTIVBÜRO 404 – VERBRECHEN NICHT GEFUNDEN"
// "Fallnummer: 0815"
// "Tatort: Museum für Informatik"
// "Tatbeute: Das goldene Semikolon"
// "Hauptverdächtiger: Jeder, der Python programmiert."
//
// Ruft die Methode in der Main auf, ohne ein Objekt
// der Klasse Detektivbuero zu erstellen.
//
// Erstellt anschließend in Detektiv und Verdaechtiger
// jeweils eine Objektmethode namens statusAnzeigen().
//
// Die Methode soll alle aktuellen Attribute des jeweiligen
// Objekts ausgeben.
//
// Ruft die Methode für alle fünf Objekte auf.






// ============================================================
// Aufgabe 3 – Die Spurensuche (7 Minuten)
// ============================================================
//
// Erstellt in der Klasse Detektiv eine Methode namens
// tatortUntersuchen().
//
// Die Methode besitzt folgende Parameter:
//
// - ort    (String)
// - anzahl (int)
//
// Bei jeder Untersuchung verliert der Detektiv
// 20 Energiepunkte.
//
// Hat der Detektiv mindestens 20 Energiepunkte:
//
// - Werden 20 Energiepunkte abgezogen.
// - Werden die gefundenen Hinweise zum Attribut
//   hinweise addiert.
// - Wird eine passende Nachricht ausgegeben.
//
// Hat der Detektiv weniger als 20 Energiepunkte:
//
// - Bleiben alle Attribute unverändert.
// - Wird eine Fehlermeldung ausgegeben.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielaufruf:
//
// sherlock.tatortUntersuchen("Serverraum", 3);
//
// Beispielausgabe:
//
// Sherlock Holmes untersucht den Serverraum.
// Gefundene Hinweise: 3
// Verbleibende Energie: 80
//
// Untersucht mit Sherlock und Watson verschiedene Orte.
//
// Mögliche Tatorte:
//
// - Serverraum
// - Büro des Museumsdirektors
// - Verdächtig warmer Drucker
// - Kaffeemaschine
// - Geheimer Keller voller Java-8-Dokumentationen
//
// Lasst Sherlock mithilfe einer Schleife insgesamt
// sechsmal einen Tatort untersuchen.
//
// Überprüft, ob die Energie niemals negativ wird.






// ============================================================
// Aufgabe 4 – Kaffee ist kein Beweismittel (6 Minuten)
// ============================================================
//
// Erstellt in der Klasse Detektiv eine Methode namens
// kaffeeTrinken().
//
// Die Methode besitzt folgende Parameter:
//
// - sorte  (String)
// - tassen (int)
//
// Pro Tasse Kaffee erhält der Detektiv 25 Energiepunkte.
//
// Die Energie darf maximal 100 betragen.
//
// Die Methode soll die aktuelle Energie als int zurückgeben.
//
// Beispielaufruf:
//
// sherlock.kaffeeTrinken("Espresso des Verdachts", 3);
//
// Beispielausgabe:
//
// Sherlock Holmes trinkt 3 Tassen Espresso des Verdachts.
// Gehirn.exe wurde erfolgreich neu gestartet.
//
// Speichert den Rückgabewert in der Main in einer Variable
// und gebt ihn anschließend aus.
//
// Mögliche Kaffeesorten:
//
// - Cappuccino der Erkenntnis
// - Doppelter Verdachtsespresso
// - Latte Macchiato mit Beweismitteln
// - NullPointer Espresso
// - Kaffee ohne Zeugen
//
// Achtung:
// Die Methode soll gleichzeitig ein Attribut verändern
// und einen Wert zurückgeben!






// ============================================================
// Aufgabe 5 – Das große Verhör (10 Minuten)
// ============================================================
//
// Erstellt in der Klasse Detektiv eine Methode namens
// frageStellen().
//
// Die Methode besitzt einen String-Parameter namens frage.
//
// Hat der Detektiv mindestens 10 Energiepunkte:
//
// - Werden 10 Energiepunkte abgezogen.
// - Wird die gestellte Frage ausgegeben.
// - Gibt die Methode seine Erfahrung geteilt durch 4
//   als int zurück.
//
// Hat der Detektiv weniger als 10 Energiepunkte:
//
// - Bleibt die Energie unverändert.
// - Wird eine Fehlermeldung ausgegeben.
// - Gibt die Methode 0 zurück.
//
// Der Rückgabewert stellt den Nervositätszuwachs dar,
// den die Frage im fiktiven Detektivspiel verursacht.
//
// Beispielaufruf:
//
// sherlock.frageStellen("Wo waren Sie gestern um 20 Uhr?");
//
// Beispielausgabe:
//
// Sherlock Holmes fragt:
// Wo waren Sie gestern um 20 Uhr?
//
// ------------------------------------------------------------
//
// Erstellt in der Klasse Verdaechtiger eine Methode
// namens frageBeantworten().
//
// Die Methode besitzt einen int-Parameter namens druck.
//
// Die Nervosität des Verdächtigen steigt um den
// übergebenen Wert.
//
// Die Nervosität darf maximal 100 betragen.
//
// Die Methode besitzt keinen Rückgabewert.
//
// Beispielausgabe:
//
// Kevin wird nervös.
// Nervosität: 70
// Kevin: "Das war bestimmt ein Bug!"
//
// ------------------------------------------------------------
//
// Erstellt anschließend in der Klasse Verdaechtiger
// eine Methode namens gestehen().
//
// Die Methode besitzt keine Parameter.
//
// Beträgt die Nervosität mindestens 100:
//
// - Wird das Attribut gestanden auf true gesetzt.
// - Gibt die Methode true zurück.
//
// Ansonsten:
//
// - Bleibt das Attribut gestanden unverändert.
// - Gibt die Methode false zurück.
//
// ------------------------------------------------------------
//
// Simuliert nun in der Main ein Verhör mit Kevin.
//
// 1. Sherlock stellt eine Frage.
// 2. Speichert den Rückgabewert von frageStellen().
// 3. Übergebt diesen Wert an Kevins frageBeantworten().
// 4. Wiederholt die Schritte 1 bis 3 insgesamt dreimal
//    mithilfe einer Schleife.
// 5. Prüft mithilfe von gestehen() und einer if-else-Abfrage,
//    ob Kevin ein Geständnis ablegt.
//
// Mögliche Fragen:
//
// - Wo waren Sie während des Diebstahls?
// - Warum befindet sich Java-Code auf Ihrem Kühlschrank?
// - Warum haben Sie 47 USB-Sticks in Ihrer Tasche?
// - Warum lautet Ihr WLAN-Passwort "IchWarEsNicht"?
//
// Bei true:
//
// "Kevin: OKAY! ICH WAR ES!"
// "Ich brauchte das Semikolon für meine Hausaufgaben!"
//
// Bei false:
//
// "Kevin: Dazu möchte ich mich nicht äußern."
// "Mein Anwalt ist gerade im Daily Scrum."
//
// Hinweis:
// Das Geständnis ist eine vereinfachte Spielmechanik.
// Nervosität ist in der Realität kein Beweis für Schuld.






// ============================================================
// Aufgabe 6 – Fall abgeschlossen? (4 Minuten)
// ============================================================
//
// Erstellt in der Klasse Detektiv eine Methode namens
// fallAbschliessen().
//
// Die Methode besitzt einen boolean-Parameter namens
// gestaendnisVorhanden.
//
// Ein Fall gilt in dieser Spielsimulation als gelöst, wenn:
//
// - Der Detektiv mindestens 5 Hinweise gesammelt hat.
// - Ein Geständnis vorhanden ist.
//
// Sind beide Bedingungen erfüllt:
//
// - Steigt die Anzahl der gelösten Fälle um 1.
// - Werden die Hinweise auf 0 zurückgesetzt.
// - Gibt die Methode true zurück.
//
// Ansonsten:
//
// - Bleiben die Attribute unverändert.
// - Gibt die Methode false zurück.
//
// Ruft die Methode in der Main auf und übergebt das
// Ergebnis von Kevins Methode gestehen() als Argument.
//
// Prüft den Rückgabewert mit einer if-else-Abfrage.
//
// Bei true:
//
// "CASE CLOSED – Das goldene Semikolon wurde gefunden!"
//
// Bei false:
//
// "ERROR 404: Ausreichende Beweise nicht gefunden."
//
// Testet die Methode auch mit Watson, der noch nicht
// genügend Hinweise gesammelt hat.
//
// Gebt anschließend den Status aller Objekte aus.
//
// "BUILD SUCCESSFUL – Ermittlungen abgeschlossen!"






// ============================================================
// BONUS – Der geheimnisvolle Informant (freiwillig)
// ============================================================
//
// Nur für diejenigen, die schneller fertig sind!
//
// Die Detektive treffen auf einen mysteriösen Informanten.
//
// Es handelt sich um eine Katze namens Professor Miau,
// die zufällig sämtliche Verbrechen beobachtet hat.
//
// Leider arbeitet sie ausschließlich gegen Bezahlung
// in Form von Thunfisch.
//
// Erstellt eine weitere Klasse namens Informant.
//
// Die Klasse besitzt folgende Attribute:
//
// - name         (String)
// - vertrauen    (int)
// - thunfisch    (int)
// - geheimnisse  (int)
//
// Erstellt einen Konstruktor, der den Namen entgegennimmt.
//
// Die restlichen Attribute erhalten folgende Startwerte:
//
// - vertrauen: 0
// - thunfisch: 0
// - geheimnisse: 3
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens bestechen().
//
// Die Methode besitzt einen int-Parameter namens dosen.
//
// Pro Dose Thunfisch steigt das Vertrauen um 20 Punkte.
//
// Außerdem wird die Anzahl der erhaltenen Dosen zum
// Attribut thunfisch addiert.
//
// Das Vertrauen darf maximal 100 betragen.
//
// Die Methode gibt das aktuelle Vertrauen zurück.
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens istGespraechig().
//
// Beträgt das Vertrauen mindestens 80 Punkte,
// soll true zurückgegeben werden, ansonsten false.
//
// ------------------------------------------------------------
//
// Erstellt eine Methode namens geheimnisVerraten().
//
// Wenn das Vertrauen mindestens 80 beträgt und noch
// Geheimnisse vorhanden sind:
//
// - Wird die Anzahl der Geheimnisse um 1 reduziert.
// - Wird ein Hinweis ausgegeben.
// - Gibt die Methode true zurück.
//
// Ansonsten:
//
// - Bleiben die Attribute unverändert.
// - Gibt die Methode false zurück.
//
// ------------------------------------------------------------
//
// Erstellt in der Main einen Informanten namens
// Professor Miau.
//
// Verwendet eine while-Schleife und istGespraechig(),
// um der Katze so lange Thunfisch zu geben,
// bis sie gesprächig ist.
//
// Lasst die Katze anschließend ihre Geheimnisse verraten.
//
// Mögliche Geheimnisse:
//
// - Der Museumsdirektor benutzt Internet Explorer.
// - Watson hat sein Passwort auf die Stirn geschrieben.
// - Sherlock hat seine Detektivlizenz bei Udemy gekauft.
//
// ------------------------------------------------------------
//
// EPILOG:
//
// Das goldene Semikolon wurde sichergestellt.
//
// Kevin muss zur Strafe 500 Zeilen Java-Code kommentieren.
// Sherlock eröffnet eine IT-Forensik-Abteilung.
// Watson wird Datenschutzbeauftragter.
// Günther repariert immer noch den Drucker.
//
// Professor Miau wird zum Polizeipräsidenten ernannt.
//
// Seine erste Amtshandlung:
//
// - Einführung einer landesweiten Thunfischsteuer.
// - Verbot von geschlossenen Kartons.
// - Verpflichtende Mittagsschläfchen für alle Mitarbeiter.
//
// Achievement unlocked: Sherlock Codes.
//
// THE END.
}
