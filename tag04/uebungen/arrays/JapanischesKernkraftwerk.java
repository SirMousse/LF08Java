package tag04.uebungen.arrays;

public class JapanischesKernkraftwerk {
    /*
 * =============================================================
 * ÜBUNG: NIPPON REACTOR OS - DAS ARRAY DES GRAUENS
 * =============================================================
 *
 * Bearbeitungszeit: ca. 30 Minuten
 *
 * LERNZIELE:
 *
 * - Arrays erstellen und befüllen
 * - Array-Elemente auslesen und verändern
 * - Array-Länge und Indizes verstehen
 * - Benutzereingaben mit Scanner
 * - Variablen und Datentypen
 * - Bedingungen und logische Operatoren
 * - Einfache for-Schleifen
 * - Berechnungen mit Variablen
 * - Zusammengehörige Arrays
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Willkommen bei NullPointer Energy Japan!
 *
 * Ihr arbeitet in einem fiktiven japanischen Kernkraftwerk,
 * irgendwo zwischen Tokio und dem nächsten Godzilla-Angriff.
 *
 * Das Kraftwerk besitzt modernste Technologie:
 *
 * - Einen Computer mit Windows XP
 * - Einen Drucker aus dem Jahr 1998
 * - Einen Taschenrechner mit Solarzellen
 * - Eine Gummiente zur Fehlerdiagnose
 * - Einen Kaffeeautomaten mit Administratorrechten
 *
 * Der bisherige Systemadministrator hat versehentlich
 * die Mitarbeiterdatenbank gelöscht.
 *
 * Er wollte eigentlich nur Minecraft installieren.
 *
 * Das Backup befindet sich auf einer Diskette,
 * die Godzilla gestern verschluckt hat.
 *
 * Die Geschäftsführung hat deshalb beschlossen,
 * dass ihr ein neues Verwaltungssystem entwickeln müsst.
 *
 * Projektname: NIPPON REACTOR OS
 * Unternehmen: NullPointer Energy Japan
 * Projektbudget: 50.000 Yen
 * Entwicklungszeit: 30 Minuten
 * Kaffeevorrat: Kritisch
 *
 * Sämtliche technischen Werte und Regeln dieser Aufgabe
 * sind frei erfundene Spielmechaniken.
 *
 * Das Programm verwaltet ausschließlich eine fiktive
 * Trainingssimulation und keine echten Kraftwerksanlagen.
 *
 * =============================================================
 * AUFGABE 1 - DIE MITARBEITER-DATENBANK (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens ReactorOS
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Der virtuelle Kontrollraum besitzt fünf Arbeitsplätze.
 *
 * Erstellt ein String-Array mit fünf Plätzen.
 *
 * Die ersten drei Plätze sind bereits belegt:
 *
 * Index 0: Takeshi Tanaka
 * Index 1: Yuki Nakamura
 * Index 2: Hiroshi Sato
 * Index 3: Frei
 * Index 4: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der Mitarbeiter: 3    (int)
 * - Unternehmensbudget: 50000.0  (double)
 * - Godzilla gesichtet: false     (boolean)
 *
 * Gebt alle vorhandenen Mitarbeiter mithilfe
 * einer for-Schleife aus.
 *
 * Achtet darauf, nur die tatsächlich belegten
 * Array-Plätze auszugeben.
 *
 * Berechnet außerdem die Anzahl der freien Plätze.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *          NIPPON REACTOR OS 1.0
 * ========================================
 *
 * [OK] Windows XP gestartet
 * [OK] Mitarbeiterdatenbank geladen
 * [OK] Gummiente einsatzbereit
 * [OK] Godzilla nicht gefunden
 * [ERROR] Windows-Lizenz abgelaufen
 *
 * Aktuelle Mitarbeiter:
 *
 * 1. Takeshi Tanaka
 * 2. Yuki Nakamura
 * 3. Hiroshi Sato
 *
 * Mitarbeiter: 3
 * Kapazität: 5
 * Freie Plätze: 2
 *
 * =============================================================
 * AUFGABE 2 - NEUE MITARBEITER EINSTELLEN (7 Minuten)
 * =============================================================
 *
 * Zwei neue Bewerber möchten im virtuellen
 * Kontrollraum arbeiten.
 *
 * Fragt jeden Bewerber nach folgenden Informationen:
 *
 * - Vollständiger Name             (String)
 * - Alter                          (int)
 * - Kennt Java?                    (boolean)
 * - Hat das Simulatortraining
 *   abgeschlossen?                 (boolean)
 *
 * Ein Bewerber wird nur aufgenommen, wenn:
 *
 * - Er mindestens 18 Jahre alt ist.
 * - Er Java kennt.
 * - Er das Simulatortraining abgeschlossen hat.
 * - Noch ein Platz im Array verfügbar ist.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * - Speichert den Namen am nächsten freien Index.
 * - Erhöht die Anzahl der Mitarbeiter um 1.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei einer abgelehnten Aufnahme:
 *
 * "ACCESS DENIED!"
 * "Bitte zuerst das Tutorial abschließen."
 *
 * Wenn kein Platz mehr verfügbar ist:
 *
 * "ERROR 507: Control room storage exhausted."
 *
 * Wiederholt den Aufnahmevorgang mithilfe
 * einer for-Schleife für insgesamt zwei Bewerber.
 *
 * ACHTUNG:
 *
 * Der vollständige Name darf aus mehreren Wörtern
 * bestehen.
 *
 * Verwendet deshalb nextLine().
 *
 * Denkt an den Zeilenrest nach nextBoolean().
 *
 * BEISPIEL:
 *
 * Name: Akira Yamamoto
 * Alter: 28
 * Kennt Java? true
 * Simulatortraining abgeschlossen? true
 *
 * ACCESS GRANTED!
 *
 * Akira Yamamoto wurde eingestellt.
 *
 * Mitarbeiter: 4/5
 *
 * Name: Godzilla
 * Alter: 70
 * Kennt Java? false
 * Simulatortraining abgeschlossen? false
 *
 * ACCESS DENIED!
 *
 * "Ihre Qualifikationen entsprechen leider
 *  nicht unserem Anforderungsprofil."
 *
 * =============================================================
 * AUFGABE 3 - MITARBEITERDATEN KORRIGIEREN (5 Minuten)
 * =============================================================
 *
 * Die Personalabteilung hat festgestellt,
 * dass ein Mitarbeiter falsch registriert wurde.
 *
 * Entwickelt eine Möglichkeit, einen Mitarbeiternamen
 * nachträglich zu ändern.
 *
 * Gebt zunächst alle Mitarbeiter mit ihrer
 * Mitarbeiternummer aus.
 *
 * Beispiel:
 *
 * 1. Takeshi Tanaka
 * 2. Yuki Nakamura
 * 3. Hiroshi Sato
 * 4. Akira Yamamoto
 *
 * Fragt anschließend:
 *
 * Welcher Mitarbeiter soll bearbeitet werden?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die eingegebene Mitarbeiternummer
 * gültig ist.
 *
 * Sie muss zwischen 1 und der Anzahl der
 * registrierten Mitarbeiter liegen.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt den bisherigen Namen aus.
 * - Fragt nach dem neuen Namen.
 * - Überschreibt das entsprechende Array-Element.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Employee not found."
 *
 * ACHTUNG:
 *
 * Mitarbeiternummern beginnen bei 1.
 * Array-Indizes beginnen bei 0.
 *
 * Rechnet die eingegebene Nummer entsprechend um.
 *
 * Denkt an die nextLine()-Falle nach nextInt().
 *
 * BEISPIEL:
 *
 * Mitarbeiternummer: 3
 *
 * Bisheriger Name: Hiroshi Sato
 * Neuer Name: Hiroshi Sato Senior
 *
 * [OK] Mitarbeiterdaten aktualisiert
 * [OK] Datenbank synchronisiert
 * [OK] Kein Neustart erforderlich
 *
 * Windows XP:
 *
 * "Möchten Sie trotzdem neu starten?"
 *
 * =============================================================
 * AUFGABE 4 - DIE KOFFEIN-BUCHHALTUNG (8 Minuten)
 * =============================================================
 *
 * Die Mitarbeiter haben eine lange Trainingsschicht
 * vor sich.
 *
 * Ohne Kaffee funktioniert hier gar nichts.
 *
 * Erstellt ein int-Array, in dem die Anzahl der
 * getrunkenen Kaffees jedes Mitarbeiters gespeichert wird.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Array mit den Mitarbeiternamen.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index       Mitarbeiter           Kaffee
 * -----------------------------------------
 *   0         Takeshi Tanaka           5
 *   1         Yuki Nakamura            3
 *   2         Hiroshi Sato Senior      8
 *   3         Akira Yamamoto           4
 *   4         null                     0
 *
 * Mithilfe des gleichen Index können wir auf
 * einen Mitarbeiter und seinen Kaffeeverbrauch zugreifen.
 *
 * Eine Tasse Kaffee kostet 150 Yen.
 *
 * Erstellt eine for-Schleife, die alle registrierten
 * Mitarbeiter durchläuft.
 *
 * Fragt bei jedem Mitarbeiter:
 *
 * Wie viele Kaffees hat [Name] getrunken?
 *
 * Speichert die Eingabe am entsprechenden Index
 * im Kaffee-Array.
 *
 * Negative Werte sind nicht erlaubt.
 *
 * Bei einer negativen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen den Wert 0.
 *
 * "ERROR: Negative Kaffees sind physikalisch
 *  und emotional nicht akzeptabel."
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche getrunkenen Kaffees zusammenrechnet.
 *
 * Berechnet anschließend:
 *
 * Gesamtkosten = Gesamtanzahl Kaffee * 150
 *
 * Überprüft, ob das Unternehmensbudget ausreicht.
 *
 * Bei ausreichendem Budget:
 *
 * - Zieht die Kaffeekosten vom Budget ab.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei zu wenig Budget:
 *
 * - Das Budget bleibt unverändert.
 * - Gebt eine Warnung aus.
 *
 * "ERROR 402: Insufficient caffeine funding."
 *
 * BEISPIEL:
 *
 * Wie viele Kaffees hat Takeshi Tanaka getrunken? 5
 * Wie viele Kaffees hat Yuki Nakamura getrunken? 3
 * Wie viele Kaffees hat Hiroshi Sato Senior getrunken? 8
 * Wie viele Kaffees hat Akira Yamamoto getrunken? 4
 *
 * Gesamtanzahl Kaffee: 20
 * Kaffeekosten: 3000.0 Yen
 * Restbudget: 47000.0 Yen
 *
 * =============================================================
 * AUFGABE 5 - DER KONTROLLRAUMBERICHT (5 Minuten)
 * =============================================================
 *
 * Die Geschäftsführung benötigt einen vollständigen
 * Mitarbeiterbericht.
 *
 * Gebt mithilfe einer for-Schleife alle Mitarbeiter
 * und ihren jeweiligen Kaffeeverbrauch aus.
 *
 * Bestimmt zusätzlich den humoristischen Koffeinstatus
 * jedes Mitarbeiters.
 *
 * Die folgenden Kategorien sind reine Spielmechanik
 * und keine medizinische Bewertung.
 *
 * -------------------------------------------------------------
 * Anzahl Kaffee       Status
 * -------------------------------------------------------------
 * 10 oder mehr        USB-C Schnelllademodus
 * 7 bis 9             Menschlicher Quantencomputer
 * 4 bis 6             Turbo-Modus
 * 1 bis 3             Standardbetrieb
 * 0                   Energiesparmodus
 * -------------------------------------------------------------
 *
 * Verwendet if, else if und else.
 *
 * Gebt anschließend folgende Informationen aus:
 *
 * - Anzahl der Mitarbeiter
 * - Gesamtkapazität
 * - Anzahl der freien Plätze
 * - Gesamtanzahl Kaffee
 * - Gesamte Kaffeekosten
 * - Verbleibendes Unternehmensbudget
 *
 * Wenn alle Arbeitsplätze belegt sind:
 *
 * "STATUS: Kontrollraum vollständig besetzt."
 *
 * Andernfalls:
 *
 * "WARNUNG: Weitere Mitarbeiter benötigt."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *          NIPPON REACTOR OS REPORT
 * ========================================
 *
 * 1. Takeshi Tanaka
 *    Kaffee: 5
 *    Status: Turbo-Modus
 *
 * 2. Yuki Nakamura
 *    Kaffee: 3
 *    Status: Standardbetrieb
 *
 * 3. Hiroshi Sato Senior
 *    Kaffee: 8
 *    Status: Menschlicher Quantencomputer
 *
 * 4. Akira Yamamoto
 *    Kaffee: 4
 *    Status: Turbo-Modus
 *
 * ----------------------------------------
 *
 * Mitarbeiter:         4
 * Gesamtkapazität:     5
 * Freie Plätze:        1
 *
 * Kaffee insgesamt:   20
 * Kaffeekosten:     3000.0 Yen
 * Restbudget:     47000.0 Yen
 *
 * WARNUNG: Weitere Mitarbeiter benötigt.
 *
 * ========================================
 *
 * [OK] Mitarbeiterbericht erstellt
 * [OK] Kaffeebuchhaltung abgeschlossen
 * [OK] Godzilla weiterhin nicht gefunden
 * [ERROR] Drucker benötigt Cyan
 *
 * Warum benötigt ein Schwarz-Weiß-Drucker Cyan?
 *
 * Niemand weiß es.
 *
 * =============================================================
 * BONUS 1 - DER KONTROLLRAUM IST VOLL
 * =============================================================
 *
 * Ein weiterer Mitarbeiter möchte eingestellt werden.
 *
 * Sein Name lautet:
 *
 * Professor Dr. Sushi Nakamoto
 *
 * Er ist Experte für:
 *
 * - Java
 * - Linux
 * - Gummienten-Debugging
 * - Sushi-basierte Softwarearchitektur
 *
 * Wenn noch ein Arbeitsplatz frei ist,
 * nehmt ihn direkt auf.
 *
 * Wenn das Array vollständig belegt ist,
 * müsst ihr die Mitarbeiterdatenbank erweitern.
 *
 * Erstellt ein neues String-Array, das einen Platz
 * größer ist als das bisherige Array.
 *
 * Verwendet dafür die bisherige Array-Länge + 1.
 *
 * Kopiert mithilfe einer for-Schleife alle bisherigen
 * Mitarbeiternamen in das neue Array.
 *
 * Weist das neue Array der bisherigen Array-Variable zu.
 *
 * Fügt Professor Dr. Sushi Nakamoto am nächsten
 * freien Index hinzu.
 *
 * Erhöht die Anzahl der Mitarbeiter.
 *
 * Falls das Array vergrößert wurde, müsst ihr auch
 * das Kaffee-Array vergrößern und kopieren.
 *
 * Der neue Mitarbeiter beginnt mit 0 Kaffees.
 *
 * Gebt alle Mitarbeiter und die neue Kapazität aus.
 *
 * WICHTIG:
 *
 * Das ursprüngliche Array wurde nicht vergrößert.
 *
 * Ihr habt ein neues Array erstellt und die
 * bisherigen Werte hineinkopiert.
 *
 * Erwartetes Ergebnis bei einem vollen Array:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * [OK] Kontrollraum erweitert
 * [OK] Mitarbeiter hinzugefügt
 * [ERROR] Neuer Bürostuhl nicht im Budget
 *
 * =============================================================
 * BONUS 2 - DER VERSCHWUNDENE MITARBEITER
 * =============================================================
 *
 * Takeshi Tanaka ist verschwunden.
 *
 * Zuletzt wurde er in der Nähe des Kaffeeautomaten
 * gesehen.
 *
 * Fragt den Benutzer nach einem Mitarbeiternamen.
 *
 * Durchsucht das Array mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase() für den Vergleich.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn der Mitarbeiter gefunden wurde:
 *
 * - Gebt seinen Namen aus.
 * - Gebt seinen Index aus.
 * - Gebt seine Mitarbeiternummer aus.
 * - Gebt seinen Kaffeeverbrauch aus.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn der Mitarbeiter nicht gefunden wurde:
 *
 * "ERROR 404: Employee not found."
 * "Bitte überprüfen Sie den nächsten Ramen-Laden."
 *
 * =============================================================
 * BONUS 3 - DER GODZILLA-ALARM
 * =============================================================
 *
 * Unser fiktiver Simulator besitzt ein eigenes
 * Godzilla-Frühwarnsystem.
 *
 * Fragt den Benutzer:
 *
 * Wurde Godzilla gesichtet? true/false
 *
 * Speichert die Eingabe in der bereits vorhandenen
 * boolean-Variable.
 *
 * Wenn Godzilla gesichtet wurde:
 *
 * Fragt zusätzlich nach seiner aktuellen Stimmung.
 *
 * 1. Entspannt
 * 2. Hungrig
 * 3. Hat seinen Java-Code nicht kompilieren können
 *
 * Verwendet Bedingungen, um die passende
 * Simulationsmeldung auszugeben.
 *
 * OPTION 1:
 *
 * "Godzilla befindet sich im Urlaubsmodus."
 *
 * OPTION 2:
 *
 * "Godzilla möchte 500 Portionen Ramen bestellen."
 *
 * OPTION 3:
 *
 * "KAJU ERROR: Compilation failed."
 * "Godzilla benötigt dringend eine Gummiente."
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Kaiju mood not found."
 *
 * Wenn Godzilla nicht gesichtet wurde:
 *
 * "STATUS: Keine riesigen Echsen im Simulator."
 *
 * =============================================================
 * BONUS 4 - DIE KAFFEE-WELTMEISTERSCHAFT
 * =============================================================
 *
 * Findet mithilfe einer for-Schleife heraus,
 * welcher Mitarbeiter die meisten Kaffees getrunken hat.
 *
 * Speichert dazu:
 *
 * - Die bisher höchste Anzahl Kaffee
 * - Den Index des entsprechenden Mitarbeiters
 *
 * Vergleicht bei jedem Schleifendurchlauf die
 * aktuelle Anzahl mit dem bisherigen Maximum.
 *
 * Bei einem Gleichstand gewinnt der erste Mitarbeiter
 * mit der höchsten Anzahl.
 *
 * Gebt anschließend den Gewinner aus.
 *
 * ========================================
 *           CAFFEINE EMPLOYEE AWARD
 * ========================================
 *
 * Gewinner: Hiroshi Sato Senior
 * Kaffee: 8
 *
 * Virtueller Preis:
 *
 * Eine goldene Kaffeetasse
 * und ein zusätzlicher Urlaubstag.
 *
 * ========================================
 *
 * =============================================================
 * BONUS 5 - DIE RAMEN-KANTINE
 * =============================================================
 *
 * Die Mitarbeiter benötigen auch etwas zu essen.
 *
 * Erstellt ein weiteres int-Array, in dem die Anzahl
 * der bestellten Ramen-Portionen gespeichert wird.
 *
 * Das Array besitzt genauso viele Plätze
 * wie das Mitarbeiter-Array.
 *
 * Eine Portion Ramen kostet 800 Yen.
 *
 * Fragt jeden Mitarbeiter nach der gewünschten
 * Anzahl an Ramen-Portionen.
 *
 * Negative Werte werden durch 0 ersetzt.
 *
 * Berechnet:
 *
 * - Gesamtanzahl Ramen
 * - Gesamtkosten Ramen
 * - Gesamtkosten Kaffee und Ramen
 * - Verbleibendes Unternehmensbudget
 *
 * Überprüft vor dem Bezahlen, ob das verbleibende
 * Budget für die Ramen-Bestellung ausreicht.
 *
 * Bereits bezahlte Kaffees dürfen nicht erneut
 * vom Budget abgezogen werden.
 *
 * Wenn ein Mitarbeiter namens Günther registriert ist,
 * erscheint zusätzlich:
 *
 * "CEO erkannt!"
 * "Ramen werden durch Thunfisch ersetzt."
 *
 * =============================================================
 * BONUS 6 - DER ADMINISTRATOR-LOGIN
 * =============================================================
 *
 * Bevor das Verwaltungssystem gestartet wird,
 * soll ein Passwort abgefragt werden.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * Sushi1337
 *
 * Groß- und Kleinschreibung müssen berücksichtigt werden.
 *
 * Der Benutzer besitzt maximal drei Versuche.
 *
 * Verwendet eine Schleife und eine boolean-Variable.
 *
 * Bei korrektem Passwort:
 *
 * "ACCESS GRANTED!"
 * "Willkommen bei NullPointer Energy Japan."
 *
 * Beendet die Passwortabfrage sofort.
 *
 * Bei falschem Passwort:
 *
 * "ACCESS DENIED!"
 *
 * Gebt die verbleibenden Versuche aus.
 *
 * Wenn alle Versuche verbraucht wurden,
 * darf das Verwaltungssystem nicht gestartet werden.
 *
 * "ACCOUNT LOCKED!"
 * "Die Gummiente wurde informiert."
 *
 * Hinweis:
 *
 * Das fest eingetragene Passwort dient nur dieser Übung.
 * In echten Anwendungen werden Passwörter nicht
 * auf diese Weise im Quellcode gespeichert.
 *
 * =============================================================
 * BONUS 7 - DAS INTERAKTIVE REACTOR-OS-MENÜ
 * =============================================================
 *
 * Erweitert das Programm um ein Menü.
 *
 * Das Menü soll immer wieder angezeigt werden,
 * bis der Benutzer die Option 0 auswählt.
 *
 * ========================================
 *           NIPPON REACTOR OS
 * ========================================
 *
 * 1. Mitarbeiter anzeigen
 * 2. Mitarbeiter einstellen
 * 3. Mitarbeiterdaten ändern
 * 4. Mitarbeiter suchen
 * 5. Kaffeebericht anzeigen
 * 6. Unternehmensbudget anzeigen
 * 7. Godzilla-Simulation starten
 * 0. Programm beenden
 *
 * ========================================
 *
 * Verwendet eine while- oder do-while-Schleife.
 *
 * Beim Anzeigen des Kaffeeberichts dürfen die
 * Kaffeekosten nicht erneut abgezogen werden.
 *
 * Bei Auswahl 0:
 *
 * "SHUTTING DOWN NIPPON REACTOR OS..."
 * "SAVING EMPLOYEE DATABASE..."
 * "BACKUP SUCCESSFUL..."
 *
 * "Windows installiert Update 1 von 847."
 * "Bitte schalten Sie Ihren Computer nicht aus."
 *
 * =============================================================
 * BONUS 8 - DAS GEHEIME ENDE
 * =============================================================
 *
 * Wenn ein Mitarbeiter mit dem Namen "Godzilla"
 * aufgenommen wurde UND das Godzilla-Simulationsflag
 * auf true steht, erscheint:
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * Godzilla wurde zum neuen Geschäftsführer ernannt.
 *
 * Seine erste Amtshandlung:
 *
 * - Alle Meetings werden abgeschafft.
 * - Alle Drucker werden durch Gummienten ersetzt.
 * - Die Kantine serviert ausschließlich Ramen.
 * - JavaScript wird aus dem Unternehmen verbannt.
 *
 * Günther aus dem Tierheim NullPointer wird
 * stellvertretender Geschäftsführer.
 *
 * Die Weltherrschaft ist nur noch eine Frage der Zeit.
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - ERFOLGREICHE EINSTELLUNG
 *
 * Beide Bewerber sind mindestens 18 Jahre alt,
 * kennen Java und haben das Simulatortraining beendet.
 *
 * Erwartung:
 *
 * 5 Mitarbeiter
 * 0 freie Plätze
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - DER UNQUALIFIZIERTE BEWERBER
 *
 * Erster Bewerber:
 *
 * Alter: 25
 * Kennt Java: false
 * Simulatortraining abgeschlossen: true
 *
 * Zweiter Bewerber:
 *
 * Alter: 30
 * Kennt Java: true
 * Simulatortraining abgeschlossen: true
 *
 * Erwartung:
 *
 * Erster Bewerber wird abgelehnt.
 * Zweiter Bewerber wird aufgenommen.
 *
 * 4 Mitarbeiter
 * 1 freier Platz
 * Keine Lücke im Array.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - DER NICHT EXISTIERENDE MITARBEITER
 *
 * Beim Ändern eines Mitarbeiternamens wird
 * die Mitarbeiternummer 99 eingegeben.
 *
 * Erwartung:
 *
 * ERROR 404: Employee not found.
 *
 * Keine ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - NEGATIVER KAFFEE
 *
 * Ein Mitarbeiter gibt -5 Kaffees ein.
 *
 * Erwartung:
 *
 * Fehlermeldung.
 * Im Array wird 0 gespeichert.
 * Status: Energiesparmodus.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - DER NORMALE ARBEITSTAG
 *
 * Mitarbeiter: 5
 *
 * Kaffeeverbrauch:
 *
 * Mitarbeiter 1: 5
 * Mitarbeiter 2: 3
 * Mitarbeiter 3: 8
 * Mitarbeiter 4: 4
 * Mitarbeiter 5: 2
 *
 * Erwartung:
 *
 * Kaffee insgesamt: 22
 * Kaffeekosten: 3300.0 Yen
 * Restbudget: 46700.0 Yen
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - DIE KAFFEE-INFLATION
 *
 * Alle Mitarbeiter geben zusammen 400 Kaffees ein.
 *
 * Erwartung:
 *
 * Kaffeekosten: 60000.0 Yen
 * Restbudget: 50000.0 Yen
 *
 * ERROR 402: Insufficient caffeine funding.
 *
 * -------------------------------------------------------------
 *
 * TEST 7 - EXAKTES BUDGET
 *
 * Setzt zum Testen das Startbudget auf 3000 Yen.
 *
 * Alle Mitarbeiter geben zusammen 20 Kaffees ein.
 *
 * Erwartung:
 *
 * Kaffeekosten: 3000.0 Yen
 * Restbudget: 0.0 Yen
 *
 * Bestellung erfolgreich.
 *
 * -------------------------------------------------------------
 *
 * TEST 8 - GODZILLA HAT EINEN BUG
 *
 * Godzilla gesichtet: true
 * Stimmung: 3
 *
 * Erwartung:
 *
 * KAJU ERROR: Compilation failed.
 * Godzilla benötigt dringend eine Gummiente.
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
 * - Logische Operatoren
 * - Scanner
 * - Arrays
 * - Schleifen
 * - Stringvergleiche
 *
 * Ihr benötigt KEINE ArrayList.
 * Ihr benötigt KEINE selbst geschriebenen Methoden.
 * Ihr benötigt KEINE zusätzlichen Klassen.
 * Ihr benötigt KEINE Exception-Behandlung.
 * Ihr benötigt KEINE Kenntnisse der Kernphysik.
 * Ihr benötigt KEINEN echten Reaktor.
 * Ihr benötigt KEINE Lizenz für Windows XP.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Achtet besonders auf:
 *
 * - Array-Indizes beginnen bei 0.
 * - .length liefert die Kapazität des Arrays.
 * - Nicht jeder Array-Platz muss belegt sein.
 * - Arrays besitzen eine feste Länge.
 * - Zusammengehörige Werte besitzen denselben Index.
 * - Strings werden mit equals() verglichen.
 * - nextLine() nach numerischen Eingaben beachten.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 *
 * =============================================================
 * VIEL ERFOLG, ENGINEERS!
 * =============================================================
 *
 * Die goldenen Regeln von NullPointer Energy Japan:
 *
 * 1. Niemals Strings mit == vergleichen.
 *
 * 2. Niemals einen ungültigen Array-Index verwenden.
 *
 * 3. Niemals ohne Backup arbeiten.
 *
 * 4. Niemals freitags deployen.
 *
 * 5. Niemals Godzilla Administratorrechte geben.
 *
 * 6. Niemals den Kaffeeautomaten vom Strom trennen.
 *
 * 7. Niemals auf "Alle Updates installieren" klicken,
 *    wenn in fünf Minuten Feierabend ist.
 *
 * =============================================================
 *
 * [OK] Java detected
 * [OK] Scanner initialized
 * [OK] Arrays allocated
 * [OK] Rubber duck connected
 * [OK] Ramen available
 * [ERROR] Godzilla is typing...
 *
 * HAPPY CODING!
 *
 * =============================================================
 */
}
