package tag04.uebungen.arrays;

public class Zombies {
    /*
 * =============================================================
 * ÜBUNG: THE WALKING DEAD CODE - ARRAY APOCALYPSE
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
 * - Zusammengehörige Arrays
 * - Arrays kopieren und ersetzen
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Wir schreiben das Jahr 2035.
 *
 * Die Menschheit steht kurz vor dem Aussterben.
 *
 * Ein Entwickler hat am Freitag um 16:59 Uhr
 * ein ungetestetes Softwareupdate veröffentlicht.
 *
 * Seitdem hat sich ein Großteil der Bevölkerung
 * in Zombies verwandelt.
 *
 * Der aktuelle Zustand der Welt:
 *
 * - Das Internet ist ausgefallen.
 * - Stack Overflow ist nicht erreichbar.
 * - Zombies belagern sämtliche Supermärkte.
 * - Die letzte funktionierende Kaffeemaschine
 *   befindet sich in eurem Bunker.
 * - Einige Zombies arbeiten weiterhin im Management.
 *   Niemand hat bisher einen Unterschied bemerkt.
 *
 * Ihr habt einen kleinen Überlebensbunker gefunden.
 *
 * Leider wurde dessen Verwaltungssoftware von einem
 * Zombie entwickelt.
 *
 * Die Software besteht aus 47.000 Zeilen JavaScript
 * und einem Kommentar:
 *
 * "TODO: Fix later"
 *
 * Eure Aufgabe ist es, ein neues Verwaltungssystem
 * für die Überlebenden zu entwickeln.
 *
 * Projektname: ApocalypseOS
 * Betriebssystem: Zombie/Linux
 * Serverstandort: Bunker 404
 * Entwicklungszeit: 30 Minuten
 * Nahrungsvorrat: 50 Konservendosen
 * Internetverbindung: Nicht vorhanden
 * Motivation: Überleben
 *
 * =============================================================
 * AUFGABE 1 - DIE ÜBERLEBENDEN-DATENBANK (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens ZombieApocalypse
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Der Bunker besitzt insgesamt fünf Schlafplätze.
 *
 * Erstellt ein String-Array mit fünf Plätzen.
 *
 * Die ersten drei Plätze sind bereits belegt:
 *
 * Index 0: Rick Grimes
 * Index 1: Daryl Dixon
 * Index 2: Michonne
 * Index 3: Frei
 * Index 4: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der Überlebenden: 3    (int)
 * - Nahrungsvorrat: 50             (int)
 * - Bunkerbudget: 200.0            (double)
 *
 * Gebt alle vorhandenen Überlebenden mithilfe
 * einer for-Schleife aus.
 *
 * Achtet darauf, nur die tatsächlich belegten
 * Array-Plätze auszugeben.
 *
 * Berechnet außerdem die Anzahl der freien Schlafplätze.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *           APOCALYPSE OS 1.0
 * ========================================
 *
 * [OK] Überlebenden-Datenbank geladen
 * [OK] Bunkertür geschlossen
 * [OK] Konservendosen gefunden
 * [OK] Gummiente einsatzbereit
 * [ERROR] Internetverbindung nicht gefunden
 * [WARNUNG] Toilettenpapierbestand kritisch
 *
 * Registrierte Überlebende:
 *
 * 1. Rick Grimes
 * 2. Daryl Dixon
 * 3. Michonne
 *
 * Überlebende: 3
 * Gesamtkapazität: 5
 * Freie Schlafplätze: 2
 * Nahrungsvorrat: 50 Dosen
 *
 * =============================================================
 * AUFGABE 2 - NEUE ÜBERLEBENDE AUFNEHMEN (7 Minuten)
 * =============================================================
 *
 * Zwei unbekannte Personen stehen vor der Bunkertür.
 *
 * Fragt jede Person nach folgenden Informationen:
 *
 * - Vollständiger Name       (String)
 * - Alter                    (int)
 * - Beruf                    (String)
 * - Wurde gebissen?          (boolean)
 *
 * Eine Person darf in unserer fiktiven Zombie-Simulation
 * nur aufgenommen werden, wenn:
 *
 * - Ihr Alter größer als 0 ist.
 * - Sie nicht gebissen wurde.
 * - Noch ein Schlafplatz im Array verfügbar ist.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * - Speichert den Namen am nächsten freien Index.
 * - Erhöht die Anzahl der Überlebenden um 1.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Abhängig vom Beruf erscheint zusätzlich eine Meldung.
 *
 * Arzt:
 *
 * "Medizinische Versorgung freigeschaltet."
 *
 * Koch:
 *
 * "Konservendosen können jetzt professionell geöffnet werden."
 *
 * Java Entwickler:
 *
 * "IT-Abteilung erfolgreich wiederhergestellt."
 *
 * Manager:
 *
 * "WARNUNG: Unnötige Meetings wurden freigeschaltet."
 *
 * Alle anderen Berufe:
 *
 * "Willkommen im Team!"
 *
 * Verwendet equalsIgnoreCase() für die Berufsvergleiche.
 *
 * Wenn die Person gebissen wurde:
 *
 * "ACCESS DENIED!"
 * "Zombie-Modus möglicherweise aktiviert."
 *
 * Wenn der Bunker voll ist:
 *
 * "ERROR 507: Survivor storage exhausted."
 *
 * Bei einem ungültigen Alter:
 *
 * "ERROR: Ungültige Personendaten."
 *
 * Wiederholt den Aufnahmevorgang mithilfe einer
 * for-Schleife für insgesamt zwei Personen.
 *
 * ACHTUNG:
 *
 * Namen und Berufe dürfen aus mehreren Wörtern bestehen.
 *
 * Verwendet deshalb nextLine().
 *
 * Denkt an den Zeilenrest nach nextInt()
 * und nextBoolean().
 *
 * BEISPIEL:
 *
 * Name: Max Mustermann
 * Alter: 28
 * Beruf: Java Entwickler
 * Wurde gebissen? false
 *
 * ACCESS GRANTED!
 *
 * Max Mustermann wurde aufgenommen.
 * IT-Abteilung erfolgreich wiederhergestellt.
 *
 * Überlebende: 4/5
 *
 * Name: Zombie Bob
 * Alter: 42
 * Beruf: Projektmanager
 * Wurde gebissen? true
 *
 * ACCESS DENIED!
 *
 * Zombie Bob:
 *
 * "BRAAAAAAINS!"
 *
 * Bunkerpersonal:
 *
 * "Wir haben leider nur Java-Entwickler."
 *
 * =============================================================
 * AUFGABE 3 - DIE NEUE IDENTITÄT (5 Minuten)
 * =============================================================
 *
 * Während der Zombie-Apokalypse benötigen alle
 * Überlebenden möglichst coole Decknamen.
 *
 * Daryl Dixon möchte künftig
 * "Lord of the NullPointer" genannt werden.
 *
 * Entwickelt eine Möglichkeit, einen beliebigen
 * Überlebenden umzubenennen.
 *
 * Gebt zunächst alle registrierten Überlebenden
 * mit ihrer Mitgliedsnummer aus.
 *
 * Beispiel:
 *
 * 1. Rick Grimes
 * 2. Daryl Dixon
 * 3. Michonne
 * 4. Max Mustermann
 *
 * Fragt anschließend:
 *
 * Welcher Überlebende soll umbenannt werden?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die eingegebene Mitgliedsnummer
 * gültig ist.
 *
 * Sie muss zwischen 1 und der Anzahl der
 * registrierten Überlebenden liegen.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt den bisherigen Namen aus.
 * - Fragt nach dem neuen Decknamen.
 * - Überschreibt das entsprechende Array-Element.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Survivor not found."
 *
 * ACHTUNG:
 *
 * Mitgliedsnummern beginnen bei 1.
 * Array-Indizes beginnen bei 0.
 *
 * Rechnet die eingegebene Nummer entsprechend um.
 *
 * Denkt an die nextLine()-Falle nach nextInt().
 *
 * BEISPIEL:
 *
 * Mitgliedsnummer: 2
 *
 * Bisheriger Name: Daryl Dixon
 * Neuer Name: Lord of the NullPointer
 *
 * [OK] Identität erfolgreich geändert
 * [OK] Coolness um 300 Prozent erhöht
 * [WARNUNG] Zombies interessieren sich nicht dafür
 *
 * =============================================================
 * AUFGABE 4 - DIE KONSERVENDOSEN-BUCHHALTUNG (8 Minuten)
 * =============================================================
 *
 * Die Überlebenden benötigen Nahrung.
 *
 * Der Bunker besitzt noch 50 Konservendosen.
 *
 * Der Inhalt besteht hauptsächlich aus:
 *
 * - Bohnen
 * - Ravioli
 * - Thunfisch
 * - Weitere Bohnen
 * - Einer Dose mit unbekanntem Inhalt
 *   und einem Mindesthaltbarkeitsdatum von 1997
 *
 * Erstellt ein int-Array, in dem die benötigte
 * Anzahl an Konservendosen jedes Überlebenden
 * pro Tag gespeichert wird.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Array mit den Namen der Überlebenden.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index    Überlebender                 Dosen pro Tag
 * -----------------------------------------------------
 *   0      Rick Grimes                        3
 *   1      Lord of the NullPointer            4
 *   2      Michonne                           2
 *   3      Max Mustermann                     1
 *   4      null                               0
 *
 * Mithilfe des gleichen Index können wir auf
 * einen Überlebenden und seinen Nahrungsbedarf
 * zugreifen.
 *
 * Erstellt eine for-Schleife, die alle registrierten
 * Überlebenden durchläuft.
 *
 * Fragt bei jedem Überlebenden:
 *
 * Wie viele Konservendosen benötigt [Name] pro Tag?
 *
 * Speichert die Eingabe am entsprechenden Index
 * im Nahrungs-Array.
 *
 * Negative Werte sind nicht erlaubt.
 *
 * Bei einer negativen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen den Wert 0.
 *
 * "ERROR: Negative Ravioli existieren nicht."
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche benötigten Konservendosen pro Tag
 * zusammenrechnet.
 *
 * Fragt anschließend:
 *
 * Für wie viele Tage soll Nahrung eingeplant werden?
 *
 * Die Anzahl der Tage muss größer als 0 sein.
 *
 * Bei einer ungültigen Eingabe verwendet ihr
 * stattdessen einen Tag.
 *
 * Berechnet:
 *
 * Gesamtbedarf = Tagesbedarf * Anzahl der Tage
 *
 * Überprüft, ob der Nahrungsvorrat ausreicht.
 *
 * Bei ausreichendem Vorrat:
 *
 * - Zieht den Gesamtbedarf vom Nahrungsvorrat ab.
 * - Speichert die erfolgreiche Versorgung als boolean.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei zu wenig Nahrung:
 *
 * - Der Nahrungsvorrat bleibt unverändert.
 * - Die Versorgung gilt als nicht erfolgreich.
 * - Gebt eine Warnung aus.
 *
 * "ERROR 402: Insufficient Ravioli."
 * "Eine neue Plünderungsmission wird benötigt."
 *
 * BEISPIEL:
 *
 * Rick Grimes:              3 Dosen
 * Lord of the NullPointer:  4 Dosen
 * Michonne:                 2 Dosen
 * Max Mustermann:           1 Dose
 *
 * Tagesbedarf: 10 Dosen
 * Geplante Tage: 3
 * Gesamtbedarf: 30 Dosen
 * Verbleibender Vorrat: 20 Dosen
 *
 * =============================================================
 * AUFGABE 5 - DER ÜBERLEBENSBERICHT (5 Minuten)
 * =============================================================
 *
 * Rick benötigt einen vollständigen Bericht
 * über den Zustand des Bunkers.
 *
 * Gebt mithilfe einer for-Schleife alle Überlebenden
 * und ihren jeweiligen Nahrungsbedarf aus.
 *
 * Bestimmt zusätzlich den humoristischen
 * Konservenstatus jedes Überlebenden.
 *
 * -------------------------------------------------------------
 * Dosen pro Tag       Status
 * -------------------------------------------------------------
 * 7 oder mehr         Ravioli-Endgegner
 * 5 bis 6             Konservenvernichter
 * 3 bis 4             Professioneller Überlebender
 * 1 bis 2             Sparmodus
 * 0                   Nahrungsplanung vergessen
 * -------------------------------------------------------------
 *
 * Diese Kategorien sind frei erfundene Spielmechaniken
 * und keine echten Ernährungsempfehlungen.
 *
 * Verwendet if, else if und else.
 *
 * Gebt anschließend folgende Informationen aus:
 *
 * - Anzahl der Überlebenden
 * - Gesamtkapazität des Bunkers
 * - Anzahl der freien Schlafplätze
 * - Tagesbedarf an Konservendosen
 * - Anzahl der geplanten Tage
 * - Gesamtbedarf an Konservendosen
 * - Verbleibender Nahrungsvorrat
 * - Versorgung erfolgreich? Ja/Nein
 *
 * Der Bunker gilt in unserer Simulation als versorgt, wenn:
 *
 * - Mindestens drei Überlebende registriert sind.
 * - Die geplante Nahrungsversorgung erfolgreich war.
 * - Jeder Überlebende mindestens eine Dose pro Tag erhält.
 *
 * Verwendet dafür logische Operatoren und
 * bei Bedarf zusätzliche boolean-Variablen.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * "SURVIVAL SUCCESSFUL!"
 * "Die Menschheit hat eine weitere Chance."
 *
 * Andernfalls:
 *
 * "SURVIVAL FAILED!"
 * "Die Zombies haben das bessere Ressourcenmanagement."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *           BUNKER 404 - REPORT
 * ========================================
 *
 * 1. Rick Grimes
 *    Dosen pro Tag: 3
 *    Status: Professioneller Überlebender
 *
 * 2. Lord of the NullPointer
 *    Dosen pro Tag: 4
 *    Status: Professioneller Überlebender
 *
 * 3. Michonne
 *    Dosen pro Tag: 2
 *    Status: Sparmodus
 *
 * 4. Max Mustermann
 *    Dosen pro Tag: 1
 *    Status: Sparmodus
 *
 * ----------------------------------------
 *
 * Überlebende:          4
 * Gesamtkapazität:      5
 * Freie Schlafplätze:   1
 *
 * Tagesbedarf:         10 Dosen
 * Geplante Tage:        3
 * Gesamtbedarf:        30 Dosen
 * Restvorrat:          20 Dosen
 *
 * Versorgung erfolgreich: Ja
 *
 * SURVIVAL SUCCESSFUL!
 *
 * ========================================
 *
 * [OK] Überlebende registriert
 * [OK] Nahrung verteilt
 * [OK] Menschheit vorerst gerettet
 * [ERROR] WLAN weiterhin nicht verfügbar
 * [WARNUNG] Entwickler müssen Dokumentation
 *           auswendig lernen
 *
 * =============================================================
 * BONUS 1 - DER BUNKER IST VOLL
 * =============================================================
 *
 * Ein weiterer Überlebender erscheint vor dem Bunker.
 *
 * Name: Chuck Norris
 * Beruf: Chuck Norris
 * Wurde gebissen? false
 *
 * Die Zombies haben Angst, von ihm gebissen zu werden.
 *
 * Für Chuck Norris wird eine Ausnahme gemacht.
 * Er wird ohne weitere Aufnahmeprüfung registriert.
 *
 * Wenn noch ein Schlafplatz frei ist,
 * nehmt ihn direkt auf.
 *
 * Wenn das Array bereits vollständig belegt ist,
 * müsst ihr den Bunker erweitern.
 *
 * Erstellt ein neues String-Array, das einen Platz
 * größer ist als das bisherige Array.
 *
 * Verwendet dafür die bisherige Array-Länge + 1.
 *
 * Kopiert mithilfe einer for-Schleife alle bisherigen
 * Überlebenden in das neue Array.
 *
 * Weist das neue Array der bisherigen Array-Variable zu.
 *
 * Fügt Chuck Norris am nächsten freien Index hinzu.
 *
 * Erhöht die Anzahl der Überlebenden.
 *
 * Falls ihr das Nahrungs-Array bereits erstellt habt,
 * müsst ihr dieses ebenfalls vergrößern und kopieren,
 * sofern die Kapazität erhöht wurde.
 *
 * Chuck Norris beginnt mit 0 eingeplanten Konservendosen.
 * Seine Versorgung wird erst bei der nächsten Planung
 * berücksichtigt.
 *
 * Gebt alle Überlebenden und die neue Kapazität aus.
 *
 * BEISPIEL BEI EINEM VOLLEN BUNKER:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * 1. Rick Grimes
 * 2. Daryl Dixon
 * 3. Michonne
 * 4. Max Mustermann
 * 5. Sarah Connor
 * 6. Chuck Norris
 *
 * WICHTIG:
 *
 * Das ursprüngliche Array wurde nicht vergrößert.
 *
 * Ihr habt ein neues Array erstellt, die bisherigen
 * Werte kopiert und die Array-Variable neu zugewiesen.
 *
 * Chuck Norris benötigt kein größeres Array.
 * Das Array benötigt Chuck Norris.
 *
 * =============================================================
 * BONUS 2 - EIN ÜBERLEBENDER IST VERSCHWUNDEN
 * =============================================================
 *
 * Ein Überlebender wird vermisst.
 *
 * Zuletzt wurde er in der Nähe eines Supermarktes
 * mit reduziertem Konservenangebot gesehen.
 *
 * Fragt den Benutzer nach einem Namen.
 *
 * Durchsucht die belegten Plätze des Arrays
 * mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase() für den Vergleich.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn der Überlebende gefunden wurde:
 *
 * - Gebt seinen Namen aus.
 * - Gebt seinen Array-Index aus.
 * - Gebt seine Mitgliedsnummer aus.
 * - Gebt seinen Nahrungsbedarf aus, falls vorhanden.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn der Überlebende nicht gefunden wurde:
 *
 * "ERROR 404: Survivor not found."
 * "Bitte überprüfen Sie die Zombie-Datenbank."
 *
 * =============================================================
 * BONUS 3 - DIE PLÜNDERUNGSMISSION
 * =============================================================
 *
 * Die Nahrungsvorräte werden knapp.
 *
 * Erstellt ein String-Array mit fünf möglichen
 * Orten für eine virtuelle Sammelmission:
 *
 * Index 0: Supermarkt
 * Index 1: Krankenhaus
 * Index 2: Tankstelle
 * Index 3: Restaurant
 * Index 4: Informatik-Fakultät
 *
 * Erstellt zusätzlich ein int-Array mit der Anzahl
 * der dort verfügbaren Konservendosen:
 *
 * Index 0: 20
 * Index 1: 5
 * Index 2: 10
 * Index 3: 15
 * Index 4: 2
 *
 * Gebt alle Orte mit ihren Nummern aus.
 *
 * Fragt den Benutzer, welchen Ort er besuchen möchte.
 *
 * Überprüft, ob die eingegebene Nummer gültig ist.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt den Namen des ausgewählten Ortes aus.
 * - Gebt die gefundenen Konservendosen aus.
 * - Addiert die Dosen zum Nahrungsvorrat.
 * - Setzt den entsprechenden Wert im Array auf 0.
 *
 * Dadurch kann ein Ort nicht mehrfach geplündert werden.
 *
 * Wiederholt die Auswahl, bis der Benutzer 0 eingibt.
 *
 * BEISPIEL:
 *
 * Welchen Ort möchtest du besuchen? 1
 *
 * Supermarkt ausgewählt.
 * 20 Konservendosen gefunden!
 *
 * Welchen Ort möchtest du besuchen? 1
 *
 * Dieser Ort wurde bereits vollständig durchsucht.
 * 0 Konservendosen gefunden.
 *
 * Kein unendlicher Nahrungsvorrat durch einen Bug!
 *
 * =============================================================
 * BONUS 4 - DIE GESUNDHEITSDATENBANK
 * =============================================================
 *
 * Erstellt ein weiteres int-Array für die
 * virtuellen Lebenspunkte der Überlebenden.
 *
 * Das Array besitzt genauso viele Plätze
 * wie das Überlebenden-Array.
 *
 * Fragt jeden registrierten Überlebenden
 * nach seinen Lebenspunkten.
 *
 * Gültige Lebenspunkte liegen zwischen 0 und 100.
 *
 * Bei ungültigen Eingaben wird stattdessen
 * der Wert 0 gespeichert.
 *
 * Gebt anschließend alle Überlebenden mit
 * ihrem jeweiligen Gesundheitsstatus aus.
 *
 * -------------------------------------------------------------
 * Lebenspunkte        Status
 * -------------------------------------------------------------
 * 100                 Unzerstörbar
 * 75 bis 99           Einsatzbereit
 * 50 bis 74           Angeschlagen
 * 1 bis 49            Medikit benötigt
 * 0                   Game Over
 * -------------------------------------------------------------
 *
 * Findet zusätzlich heraus, welcher Überlebende
 * die wenigsten Lebenspunkte besitzt.
 *
 * Speichert dazu:
 *
 * - Die bisher niedrigste Anzahl an Lebenspunkten
 * - Den Index des entsprechenden Überlebenden
 *
 * Bei einem Gleichstand gewinnt der erste
 * Überlebende mit dem niedrigsten Wert.
 *
 * =============================================================
 * BONUS 5 - DIE ZOMBIE-ERKENNUNG
 * =============================================================
 *
 * Erstellt ein boolean-Array, in dem gespeichert wird,
 * ob ein Überlebender im Spiel infiziert ist.
 *
 * Das Array besitzt genauso viele Plätze
 * wie das Überlebenden-Array.
 *
 * Zu Beginn sind alle Werte false.
 *
 * Fragt für jeden Überlebenden:
 *
 * Ist [Name] infiziert? true/false
 *
 * Speichert die Eingabe am entsprechenden Index.
 *
 * Gebt anschließend alle Überlebenden und ihren
 * jeweiligen Status aus.
 *
 * Beispiel:
 *
 * Rick Grimes: Nicht infiziert
 * Daryl Dixon: Nicht infiziert
 * Michonne: Nicht infiziert
 * Max Mustermann: Infiziert
 *
 * Zählt mithilfe einer zusätzlichen int-Variable,
 * wie viele Personen infiziert sind.
 *
 * Wenn mindestens eine Person infiziert ist:
 *
 * "WARNING: ZOMBIE DETECTED!"
 * "Die virtuelle Quarantäne wurde aktiviert."
 *
 * Andernfalls:
 *
 * "BUNKER STATUS: SAFE"
 *
 * =============================================================
 * BONUS 6 - DER ZOMBIE VERLÄSST DAS ARRAY
 * =============================================================
 *
 * Ein infizierter Überlebender soll in unserer
 * Spielsimulation aus der Bunkerliste entfernt werden.
 *
 * Fragt den Benutzer nach der Mitgliedsnummer
 * des betroffenen Überlebenden.
 *
 * Überprüft, ob:
 *
 * - Die Mitgliedsnummer gültig ist.
 * - Der ausgewählte Überlebende infiziert ist.
 *
 * Diese Aufgabe setzt Bonus 5 voraus.
 *
 * Wenn beide Bedingungen erfüllt sind:
 *
 * - Verschiebt alle nachfolgenden Array-Elemente
 *   mithilfe einer for-Schleife einen Platz nach vorne.
 *
 * - Verschiebt auch alle dazugehörigen Werte
 *   in den anderen Überlebenden-Arrays.
 *
 * - Setzt den letzten bisher belegten Platz
 *   im String-Array auf null.
 *
 * - Setzt die dazugehörigen int-Werte auf 0
 *   und boolean-Werte auf false.
 *
 * - Verringert die Anzahl der Überlebenden um 1.
 *
 * - Berechnet den Tagesbedarf für die nächste
 *   Nahrungsplanung neu, falls vorhanden.
 *
 * Bereits verteilte Nahrung wird nicht zurückgebucht.
 *
 * BEISPIEL VORHER:
 *
 * Index 0: Rick Grimes
 * Index 1: Zombie Bob
 * Index 2: Michonne
 * Index 3: Daryl Dixon
 * Index 4: null
 *
 * BEISPIEL NACHHER:
 *
 * Index 0: Rick Grimes
 * Index 1: Michonne
 * Index 2: Daryl Dixon
 * Index 3: null
 * Index 4: null
 *
 * Anzahl der Überlebenden: 3
 * Gesamtkapazität: 5
 *
 * Das Array besitzt weiterhin dieselbe Länge.
 * Es wurde lediglich ein Element entfernt,
 * indem die Werte verschoben wurden.
 *
 * "Zombie successfully removed from database."
 *
 * =============================================================
 * BONUS 7 - DER SCHWARZMARKT
 * =============================================================
 *
 * Ein geheimnisvoller Händler erscheint vor dem Bunker.
 *
 * Erstellt ein String-Array mit folgenden Produkten:
 *
 * "Konservendose"
 * "Medikit"
 * "Taschenlampe"
 * "Batterien"
 * "Legendärer Kaffee"
 *
 * Erstellt ein dazugehöriges double-Array
 * mit folgenden Preisen:
 *
 * 5.0
 * 40.0
 * 25.0
 * 10.0
 * 100.0
 *
 * Gebt alle Produkte mit ihren Preisen aus.
 *
 * Fragt den Benutzer:
 *
 * Welches Produkt möchtest du kaufen?
 * Wie viele Exemplare möchtest du kaufen?
 *
 * Überprüft, ob:
 *
 * - Die Produktauswahl gültig ist.
 * - Die Anzahl größer als 0 ist.
 * - Das Bunkerbudget ausreicht.
 *
 * Berechnet die Gesamtkosten.
 *
 * Bei erfolgreichem Einkauf:
 *
 * - Zieht die Kosten vom Bunkerbudget ab.
 * - Gebt das gekaufte Produkt und die Menge aus.
 * - Wenn Konservendosen gekauft wurden,
 *   erhöht den Nahrungsvorrat entsprechend.
 *
 * Andere Produkte werden in dieser vereinfachten
 * Aufgabe nur auf dem Kaufbeleg ausgegeben.
 *
 * Bei zu wenig Geld:
 *
 * "ERROR 402: Apocalypse inflation detected."
 *
 * Der legendäre Kaffee kostet 100 Euro,
 * weil selbst während einer Zombie-Apokalypse
 * Entwickler ohne Kaffee nicht funktionieren.
 *
 * =============================================================
 * BONUS 8 - DAS INTERAKTIVE BUNKER-MENÜ
 * =============================================================
 *
 * Erweitert das Programm um ein Menü.
 *
 * Das Menü soll immer wieder angezeigt werden,
 * bis der Benutzer die Option 0 auswählt.
 *
 * ========================================
 *             APOCALYPSE OS
 * ========================================
 *
 * 1. Überlebende anzeigen
 * 2. Überlebende aufnehmen
 * 3. Überlebende umbenennen
 * 4. Überlebende suchen
 * 5. Nahrungsbericht anzeigen
 * 6. Plünderungsmission starten
 * 7. Gesundheitsstatus anzeigen
 * 8. Zombie-Erkennung starten
 * 9. Schwarzmarkt besuchen
 * 0. Bunkerverwaltung beenden
 *
 * ========================================
 *
 * Verwendet eine while- oder do-while-Schleife.
 *
 * Beim Anzeigen des Nahrungsberichts darf die
 * Nahrung nicht erneut vom Vorrat abgezogen werden.
 *
 * Bereits geplünderte Orte dürfen keine neuen
 * Konservendosen enthalten.
 *
 * Wenn das Überlebenden-Array erweitert wird,
 * müssen alle dazugehörigen Arrays ebenfalls
 * erweitert werden.
 *
 * Bei Auswahl 0:
 *
 * "SHUTTING DOWN APOCALYPSE OS..."
 * "SAVING SURVIVOR DATABASE..."
 * "LOCKING BUNKER..."
 * "BACKUP SUCCESSFUL..."
 *
 * "Windows installiert Update 1 von 847."
 *
 * Zombies vor der Tür:
 *
 * "BRAAAAAAINS!"
 *
 * Windows:
 *
 * "Bitte schalten Sie Ihren Computer nicht aus."
 *
 * =============================================================
 * BONUS 9 - DAS GEHEIME ENDE
 * =============================================================
 *
 * Eine kleine Katze erscheint vor dem Bunker.
 *
 * Name: Günther
 * Beruf: Geschäftsführer
 * Spezialfähigkeit: Weltherrschaft
 * Nahrung: Thunfisch
 *
 * Wenn sich ein Überlebender mit dem Namen
 * "Günther" im Array befindet UND der Nahrungsvorrat
 * mindestens 100 Konservendosen beträgt,
 * erscheint folgende Meldung:
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * Günther hat die Zombie-Apokalypse beendet.
 *
 * Seine erste Amtshandlung:
 *
 * - Zombies werden als unbezahlte Praktikanten eingestellt.
 * - Rick übernimmt die Personalabteilung.
 * - Mousse erhält sämtliche Schuhe der Überlebenden.
 * - Loop verwaltet den Bunker-Server.
 * - Echo übernimmt das Frühwarnsystem.
 * - Thunfisch wird zur offiziellen Weltwährung.
 *
 * Die Menschheit wurde gerettet.
 *
 * Allerdings muss sie jetzt für Günther arbeiten.
 *
 * Ob das wirklich eine Verbesserung ist,
 * bleibt Gegenstand wissenschaftlicher Untersuchungen.
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - DER VOLLE BUNKER
 *
 * Beide Bewerber besitzen ein gültiges Alter
 * und wurden nicht gebissen.
 *
 * Erwartung:
 *
 * 5 Überlebende
 * 0 freie Schlafplätze
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - ZOMBIE BOB
 *
 * Erster Bewerber:
 *
 * Name: Zombie Bob
 * Alter: 42
 * Beruf: Manager
 * Gebissen: true
 *
 * Zweiter Bewerber:
 *
 * Name: Sarah Connor
 * Alter: 35
 * Beruf: Java Entwickler
 * Gebissen: false
 *
 * Erwartung:
 *
 * Zombie Bob wird abgelehnt.
 * Sarah Connor wird aufgenommen.
 *
 * 4 Überlebende
 * 1 freier Schlafplatz
 * Keine Lücke im Array.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - DER NICHT EXISTIERENDE ÜBERLEBENDE
 *
 * Beim Umbenennen wird die Mitgliedsnummer 99 eingegeben.
 *
 * Erwartung:
 *
 * ERROR 404: Survivor not found.
 *
 * Keine ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - NEGATIVE RAVIOLI
 *
 * Ein Überlebender benötigt -5 Konservendosen.
 *
 * Erwartung:
 *
 * Fehlermeldung.
 * Im Nahrungs-Array wird 0 gespeichert.
 * Die Versorgung gilt nicht als vollständig.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - DER ERFOLGREICHE BUNKER
 *
 * Überlebende: 5
 *
 * Dosen pro Tag:
 *
 * Rick Grimes:    3
 * Daryl Dixon:    4
 * Michonne:       2
 * Sarah Connor:   3
 * Max Mustermann: 2
 *
 * Geplante Tage: 3
 *
 * Erwartung:
 *
 * Tagesbedarf: 14 Dosen
 * Gesamtbedarf: 42 Dosen
 * Restvorrat: 8 Dosen
 *
 * SURVIVAL SUCCESSFUL!
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - DIE RAVIOLI-KRISE
 *
 * Überlebende: 5
 * Jeder benötigt 5 Dosen pro Tag.
 * Geplante Tage: 3
 *
 * Erwartung:
 *
 * Tagesbedarf: 25 Dosen
 * Gesamtbedarf: 75 Dosen
 * Restvorrat: 50 Dosen
 *
 * ERROR 402: Insufficient Ravioli.
 *
 * SURVIVAL FAILED!
 *
 * -------------------------------------------------------------
 *
 * TEST 7 - EXAKTER NAHRUNGSVORRAT
 *
 * Überlebende: 5
 * Jeder benötigt 2 Dosen pro Tag.
 * Geplante Tage: 5
 *
 * Erwartung:
 *
 * Tagesbedarf: 10 Dosen
 * Gesamtbedarf: 50 Dosen
 * Restvorrat: 0 Dosen
 *
 * Versorgung erfolgreich.
 *
 * SURVIVAL SUCCESSFUL!
 *
 * -------------------------------------------------------------
 *
 * TEST 8 - DER BUNKER WIRD ERWEITERT
 *
 * Alle fünf Schlafplätze sind bereits belegt.
 *
 * Chuck Norris wird über Bonus 1 aufgenommen.
 *
 * Erwartung:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 * Überlebende: 6
 *
 * Alle bisherigen Überlebenden bleiben erhalten.
 *
 * -------------------------------------------------------------
 *
 * TEST 9 - DER UNENDLICHE RAVIOLI-GLITCH
 *
 * Der Supermarkt wird zweimal durchsucht.
 *
 * Ursprünglicher Inhalt: 20 Konservendosen
 *
 * Erwartung:
 *
 * Erster Besuch: +20 Dosen
 * Zweiter Besuch: +0 Dosen
 *
 * Kein unendlicher Nahrungsvorrat.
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
 * Ihr benötigt KEINE Waffen.
 * Ihr benötigt KEINEN echten Atombunker.
 * Ihr benötigt KEINE 500 Konservendosen im Keller.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * bei Zahleneingaben tatsächlich Zahlen eingibt.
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
 * Aufgaben mit Nahrungswerten setzen Aufgabe 4 voraus,
 * sofern diese Werte nicht als optional gekennzeichnet sind.
 *
 * =============================================================
 * VIEL ERFOLG, ÜBERLEBENDE!
 * =============================================================
 *
 * Die goldenen Regeln der Zombie-Apokalypse:
 *
 * 1. Niemals Strings mit == vergleichen.
 *
 * 2. Niemals einen ungültigen Array-Index betreten.
 *
 * 3. Niemals ohne Backup die Zivilisation verlassen.
 *
 * 4. Niemals einem Zombie Administratorrechte geben.
 *
 * 5. Niemals die letzte Dose Ravioli wegwerfen.
 *
 * 6. Niemals eine Endlosschleife ohne Ausstieg starten.
 *
 * 7. Niemals freitags um 16:59 Uhr deployen.
 *
 * =============================================================
 *
 * Die vollständige Zombie-Java-Serie:
 *
 * Staffel 1: The Walking Variables
 * Staffel 2: Fear the Walking Array
 * Staffel 3: The Walking Loop
 * Staffel 4: Dead Methods
 * Staffel 5: Rise of the Objects
 * Staffel 6: Return of the NullPointerException
 *
 * =============================================================
 *
 * [OK] Java detected
 * [OK] Scanner initialized
 * [OK] Arrays allocated
 * [OK] Survivors loaded
 * [OK] Ravioli detected
 * [OK] Rubber duck connected
 * [ERROR] Rubber duck infected
 * [WARNUNG] Zombies approaching...
 *
 * KEEP CALM AND COMPILE.
 *
 * =============================================================
 */
}
