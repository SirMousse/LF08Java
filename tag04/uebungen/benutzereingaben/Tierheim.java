package tag04.uebungen.benutzereingaben;

public class Tierheim {
    /*
 * =============================================================
 * ÜBUNG: SHELTER OS - DIE VERRÜCKTE TIERAUFNAHME
 * Tierheim "NullPointer"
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
 * - Strings vergleichen
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Im Tierheim "NullPointer" herrscht mal wieder Chaos.
 *
 * Günther hat die Tierheimleitung übernommen.
 * Mousse hat sämtliche Aufnahmeformulare gefressen.
 * Loop hat den Drucker auf Linux umgestellt.
 * Echo wiederholt seit drei Stunden dieselbe Fehlermeldung.
 * Root hat das Administratorpasswort geändert.
 *
 * Die Digitalisierung läuft also wie geplant.
 *
 * Da keine Aufnahmeformulare mehr vorhanden sind,
 * benötigt das Tierheim dringend eine digitale Tieraufnahme.
 *
 * Eure Aufgabe ist es, ein Programm zu entwickeln,
 * das neue Tiere registriert, ihren Futterbedarf berechnet
 * und entscheidet, ob sie aufgenommen werden können.
 *
 * Günther hat euch dafür ein Budget von 0 Euro
 * und eine Entwicklungszeit von 30 Minuten genehmigt.
 *
 * =============================================================
 * AUFGABE 1 - TIERDATEN ERFASSEN (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Tieraufnahme.
 *
 * Erstellt einen Scanner und begrüßt den Mitarbeiter
 * des Tierheims.
 *
 * Fragt anschließend folgende Informationen ab:
 *
 * - Name des Mitarbeiters       (String)
 * - Name des Tieres             (String)
 * - Tierart                     (String)
 * - Alter in ganzen Jahren      (int)
 * - Gewicht in Kilogramm        (double)
 * - Ist das Tier geimpft?        (boolean)
 * - Ist das Tier aggressiv?      (boolean)
 *
 * Bei den letzten beiden Fragen soll der Benutzer
 * true oder false eingeben.
 *
 * Speichert alle Eingaben in passenden Variablen.
 *
 * HINWEIS:
 *
 * Scanner besitzt auch die Methode nextBoolean().
 *
 * Achtet bei der Kombination von Zahlen und Texten
 * auf die bereits bekannte nextLine()-Falle.
 *
 * BEISPIEL:
 *
 * Willkommen bei ShelterOS Version 0.0.1 Alpha!
 *
 * Name des Mitarbeiters: Max
 * Name des Tieres: Sir Wuff
 * Tierart: Hund
 * Alter: 4
 * Gewicht in kg: 20
 * Ist das Tier geimpft? true
 * Ist das Tier aggressiv? false
 *
 * =============================================================
 * AUFGABE 2 - TIERART BESTIMMEN (5 Minuten)
 * =============================================================
 *
 * Nicht jedes Tier benötigt dieselbe Unterkunft.
 *
 * Verwendet if, else if und else, um anhand der
 * eingegebenen Tierart eine Unterkunft zu bestimmen.
 *
 * -------------------------------------------------------------
 * Tierart       Unterkunft              Futter pro kg/Tag
 * -------------------------------------------------------------
 * Hund          Hundeabteilung           25 Gramm
 * Katze         Katzenabteilung          30 Gramm
 * Hamster       Hochsicherheitstrakt     50 Gramm
 * Papagei       Geräuschschutzkabine     40 Gramm
 * -------------------------------------------------------------
 *
 * Die Futterwerte sind vereinfachte Spielregeln
 * für diese Programmieraufgabe.
 *
 * Speichert die Unterkunft in einer String-Variable.
 * Speichert den Futterwert in einer passenden Zahlenvariable.
 *
 * Groß- und Kleinschreibung sollen bei der Tierart
 * keine Rolle spielen.
 *
 * HINWEIS:
 *
 * equalsIgnoreCase()
 *
 * Bei einer unbekannten Tierart erscheint:
 *
 * "ERROR 404: Tierart nicht gefunden!"
 *
 * "Bitte prüfen, ob es sich um einen Entwickler handelt."
 *
 * Unbekannte Tierarten dürfen nicht aufgenommen werden.
 *
 * =============================================================
 * AUFGABE 3 - AUFNAHMEPRÜFUNG (10 Minuten)
 * =============================================================
 *
 * Das Tierheim besitzt einige Aufnahmeregeln.
 *
 * Verwendet Bedingungen und logische Operatoren,
 * um zu entscheiden, ob ein Tier aufgenommen werden darf.
 *
 * REGEL 1 - UNGÜLTIGE DATEN
 *
 * Wenn das Alter kleiner als 0 oder das Gewicht
 * kleiner oder gleich 0 ist, sind die Daten ungültig.
 *
 * Ausgabe:
 *
 * "ERROR 400: Ungültige Tierdaten!"
 * "Zeitreisende und gewichtlose Tiere werden nicht aufgenommen."
 *
 * REGEL 2 - IMPFSCHUTZ
 *
 * Wenn das Tier nicht geimpft ist, darf es vorerst
 * nicht aufgenommen werden.
 *
 * Ausgabe:
 *
 * "ACCESS DENIED: Impfung erforderlich!"
 * "Bitte zuerst das Antivirus-Update installieren."
 *
 * REGEL 3 - AGGRESSIVE TIERE
 *
 * Wenn das Tier aggressiv ist, wird es ebenfalls
 * vorerst nicht aufgenommen.
 *
 * Ausgabe:
 *
 * "WARNUNG: Tier befindet sich im Rage Mode!"
 * "Bitte erfahrenes Personal hinzuziehen."
 *
 * REGEL 4 - ERFOLGREICHE AUFNAHME
 *
 * Ein Tier darf aufgenommen werden, wenn:
 *
 * - Die Tierart bekannt ist.
 * - Das Alter gültig ist.
 * - Das Gewicht gültig ist.
 * - Das Tier geimpft ist.
 * - Das Tier nicht aggressiv ist.
 *
 * Ausgabe:
 *
 * "HTTP 200: Tieraufnahme erfolgreich!"
 *
 * HINWEIS:
 *
 * Eine boolean-Variable namens aufnahmeErlaubt
 * könnte euch bei dieser Aufgabe helfen.
 *
 * =============================================================
 * AUFGABE 4 - FUTTERBEDARF BERECHNEN (5 Minuten)
 * =============================================================
 *
 * Günther möchte wissen, wie viel Futter das neue Tier
 * benötigt und wie viel Geld ihm dadurch entgeht.
 *
 * Berechnet bei einer erfolgreichen Aufnahme:
 *
 * - Den täglichen Futterbedarf in Gramm.
 * - Den wöchentlichen Futterbedarf in Gramm.
 * - Den monatlichen Futterbedarf in Kilogramm.
 * - Die monatlichen Futterkosten in Euro.
 *
 * FORMELN:
 *
 * Tagesbedarf = Gewicht * Futter pro kg
 *
 * Wochenbedarf = Tagesbedarf * 7
 *
 * Monatsbedarf = Tagesbedarf * 30
 *
 * Monatsbedarf in kg = Monatsbedarf / 1000
 *
 * Ein Kilogramm Futter kostet pauschal 4 Euro.
 *
 * Monatskosten = Monatsbedarf in kg * 4
 *
 * BEISPIEL:
 *
 * Ein Hund mit 20 kg benötigt:
 *
 * Pro Tag:    500 Gramm
 * Pro Woche:  3500 Gramm
 * Pro Monat:  15 Kilogramm
 * Kosten:     60 Euro pro Monat
 *
 * =============================================================
 * AUFGABE 5 - AUFNAHMEBERICHT (5 Minuten)
 * =============================================================
 *
 * Gebt bei einer erfolgreichen Aufnahme einen
 * übersichtlichen Aufnahmebericht auf der Konsole aus.
 *
 * BEISPIEL EINES VOLLSTÄNDIGEN PROGRAMMABLAUFS:
 *
 * =============================================================
 *                       SHELTER OS
 *                  VERSION 0.0.1 ALPHA
 * =============================================================
 *
 * Systemstatus: Funktioniert. Vermutlich.
 *
 * Name des Mitarbeiters: Max
 * Name des Tieres: Sir Wuff
 * Tierart: Hund
 * Alter: 4
 * Gewicht in kg: 20
 * Ist das Tier geimpft? true
 * Ist das Tier aggressiv? false
 *
 * =============================================================
 *                     AUFNAHMEBERICHT
 * =============================================================
 *
 * Mitarbeiter:       Max
 * Tiername:          Sir Wuff
 * Tierart:           Hund
 * Alter:             4 Jahre
 * Gewicht:           20.0 kg
 * Geimpft:           true
 * Aggressiv:         false
 *
 * Unterkunft:        Hundeabteilung
 *
 * ------------------- FUTTERPLAN ------------------------------
 *
 * Tagesbedarf:       500.0 Gramm
 * Wochenbedarf:      3500.0 Gramm
 * Monatsbedarf:      15.0 kg
 * Monatliche Kosten: 60.0 Euro
 *
 * -------------------------------------------------------------
 *
 * STATUS: HTTP 200 - Tieraufnahme erfolgreich!
 *
 * Günther hat die Aufnahme widerwillig genehmigt.
 * Mousse versteckt vorsorglich seine Schuhe.
 *
 * =============================================================
 *
 * Bei einer abgelehnten Aufnahme soll stattdessen
 * eine passende Fehlermeldung erscheinen.
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * Testet euer Programm mit verschiedenen Eingaben.
 *
 * TESTFALL 1 - NORMALE AUFNAHME
 *
 * Name: Sir Wuff
 * Tierart: Hund
 * Alter: 4
 * Gewicht: 20
 * Geimpft: true
 * Aggressiv: false
 *
 * Erwartung:
 * Aufnahme erfolgreich, Futterkosten 60 Euro pro Monat.
 *
 * TESTFALL 2 - FEHLENDES ANTIVIRUS-UPDATE
 *
 * Name: Pixel
 * Tierart: Katze
 * Alter: 3
 * Gewicht: 5
 * Geimpft: false
 * Aggressiv: false
 *
 * Erwartung:
 * Aufnahme verweigert, Impfung erforderlich.
 *
 * TESTFALL 3 - RAGE MODE
 *
 * Name: Doom
 * Tierart: Hamster
 * Alter: 1
 * Gewicht: 1
 * Geimpft: true
 * Aggressiv: true
 *
 * Erwartung:
 * Aufnahme verweigert, Tier aggressiv.
 *
 * TESTFALL 4 - ZEITREISENDER
 *
 * Name: Marty McFly
 * Tierart: Hund
 * Alter: -5
 * Gewicht: 10
 * Geimpft: true
 * Aggressiv: false
 *
 * Erwartung:
 * Aufnahme verweigert, ungültige Daten.
 *
 * TESTFALL 5 - UNBEKANNTE TIERART
 *
 * Name: Smaug
 * Tierart: Drache
 * Alter: 100
 * Gewicht: 500
 * Geimpft: true
 * Aggressiv: false
 *
 * Erwartung:
 * Aufnahme verweigert, unbekannte Tierart.
 *
 * =============================================================
 * BONUS 1 - GÜNTHER BESITZT SONDERRECHTE
 * =============================================================
 *
 * Wenn das Tier Günther heißt, soll bei einer ansonsten
 * gültigen Aufnahme seine Unterkunft geändert werden.
 *
 * Neue Unterkunft: Geschäftsführeretage
 *
 * Zusätzliche Ausgabe:
 *
 * "CEO erkannt!"
 * "Administratorrechte werden vergeben."
 * "Alle Mitarbeiter werden automatisch herabgestuft."
 *
 * Groß- und Kleinschreibung sollen egal sein.
 *
 * =============================================================
 * BONUS 2 - MOUSSE UND DIE SCHUHPOLIZEI
 * =============================================================
 *
 * Wenn das Tier ein Hund ist, fragt zusätzlich:
 *
 * "Hat das Tier bereits Schuhe gefressen?"
 *
 * Verwendet dafür eine boolean-Variable.
 *
 * Wenn die Antwort true lautet, erscheint:
 *
 * "WARNUNG: Schuhvernichter erkannt!"
 * "Alle Schuhe im Umkreis von 500 Metern sichern."
 *
 * Die Aufnahme bleibt trotzdem erlaubt.
 *
 * =============================================================
 * BONUS 3 - LOOP BEANTRAGT ADMINISTRATORRECHTE
 * =============================================================
 *
 * Wenn das Tier ein Hamster ist, fragt zusätzlich
 * nach einem Administratorpasswort.
 *
 * Das korrekte Passwort lautet:
 *
 * Hamster123
 *
 * Bei einem korrekten Passwort erscheint:
 *
 * "sudo erfolgreich!"
 * "Laufrad läuft jetzt mit Administratorrechten."
 *
 * Andernfalls:
 *
 * "ACCESS DENIED!"
 * "Dieser Vorfall wird an Günther gemeldet."
 *
 * Dies ist nur ein Lernbeispiel und kein echtes
 * Sicherheitssystem.
 *
 * =============================================================
 * BONUS 4 - DAS TIERLEVEL
 * =============================================================
 *
 * Gebt abhängig vom Alter des Tieres ein Level aus.
 *
 * Alter 0:          Tutorial-Level
 * Alter 1 bis 3:    Junior Developer
 * Alter 4 bis 9:    Professional Developer
 * Alter ab 10:      Senior Developer
 * Alter ab 20:      Legacy-System
 *
 * Achtet auf die richtige Reihenfolge der Bedingungen.
 *
 * =============================================================
 * BONUS 5 - ECHO MELDET SICH ZU WORT
 * =============================================================
 *
 * Wenn das Tier ein Papagei ist, fragt zusätzlich:
 *
 * "Welchen Satz soll der Papagei lernen?"
 *
 * Lest den vollständigen Satz mit nextLine() ein.
 *
 * Gebt den Satz anschließend dreimal aus.
 *
 * Beispiel:
 *
 * Welchen Satz soll der Papagei lernen? Syntax Error!
 *
 * Echo: Syntax Error!
 * Echo: Syntax Error!
 * Echo: Syntax Error!
 *
 * Günther: "Endlich ein Mitarbeiter, der mich versteht."
 *
 * Achtet darauf, dass der Scanner nach einer Zahlen-
 * oder boolean-Eingabe noch einen Zeilenrest enthalten kann.
 *
 * =============================================================
 * HINWEISE
 * =============================================================
 *
 * Ihr benötigt ausschließlich bisher behandelte Themen.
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
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen und bei boolean-
 * Eingaben true oder false eingibt.
 *
 * Eine Exception-Behandlung ist noch nicht erforderlich.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Bearbeitet zuerst die Pflichtaufgaben.
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG!
 * =============================================================
 *
 * Günther überwacht euren Fortschritt.
 *
 * Wer seinen Code nicht fertig bekommt, wird zum
 * Junior-Katzenklo-Administrator befördert.
 *
 * Wer alle Bonusaufgaben schafft, erhält den Titel:
 *
 * "Certified ShelterOS Full Stack Dosensklave"
 *
 * Mit freundlichen Grüßen
 *
 * Günther
 * CEO - Chief Executive Officer
 * CTO - Chief Thunfisch Officer
 * CCO - Chief Chaos Officer
 *
 * Tierheim "NullPointer"
 *
 * Unsere Tiere haben mehr Rechte als unsere Entwickler.
 *
 * =============================================================
 */
}
