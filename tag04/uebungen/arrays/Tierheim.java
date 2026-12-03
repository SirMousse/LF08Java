package tag04.uebungen.arrays;

public class Tierheim {
    /*
 * =============================================================
 * ÜBUNG: SHELTER OS - OPERATION ÜBERFÜLLTES TIERHEIM
 * =============================================================
 *
 * Bearbeitungszeit: ca. 30 Minuten
 *
 * LERNZIELE:
 *
 * - Arrays erstellen
 * - Array-Elemente auslesen und verändern
 * - Freie Plätze in Arrays befüllen
 * - Array-Länge und Index verstehen
 * - Benutzereingaben mit Scanner
 * - Bedingungen und logische Operatoren
 * - Einfache for-Schleifen
 * - Berechnungen mit Variablen
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Im Tierheim NullPointer herrscht absolutes Chaos.
 *
 * Günther hat sich selbst zum Geschäftsführer ernannt.
 * Mousse hat die Schuhe sämtlicher Mitarbeiter zerstört.
 * Loop versucht seit Stunden, den Server neu zu starten.
 * Echo wiederholt jede Fehlermeldung des Systems.
 * Root hat versehentlich die Tierheim-Datenbank gelöscht.
 *
 * Das letzte Backup befindet sich auf einer Diskette.
 * Niemand besitzt mehr ein Diskettenlaufwerk.
 *
 * Günther hat deshalb beschlossen, dass ihr ein neues
 * Verwaltungssystem entwickeln müsst.
 *
 * Dafür habt ihr 30 Minuten Zeit.
 *
 * Budget: 0 Euro
 * Motivation: Thunfisch
 * Projektmanagement: Eine Katze
 *
 * =============================================================
 * AUFGABE 1 - DIE TIERHEIM-DATENBANK (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens TierheimVerwaltung
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Das Tierheim besitzt insgesamt fünf Tierplätze.
 *
 * Erstellt dafür ein String-Array mit fünf Plätzen.
 *
 * Die ersten drei Plätze sind bereits belegt:
 *
 * Index 0: Günther
 * Index 1: Mousse
 * Index 2: Loop
 * Index 3: Frei
 * Index 4: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der aufgenommenen Tiere: 3 (int)
 * - Guthaben des Tierheims: 100.0     (double)
 *
 * Gebt anschließend die Namen der vorhandenen Tiere
 * mithilfe einer for-Schleife aus.
 *
 * Verwendet die Anzahl der aufgenommenen Tiere als
 * Grenze der Schleife, damit keine null-Werte erscheinen.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *          SHELTER OS VERSION 0.1
 * ========================================
 *
 * [OK] Tierheim-Datenbank gestartet
 * [OK] Günther hat Administratorrechte
 * [WARNUNG] Mousse hat Zugriff auf Schuhe
 *
 * Aktuelle Bewohner:
 *
 * Platz 1: Günther
 * Platz 2: Mousse
 * Platz 3: Loop
 *
 * Belegte Plätze: 3
 * Gesamtkapazität: 5
 * Freie Plätze: 2
 *
 * Berechnet die freien Plätze mithilfe der Array-Länge
 * und der Anzahl der aufgenommenen Tiere.
 *
 * =============================================================
 * AUFGABE 2 - NEUE TIERE AUFNEHMEN (7 Minuten)
 * =============================================================
 *
 * Vor dem Tierheim stehen zwei neue Tiere.
 *
 * Fragt den Mitarbeiter mithilfe von Scanner nach
 * dem Namen des ersten neuen Tieres.
 *
 * Der Name darf aus mehreren Wörtern bestehen.
 *
 * Beispiel:
 *
 * Professor Schnurrbert
 *
 * Fragt anschließend:
 *
 * Ist das Tier geimpft? true/false
 *
 * Ein Tier darf nur aufgenommen werden, wenn:
 *
 * - Noch ein Platz im Tierheim frei ist.
 * - Das Tier geimpft ist.
 *
 * Verwendet eine if-Bedingung mit dem Operator &&.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * - Speichert den Namen am nächsten freien Index.
 * - Erhöht die Anzahl der aufgenommenen Tiere um 1.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei fehlender Impfung:
 *
 * "Aufnahme verweigert. Bitte zuerst zum Tierarzt."
 *
 * Wenn das Tierheim voll ist:
 *
 * "ERROR 507: Not enough animal storage."
 *
 * Wiederholt diesen Aufnahmevorgang für insgesamt
 * zwei neue Tiere mithilfe einer for-Schleife.
 *
 * HINWEIS:
 *
 * Die Variable mit der Anzahl der aufgenommenen Tiere
 * entspricht gleichzeitig dem nächsten freien Index,
 * solange die Tiere lückenlos gespeichert werden.
 *
 * ACHTUNG:
 *
 * Nach nextBoolean() müsst ihr den Zeilenrest entfernen,
 * bevor ihr erneut nextLine() verwendet.
 *
 * BEISPIEL:
 *
 * Name des neuen Tieres: Echo
 * Ist das Tier geimpft? true
 *
 * Echo wurde erfolgreich aufgenommen.
 * Belegte Plätze: 4/5
 *
 * Name des neuen Tieres: Darth Hamster
 * Ist das Tier geimpft? true
 *
 * Darth Hamster wurde erfolgreich aufgenommen.
 * Belegte Plätze: 5/5
 *
 * Günther: "Weitere Mitarbeiter für mein Imperium!"
 *
 * =============================================================
 * AUFGABE 3 - EIN TIER UMBENENNEN (5 Minuten)
 * =============================================================
 *
 * Günther hat beschlossen, dass einige Tiernamen
 * nicht professionell genug klingen.
 *
 * Der Mitarbeiter soll deshalb ein Tier umbenennen können.
 *
 * Gebt zunächst alle aufgenommenen Tiere mit ihrer
 * Platznummer aus.
 *
 * Beispiel:
 *
 * 1. Günther
 * 2. Mousse
 * 3. Loop
 * 4. Echo
 * 5. Darth Hamster
 *
 * Fragt den Mitarbeiter:
 *
 * Welches Tier möchtest du umbenennen?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die eingegebene Platznummer gültig ist.
 *
 * Eine gültige Platznummer liegt zwischen 1 und der
 * Anzahl der aufgenommenen Tiere.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt den bisherigen Namen aus.
 * - Fragt nach dem neuen Namen.
 * - Überschreibt das entsprechende Array-Element.
 * - Gebt den neuen Namen aus.
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Tier not found."
 *
 * ACHTUNG:
 *
 * Der Mitarbeiter zählt ab 1.
 * Java zählt ab 0.
 *
 * Die eingegebene Platznummer muss deshalb zuerst
 * in einen gültigen Array-Index umgerechnet werden.
 *
 * Denkt außerdem an die nextLine()-Falle nach nextInt().
 *
 * BEISPIEL:
 *
 * Welches Tier möchtest du umbenennen? 2
 *
 * Bisheriger Name: Mousse
 * Neuer Name: Lord Schuhvernichter
 *
 * Tier erfolgreich umbenannt!
 *
 * Günther: "Endlich eine vernünftige Berufsbezeichnung."
 *
 * =============================================================
 * AUFGABE 4 - DIE FUTTERBUCHHALTUNG (8 Minuten)
 * =============================================================
 *
 * Alle aufgenommenen Tiere benötigen Futter.
 *
 * Eine Futterportion kostet 2.50 Euro.
 *
 * Erstellt ein int-Array für die Anzahl der Futterportionen.
 *
 * Dieses Array soll genauso viele Plätze besitzen
 * wie das Array mit den Tiernamen.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index       Tiername       Futterportionen
 * -----------------------------------------
 *   0         Günther              5
 *   1         Mousse               3
 *   2         Loop                 1
 *   3         Echo                 2
 *   4         Darth Hamster        1
 *
 * Mithilfe des gleichen Index können wir auf den
 * Tiernamen und seine Futterportionen zugreifen.
 *
 * Erstellt eine for-Schleife, die alle aufgenommenen
 * Tiere durchläuft.
 *
 * Fragt bei jedem Tier:
 *
 * Wie viele Futterportionen benötigt [Tiername]?
 *
 * Speichert die eingegebene Anzahl im Futter-Array
 * am entsprechenden Index.
 *
 * Negative Futterportionen sind nicht erlaubt.
 *
 * Bei einer negativen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen 0 Portionen.
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche Futterportionen zusammenrechnet.
 *
 * Berechnet anschließend:
 *
 * Gesamtkosten = Gesamtportionen * Preis pro Portion
 *
 * Überprüft, ob das Tierheim genügend Guthaben besitzt.
 *
 * Wenn genügend Guthaben vorhanden ist:
 *
 * - Zieht die Futterkosten vom Guthaben ab.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Andernfalls:
 *
 * - Gebt eine Warnung aus.
 * - Das Guthaben bleibt unverändert.
 *
 * "ERROR 402: Günther hat das Budget aufgefressen."
 *
 * BEISPIEL:
 *
 * Wie viele Portionen benötigt Günther? 5
 * Wie viele Portionen benötigt Mousse? 3
 * Wie viele Portionen benötigt Loop? 1
 * Wie viele Portionen benötigt Echo? 2
 * Wie viele Portionen benötigt Darth Hamster? 1
 *
 * Gesamtportionen: 12
 * Futterkosten: 30.0 Euro
 * Restguthaben: 70.0 Euro
 *
 * =============================================================
 * AUFGABE 5 - DER TIERHEIMBERICHT (5 Minuten)
 * =============================================================
 *
 * Günther benötigt einen vollständigen Bericht für
 * die nächste Geschäftsführersitzung.
 *
 * Gebt mithilfe einer for-Schleife alle aufgenommenen
 * Tiere und ihre jeweiligen Futterportionen aus.
 *
 * Gebt anschließend folgende Informationen aus:
 *
 * - Gesamtkapazität des Tierheims
 * - Anzahl der aufgenommenen Tiere
 * - Anzahl der freien Plätze
 * - Gesamte Futterportionen
 * - Berechnete Futterkosten
 * - Verbleibendes Guthaben
 *
 * Wenn alle Plätze belegt sind, erscheint:
 *
 * "WARNUNG: Tierheim vollständig ausgelastet!"
 *
 * Andernfalls:
 *
 * "Weitere Tiere können aufgenommen werden."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *           SHELTER OS REPORT
 * ========================================
 *
 * Platz 1: Günther - 5 Portionen
 * Platz 2: Mousse - 3 Portionen
 * Platz 3: Loop - 1 Portion
 * Platz 4: Echo - 2 Portionen
 * Platz 5: Darth Hamster - 1 Portion
 *
 * ----------------------------------------
 *
 * Gesamtkapazität:      5
 * Aufgenommene Tiere:   5
 * Freie Plätze:        0
 *
 * Futterportionen:     12
 * Futterkosten:        30.0 Euro
 * Restguthaben:        70.0 Euro
 *
 * STATUS: TIERHEIM VOLL
 *
 * ========================================
 *
 * Günther: "Ich beantrage eine Gehaltserhöhung."
 * Mousse: "Wo Schuhe?"
 * Loop: "Backup erfolgreich erstellt."
 * Echo: "ERROR! ERROR! ERROR!"
 * Root: "Warum hat die Katze Administratorrechte?"
 *
 * =============================================================
 * BONUS 1 - DIE KATASTROPHE: DAS ARRAY IST VOLL
 * =============================================================
 *
 * Ein weiteres Tier steht vor der Tür.
 *
 * Es handelt sich um ein Kaninchen namens:
 *
 * Obi Wan Kaninobi
 *
 * Leider besitzt unser Array nur fünf Plätze.
 *
 * Günther beschließt, das Tierheim zu erweitern.
 *
 * Erstellt ein neues String-Array, das einen Platz
 * größer ist als das bisherige Array.
 *
 * Verwendet dafür die bisherige Array-Länge + 1.
 *
 * Kopiert mithilfe einer for-Schleife alle bisherigen
 * Tiernamen in das neue Array.
 *
 * Fügt Obi Wan Kaninobi am nächsten freien Platz hinzu.
 *
 * Erhöht die Anzahl der aufgenommenen Tiere.
 *
 * Weist anschließend das neue Array der bisherigen
 * Array-Variable zu.
 *
 * Da auch das Futter-Array zu klein geworden ist,
 * müsst ihr dieses ebenfalls vergrößern und kopieren.
 *
 * Fragt nach den Futterportionen des neuen Tieres.
 * Aktualisiert die Futterkosten und das Guthaben.
 * Bereits bezahlte Portionen dürfen nicht erneut
 * vom Guthaben abgezogen werden.
 *
 * Gebt den aktualisierten Tierheimbericht aus.
 *
 * Erwartetes Ergebnis:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * 1. Günther
 * 2. Mousse
 * 3. Loop
 * 4. Echo
 * 5. Darth Hamster
 * 6. Obi Wan Kaninobi
 *
 * Günther: "Die Expansion meines Imperiums hat begonnen."
 *
 * WICHTIG:
 *
 * Wir haben das ursprüngliche Array nicht vergrößert.
 *
 * Wir haben ein neues Array erstellt, die bisherigen
 * Werte kopiert und das alte Array ersetzt.
 *
 * =============================================================
 * BONUS 2 - DER VERSCHWUNDENE HAMSTER
 * =============================================================
 *
 * Loop ist verschwunden.
 *
 * Fragt den Benutzer nach einem Tiernamen.
 *
 * Durchsucht das Array mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase(), um die Namen
 * miteinander zu vergleichen.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn das gesuchte Tier gefunden wird:
 *
 * - Gebt seinen Namen aus.
 * - Gebt seinen Index aus.
 * - Gebt seine Platznummer aus.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn das Tier nach der Schleife nicht gefunden wurde:
 *
 * "ERROR 404: Animal not found."
 *
 * =============================================================
 * BONUS 3 - GÜNTHERS SONDERRECHTE
 * =============================================================
 *
 * Wenn bei der Futterberechnung das aktuelle Tier
 * Günther heißt, erhält es zwei zusätzliche Portionen.
 *
 * Diese müssen im Futter-Array gespeichert und bei
 * der Gesamtsumme berücksichtigt werden.
 *
 * Ausgabe:
 *
 * "CEO erkannt. Management-Bonus hinzugefügt."
 *
 * Wenn das aktuelle Tier Mousse heißt, erscheint:
 *
 * "WARNUNG: Bitte keine Schuhe als Futter verwenden."
 *
 * Wenn das aktuelle Tier Loop heißt, erscheint:
 *
 * "Hamsterrad erfolgreich übertaktet."
 *
 * =============================================================
 * BONUS 4 - WER FRISST AM MEISTEN?
 * =============================================================
 *
 * Findet mithilfe einer Schleife heraus, welches Tier
 * die meisten Futterportionen benötigt.
 *
 * Speichert dazu:
 *
 * - Die bisher höchste Anzahl an Futterportionen
 * - Den Index des entsprechenden Tieres
 *
 * Vergleicht bei jedem Schleifendurchlauf die aktuelle
 * Futtermenge mit der bisher höchsten Futtermenge.
 *
 * Bei einem Gleichstand gewinnt das erste Tier
 * mit der höchsten Futtermenge.
 *
 * Gebt am Ende den Namen und die Futtermenge aus.
 *
 * Beispiel:
 *
 * Gewinner der Thunfisch-Weltmeisterschaft:
 *
 * Günther mit 5 Portionen.
 *
 * Die Buchhaltung hat daraufhin gekündigt.
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - NORMALE AUFNAHME
 *
 * Beide neuen Tiere sind geimpft.
 *
 * Erwartung:
 * 5 belegte Plätze, 0 freie Plätze.
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - AUFNAHME VERWEIGERT
 *
 * Erstes Tier: nicht geimpft
 * Zweites Tier: geimpft
 *
 * Erwartung:
 * 4 belegte Plätze, 1 freier Platz.
 * Keine Lücke zwischen den gespeicherten Tieren.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - UNGÜLTIGE PLATZNUMMER
 *
 * Beim Umbenennen wird die Platznummer 99 eingegeben.
 *
 * Erwartung:
 * Fehlermeldung statt ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - NEGATIVE FUTTERMENGE
 *
 * Für ein Tier werden -5 Portionen eingegeben.
 *
 * Erwartung:
 * Fehlermeldung und 0 Portionen für dieses Tier.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - GÜNTHER ESKALIERT
 *
 * Günther benötigt 100 Portionen.
 *
 * Erwartung:
 * Futterkosten von mindestens 250 Euro.
 * Zu wenig Guthaben.
 * Das Guthaben bleibt bei 100 Euro.
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - EXAKTES BUDGET
 *
 * Alle Tiere benötigen zusammen 40 Portionen.
 *
 * Erwartung:
 * Futterkosten: 100 Euro.
 * Restguthaben: 0 Euro.
 * Einkauf erfolgreich.
 *
 * =============================================================
 * HINWEISE
 * =============================================================
 *
 * Ihr benötigt ausschließlich bisher behandelte Themen:
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Scanner
 * - Arrays
 * - Schleifen
 *
 * Ihr benötigt KEINE ArrayList.
 * Ihr benötigt KEINE selbst geschriebenen Methoden.
 * Ihr benötigt KEINE zusätzlichen Klassen.
 * Ihr benötigt KEINE Exception-Behandlung.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Verwendet .length, um die Kapazität eines Arrays
 * zu bestimmen.
 *
 * Unterscheidet zwischen der Kapazität eines Arrays
 * und der Anzahl der tatsächlich gespeicherten Tiere.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG!
 * =============================================================
 *
 * Günthers Projektanforderungen:
 *
 * - Keine Bugs
 * - Keine Meetings
 * - Keine Überstunden für die Geschäftsführung
 * - Unbegrenzter Thunfisch
 *
 * Mit freundlichen Grüßen
 *
 * Günther
 * Chief Executive Cat
 *
 * Mousse
 * Senior Shoe Destruction Engineer
 *
 * Loop
 * Head of Infinite Operations
 *
 * Echo
 * Automated Error Reporting System
 *
 * Root
 * Administrator mit eingeschränkten Katzenrechten
 *
 * =============================================================
 */
}
