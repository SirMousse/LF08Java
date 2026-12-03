package tag04.uebungen.arrays;

public class HerrDerRinge {
    /*
 * =============================================================
 * ÜBUNG: DER HERR DER RINGE - DIE GEFÄHRTEN DES ARRAYS
 * =============================================================
 *
 * Bearbeitungszeit: ca. 30 Minuten
 *
 * Ein Array, sie zu knechten,
 * sie alle zu finden,
 * ins Java zu treiben
 * und ewig an Indizes zu binden.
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
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Der Eine Ring wurde gefunden.
 *
 * Sauron sammelt seine Armeen in Mordor.
 * Saruman hat seine Firewall deaktiviert.
 * Gandalf hat sein Administratorpasswort vergessen.
 * Gimli weigert sich, mit einem Elben zusammenzuarbeiten.
 * Frodo möchte eigentlich nur nach Hause.
 *
 * Beim Rat von Elrond wurde beschlossen, eine Gruppe
 * von Gefährten zusammenzustellen.
 *
 * Leider wurde die bisherige Gefährtenverwaltung
 * in einer Excel-Datei gespeichert.
 *
 * Pippin hat diese versehentlich gelöscht.
 *
 * Gandalf:
 *
 * "Ein Narr von einem Tuk!
 *  Wir hätten Versionsverwaltung verwenden sollen!"
 *
 * Eure Aufgabe ist es, ein neues Verwaltungssystem
 * für die Gefährten von Mittelerde zu entwickeln.
 *
 * Projektname: MiddleEarthOS
 * Betriebssystem: Gandalf/Linux
 * Serverstandort: Bruchtal
 * Sicherheitsstatus: YOU SHALL NOT PASS
 *
 * =============================================================
 * AUFGABE 1 - DIE GEFÄHRTEN-DATENBANK (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Mittelerde
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Die Gemeinschaft des Rings soll insgesamt
 * neun Gefährten aufnehmen können.
 *
 * Erstellt ein String-Array mit neun Plätzen.
 *
 * Die ersten sechs Plätze sind bereits belegt:
 *
 * Index 0: Frodo
 * Index 1: Sam
 * Index 2: Gandalf
 * Index 3: Aragorn
 * Index 4: Legolas
 * Index 5: Gimli
 * Index 6: Frei
 * Index 7: Frei
 * Index 8: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der Gefährten: 6       (int)
 * - Reiseguthaben: 200.0          (double)
 * - Preis pro Mahlzeit: 2.0       (double)
 *
 * Gebt alle vorhandenen Gefährten mithilfe einer
 * for-Schleife aus.
 *
 * Achtet darauf, nur die tatsächlich belegten
 * Array-Plätze auszugeben.
 *
 * Berechnet die Anzahl der freien Plätze.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *          MIDDLE EARTH OS 1.0
 * ========================================
 *
 * [OK] Bruchtal-Server gestartet
 * [OK] Gefährten-Datenbank geladen
 * [OK] Einer Ring erkannt
 * [WARNUNG] Zweites Frühstück nicht gefunden
 *
 * Aktuelle Gefährten:
 *
 * 1. Frodo
 * 2. Sam
 * 3. Gandalf
 * 4. Aragorn
 * 5. Legolas
 * 6. Gimli
 *
 * Gefährten: 6
 * Kapazität: 9
 * Freie Plätze: 3
 *
 * =============================================================
 * AUFGABE 2 - NEUE GEFÄHRTEN AUFNEHMEN (7 Minuten)
 * =============================================================
 *
 * Drei weitere Abenteurer möchten sich der
 * Gemeinschaft des Rings anschließen.
 *
 * Fragt jeden Bewerber nach folgenden Informationen:
 *
 * - Name                         (String)
 * - Alter                        (int)
 * - Volk                         (String)
 * - Bereit für die Reise?        (boolean)
 *
 * Erlaubte Völker:
 *
 * - Hobbit
 * - Mensch
 * - Elb
 * - Zwerg
 * - Zauberer
 *
 * Groß- und Kleinschreibung sollen beim Volk
 * keine Rolle spielen.
 *
 * Ein Bewerber wird nur aufgenommen, wenn:
 *
 * - Er mindestens 18 Jahre alt ist.
 * - Er einem erlaubten Volk angehört.
 * - Er bereit für die Reise ist.
 * - Noch ein Platz im Array verfügbar ist.
 *
 * Diese Altersgrenze ist eine vereinfachte Spielregel
 * für unsere Simulation.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * - Speichert den Namen am nächsten freien Index.
 * - Erhöht die Anzahl der Gefährten um 1.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei einer abgelehnten Aufnahme:
 *
 * "YOU SHALL NOT PASS!"
 *
 * Wenn kein Platz mehr verfügbar ist:
 *
 * "ERROR 507: Fellowship storage exhausted."
 *
 * Wiederholt den Aufnahmevorgang mithilfe einer
 * for-Schleife für insgesamt drei Bewerber.
 *
 * ACHTUNG:
 *
 * Denkt an die nextLine()-Falle nach nextInt()
 * und nextBoolean().
 *
 * BEISPIEL:
 *
 * Name: Merry
 * Alter: 36
 * Volk: Hobbit
 * Bereit für die Reise? true
 *
 * Merry wurde erfolgreich aufgenommen.
 *
 * Gefährten: 7/9
 *
 * Name: Sauron
 * Alter: 5000
 * Volk: Dunkler Herrscher
 * Bereit für die Reise? true
 *
 * YOU SHALL NOT PASS!
 *
 * Gandalf:
 *
 * "Netter Versuch, Sauron."
 *
 * =============================================================
 * AUFGABE 3 - EINEN GEFÄHRTEN UMBENENNEN (5 Minuten)
 * =============================================================
 *
 * Gandalf ist nach einem kleinen Zwischenfall
 * mit einem Balrog zurückgekehrt.
 *
 * Er möchte seinen Namen von "Gandalf"
 * zu "Gandalf der Weiße" ändern.
 *
 * Entwickelt eine Funktionalität, mit der der Benutzer
 * einen beliebigen Gefährten umbenennen kann.
 *
 * Gebt zunächst alle Gefährten mit ihrer Nummer aus.
 *
 * Beispiel:
 *
 * 1. Frodo
 * 2. Sam
 * 3. Gandalf
 * 4. Aragorn
 * 5. Legolas
 * 6. Gimli
 *
 * Fragt anschließend:
 *
 * Welcher Gefährte soll umbenannt werden?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die eingegebene Nummer gültig ist.
 *
 * Die Nummer muss zwischen 1 und der Anzahl
 * der aufgenommenen Gefährten liegen.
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
 * "ERROR 404: Companion not found."
 *
 * ACHTUNG:
 *
 * Gefährtennummern beginnen bei 1.
 * Array-Indizes beginnen bei 0.
 *
 * Rechnet die eingegebene Nummer entsprechend um.
 *
 * BEISPIEL:
 *
 * Gefährtennummer: 3
 *
 * Bisheriger Name: Gandalf
 * Neuer Name: Gandalf der Weiße
 *
 * [OK] Gefährte erfolgreich aktualisiert.
 * [OK] Zauberer-Update installiert.
 * [OK] Gandalf 2.0 gestartet.
 *
 * =============================================================
 * AUFGABE 4 - DIE VERPFLEGUNG DER GEFÄHRTEN (8 Minuten)
 * =============================================================
 *
 * Die Reise nach Mordor dauert mehrere Tage.
 *
 * Die Gefährten benötigen ausreichend Verpflegung.
 *
 * Besonders die Hobbits bestehen auf:
 *
 * - Frühstück
 * - Zweites Frühstück
 * - Elf-Uhr-Imbiss
 * - Mittagessen
 * - Nachmittagstee
 * - Abendessen
 * - Nachtmahl
 *
 * Erstellt ein int-Array, in dem die Anzahl der
 * täglichen Mahlzeiten jedes Gefährten gespeichert wird.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Array mit den Gefährtennamen.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index       Gefährte              Mahlzeiten
 * ------------------------------------------------
 *   0         Frodo                     7
 *   1         Sam                       7
 *   2         Gandalf der Weiße         3
 *   3         Aragorn                   3
 *   4         Legolas                   2
 *   5         Gimli                     5
 *
 * Mithilfe des gleichen Index können wir auf
 * einen Gefährten und seine Mahlzeiten zugreifen.
 *
 * Fragt zunächst nach der Anzahl der Reisetage.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Bei einer ungültigen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Verwendet stattdessen einen Reisetag.
 *
 * Erstellt anschließend eine for-Schleife,
 * die alle aufgenommenen Gefährten durchläuft.
 *
 * Fragt bei jedem Gefährten:
 *
 * Wie viele Mahlzeiten benötigt [Name] pro Tag?
 *
 * Speichert die Eingabe am entsprechenden Index
 * im Mahlzeiten-Array.
 *
 * Negative Werte sind nicht erlaubt.
 *
 * Bei einer negativen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen 0 Mahlzeiten.
 *
 * "ERROR: Negative Kartoffeln existieren nicht."
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche täglichen Mahlzeiten zusammenrechnet.
 *
 * Berechnet anschließend:
 *
 * Gesamtmahlzeiten = Mahlzeiten pro Tag * Reisetage
 *
 * Gesamtkosten = Gesamtmahlzeiten * Preis pro Mahlzeit
 *
 * Eine Mahlzeit kostet 2 Goldstücke.
 *
 * Überprüft, ob das Reiseguthaben ausreicht.
 *
 * Bei ausreichendem Guthaben:
 *
 * - Zieht die Kosten vom Guthaben ab.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei zu wenig Guthaben:
 *
 * - Das Guthaben bleibt unverändert.
 * - Gebt eine Warnung aus.
 *
 * "ERROR 402: Insufficient potato funding."
 *
 * Sam:
 *
 * "Kartoffeln! Kochen, stampfen, in die Suppe tun!"
 *
 * BEISPIEL:
 *
 * Reisetage: 3
 *
 * Frodo: 7 Mahlzeiten
 * Sam: 7 Mahlzeiten
 * Gandalf der Weiße: 3 Mahlzeiten
 * Aragorn: 3 Mahlzeiten
 * Legolas: 2 Mahlzeiten
 * Gimli: 5 Mahlzeiten
 *
 * Mahlzeiten pro Tag: 27
 * Gesamtmahlzeiten: 81
 * Gesamtkosten: 162.0 Goldstücke
 * Restguthaben: 38.0 Goldstücke
 *
 * =============================================================
 * AUFGABE 5 - DER REISEBERICHT (5 Minuten)
 * =============================================================
 *
 * Elrond benötigt einen vollständigen Bericht,
 * bevor die Gemeinschaft Bruchtal verlassen darf.
 *
 * Gebt mithilfe einer for-Schleife alle Gefährten
 * und ihre täglichen Mahlzeiten aus.
 *
 * Bestimmt zusätzlich den Verpflegungsstatus
 * jedes Gefährten.
 *
 * -------------------------------------------------------------
 * Mahlzeiten pro Tag       Status
 * -------------------------------------------------------------
 * 7 oder mehr              Hobbit Premium
 * 5 bis 6                  Zwergen-All-Inclusive
 * 3 bis 4                  Standard-Abenteurer
 * 1 bis 2                  Elbischer Minimalismus
 * 0                        Saurons Diätprogramm
 * -------------------------------------------------------------
 *
 * Verwendet if, else if und else.
 *
 * Gebt anschließend folgende Informationen aus:
 *
 * - Anzahl der Gefährten
 * - Gesamtkapazität
 * - Anzahl der freien Plätze
 * - Anzahl der Reisetage
 * - Mahlzeiten pro Tag
 * - Gesamtmahlzeiten
 * - Gesamtkosten
 * - Verbleibendes Guthaben
 *
 * Die Gemeinschaft ist bereit für die Reise, wenn:
 *
 * - Alle neun Gefährten aufgenommen wurden.
 * - Die Verpflegung erfolgreich bezahlt wurde.
 * - Jeder Gefährte mindestens eine Mahlzeit pro Tag erhält.
 *
 * Verwendet dafür logische Operatoren und
 * bei Bedarf zusätzliche boolean-Variablen.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * "MISSION STARTED: ROAD TO MORDOR!"
 *
 * Andernfalls:
 *
 * "MISSION DELAYED!"
 * "Gandalf muss erneut ein Meeting einberufen."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *          FELLOWSHIP STATUS REPORT
 * ========================================
 *
 * 1. Frodo
 *    Mahlzeiten: 7
 *    Status: Hobbit Premium
 *
 * 2. Sam
 *    Mahlzeiten: 7
 *    Status: Hobbit Premium
 *
 * 3. Gandalf der Weiße
 *    Mahlzeiten: 3
 *    Status: Standard-Abenteurer
 *
 * 4. Aragorn
 *    Mahlzeiten: 3
 *    Status: Standard-Abenteurer
 *
 * 5. Legolas
 *    Mahlzeiten: 2
 *    Status: Elbischer Minimalismus
 *
 * 6. Gimli
 *    Mahlzeiten: 5
 *    Status: Zwergen-All-Inclusive
 *
 * ----------------------------------------
 *
 * Gefährten:            6
 * Gesamtkapazität:      9
 * Freie Plätze:         3
 *
 * Reisetage:            3
 * Mahlzeiten pro Tag:  27
 * Gesamtmahlzeiten:    81
 * Gesamtkosten:       162.0 Goldstücke
 * Restguthaben:        38.0 Goldstücke
 *
 * MISSION DELAYED!
 *
 * ========================================
 *
 * Frodo: "Ich wünschte, der Ring wäre nie zu mir gekommen."
 * Sam: "Haben wir genug Kartoffeln?"
 * Gimli: "Und meine Axt!"
 * Legolas: "Ein rotes Sonnenlicht steigt auf."
 * Gandalf: "Wir brauchen noch drei Gefährten."
 *
 * =============================================================
 * BONUS 1 - DAS ARRAY IST VOLL
 * =============================================================
 *
 * Ein unerwarteter Bewerber erscheint in Bruchtal.
 *
 * Es handelt sich um Günther, die Katze aus dem
 * Tierheim NullPointer.
 *
 * Name: Günther der Graue
 * Volk: Katze
 * Beruf: Dunkler Geschäftsführer
 * Spezialfähigkeit: Weltherrschaft
 *
 * Elrond beschließt, für Günther eine Ausnahme
 * von den normalen Aufnahmeregeln zu machen.
 *
 * Wenn noch ein Platz frei ist, nehmt ihn direkt auf.
 *
 * Wenn das Array bereits voll ist, müsst ihr
 * ein größeres Array erstellen.
 *
 * Erstellt ein neues String-Array, das einen Platz
 * größer ist als das bisherige Array.
 *
 * Verwendet die bisherige Array-Länge + 1.
 *
 * Kopiert mithilfe einer for-Schleife alle bisherigen
 * Gefährten in das neue Array.
 *
 * Weist das neue Array der bisherigen Array-Variable zu.
 *
 * Fügt Günther am nächsten freien Index hinzu.
 *
 * Erhöht die Anzahl der Gefährten.
 *
 * Falls das Array vergrößert wurde, müsst ihr auch
 * das Mahlzeiten-Array vergrößern und kopieren.
 *
 * Günther beginnt mit 0 geplanten Mahlzeiten.
 * Seine Verpflegung wird erst später berechnet.
 *
 * Gebt alle Gefährten und die neue Kapazität aus.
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
 * Alte Kapazität: 9
 * Neue Kapazität: 10
 *
 * Günther:
 *
 * "Warum sollte ich den Ring zerstören,
 *  wenn ich ihn selbst benutzen kann?"
 *
 * =============================================================
 * BONUS 2 - WO IST FRODO?
 * =============================================================
 *
 * Frodo hat den Ring aufgesetzt und ist verschwunden.
 *
 * Fragt den Benutzer nach einem Gefährtennamen.
 *
 * Durchsucht das Array mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase() für den Vergleich.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn der Gefährte gefunden wurde:
 *
 * - Gebt seinen Namen aus.
 * - Gebt seinen Index aus.
 * - Gebt seine Gefährtennummer aus.
 * - Gebt seine täglichen Mahlzeiten aus.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn der Gefährte nicht gefunden wurde:
 *
 * "ERROR 404: Hobbit not found."
 *
 * Wenn Frodo gefunden wurde:
 *
 * "Ring detected. Invisible mode disabled."
 *
 * =============================================================
 * BONUS 3 - DIE TORE VON MORIA
 * =============================================================
 *
 * Die Gemeinschaft erreicht die Tore von Moria.
 *
 * Die Tür ist verschlossen.
 *
 * Auf der Tür steht:
 *
 * "Sprich Freund und tritt ein."
 *
 * Fragt den Benutzer nach dem Passwort.
 *
 * Das korrekte Passwort lautet:
 *
 * Mellon
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Der Benutzer besitzt maximal drei Versuche.
 *
 * Verwendet eine Schleife und eine boolean-Variable.
 *
 * Bei korrektem Passwort:
 *
 * "ACCESS GRANTED!"
 * "Die Tore von Moria öffnen sich."
 *
 * Beendet die Passwortabfrage sofort.
 *
 * Bei falschem Passwort:
 *
 * "YOU SHALL NOT PASS!"
 *
 * Gebt die verbleibenden Versuche aus.
 *
 * Wenn alle Versuche verbraucht wurden:
 *
 * "ACCOUNT LOCKED!"
 *
 * Gandalf:
 *
 * "Ich bin seit mehreren tausend Jahren Zauberer
 *  und scheitere an einem Passwort."
 *
 * =============================================================
 * BONUS 4 - DER WETTBEWERB ZWISCHEN LEGOLAS UND GIMLI
 * =============================================================
 *
 * Erstellt ein weiteres int-Array für die Punkte
 * einer simulierten Kampfmission.
 *
 * Das Array besitzt genauso viele Plätze
 * wie das Gefährten-Array.
 *
 * Fragt jeden Gefährten nach seinen Missionspunkten.
 *
 * Negative Punkte werden durch 0 ersetzt.
 *
 * Findet anschließend mithilfe einer Schleife heraus,
 * welcher Gefährte die meisten Punkte erzielt hat.
 *
 * Speichert dazu:
 *
 * - Die bisher höchste Punktzahl
 * - Den Index des entsprechenden Gefährten
 *
 * Bei einem Gleichstand gewinnt der erste Gefährte
 * mit der höchsten Punktzahl.
 *
 * Gebt den Gewinner aus.
 *
 * ========================================
 *          HERO OF MIDDLE EARTH
 * ========================================
 *
 * Gewinner: Legolas
 * Missionspunkte: 42
 *
 * Gimli:
 *
 * "Der zählt trotzdem nur als einer!"
 *
 * ========================================
 *
 * =============================================================
 * BONUS 5 - DIE HOBBIT-FUTTERFLATRATE
 * =============================================================
 *
 * Während der Verpflegungsberechnung sollen bestimmte
 * Gefährten Sonderbehandlungen erhalten.
 *
 * Frodo, Sam, Merry und Pippin:
 *
 * Erhalten mindestens sieben Mahlzeiten pro Tag.
 *
 * Wenn weniger als sieben eingegeben wurden,
 * erhöht die Anzahl automatisch auf sieben.
 *
 * Ausgabe:
 *
 * "WARNUNG: Zweites Frühstück fehlt!"
 * "Mahlzeiten automatisch korrigiert."
 *
 * Gimli:
 *
 * Erhält eine zusätzliche Mahlzeit.
 *
 * "Und meine Kartoffeln!"
 *
 * Legolas:
 *
 * "Elbischer Stoffwechsel aktiviert."
 *
 * Gandalf:
 *
 * "Ein Zauberer isst niemals zu spät."
 * "Er isst genau dann, wenn er es beabsichtigt."
 *
 * Berücksichtigt alle Änderungen im Mahlzeiten-Array
 * und bei der Berechnung der Gesamtkosten.
 *
 * Verwendet equalsIgnoreCase() für die Namensvergleiche.
 *
 * =============================================================
 * BONUS 6 - DER EINE RING
 * =============================================================
 *
 * Erstellt ein boolean-Array, das speichert,
 * welcher Gefährte den Einen Ring besitzt.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Gefährten-Array.
 *
 * Zu Beginn besitzt nur Frodo den Ring.
 *
 * Alle anderen Gefährten besitzen keinen Ring.
 *
 * Fragt den Benutzer, welchem Gefährten der Ring
 * übergeben werden soll.
 *
 * Überprüft, ob die eingegebene Gefährtennummer
 * gültig ist.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Setzt alle Werte im Ring-Array auf false.
 * - Setzt den ausgewählten Platz auf true.
 *
 * Dadurch kann immer nur ein Gefährte gleichzeitig
 * den Einen Ring besitzen.
 *
 * Gebt anschließend alle Gefährten aus.
 *
 * Beispiel:
 *
 * Frodo: false
 * Sam: true
 * Gandalf: false
 * Aragorn: false
 * Legolas: false
 * Gimli: false
 *
 * Aktueller Ringträger: Sam
 *
 * Wenn Günther der Graue den Ring erhält:
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * "Mittelerde wurde erfolgreich übernommen."
 * "Sauron wurde zum Praktikanten degradiert."
 * "Thunfisch ist jetzt die offizielle Währung."
 *
 * =============================================================
 * BONUS 7 - DAS INTERAKTIVE MITTELERDE-MENÜ
 * =============================================================
 *
 * Erweitert das Programm um ein Menü.
 *
 * Das Menü soll immer wieder angezeigt werden,
 * bis der Benutzer die Option 0 auswählt.
 *
 * ========================================
 *            MIDDLE EARTH OS
 * ========================================
 *
 * 1. Gefährten anzeigen
 * 2. Gefährten aufnehmen
 * 3. Gefährten umbenennen
 * 4. Gefährten suchen
 * 5. Verpflegungsbericht anzeigen
 * 6. Reiseguthaben anzeigen
 * 7. Ringträger anzeigen
 * 0. Mittelerde verlassen
 *
 * ========================================
 *
 * Verwendet eine while- oder do-while-Schleife.
 *
 * Die Verpflegungskosten dürfen beim Anzeigen
 * des Berichts nicht erneut abgezogen werden.
 *
 * Bei Auswahl 0:
 *
 * "SHUTTING DOWN MIDDLE EARTH OS..."
 * "SAVING FELLOWSHIP..."
 * "DESTROYING TEMPORARY FILES..."
 * "ERROR: The One Ring cannot be deleted."
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - DIE VOLLSTÄNDIGE GEMEINSCHAFT
 *
 * Drei gültige Bewerber werden aufgenommen.
 *
 * Erwartung:
 *
 * 9 Gefährten
 * 0 freie Plätze
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - SAURONS BEWERBUNG
 *
 * Erster Bewerber:
 * Name: Sauron
 * Alter: 5000
 * Volk: Dunkler Herrscher
 * Bereit: true
 *
 * Zweiter Bewerber:
 * Name: Merry
 * Alter: 36
 * Volk: Hobbit
 * Bereit: true
 *
 * Dritter Bewerber:
 * Name: Pippin
 * Alter: 29
 * Volk: Hobbit
 * Bereit: true
 *
 * Erwartung:
 *
 * Sauron wird abgelehnt.
 * Merry und Pippin werden aufgenommen.
 *
 * 8 Gefährten
 * 1 freier Platz
 * Keine Lücke im Array.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - DER UNGÜLTIGE GEFÄHRTE
 *
 * Beim Umbenennen wird die Nummer 99 eingegeben.
 *
 * Erwartung:
 *
 * ERROR 404: Companion not found.
 *
 * Keine ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - NEGATIVE KARTOFFELN
 *
 * Ein Gefährte benötigt -5 Mahlzeiten.
 *
 * Erwartung:
 *
 * Fehlermeldung.
 * Im Array wird 0 gespeichert.
 * Die Gemeinschaft ist nicht reisefertig.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - DIE ERFOLGREICHE REISE
 *
 * Gefährten: 9
 * Jeder Gefährte benötigt 3 Mahlzeiten pro Tag.
 * Reisetage: 3
 *
 * Erwartung:
 *
 * Mahlzeiten pro Tag: 27
 * Gesamtmahlzeiten: 81
 * Gesamtkosten: 162.0 Goldstücke
 * Restguthaben: 38.0 Goldstücke
 *
 * MISSION STARTED: ROAD TO MORDOR!
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - DIE HOBBITS ESKALIEREN
 *
 * Gefährten: 9
 * Jeder Gefährte benötigt 7 Mahlzeiten pro Tag.
 * Reisetage: 5
 *
 * Erwartung:
 *
 * Mahlzeiten pro Tag: 63
 * Gesamtmahlzeiten: 315
 * Gesamtkosten: 630.0 Goldstücke
 * Restguthaben: 200.0 Goldstücke
 *
 * ERROR 402: Insufficient potato funding.
 *
 * -------------------------------------------------------------
 *
 * TEST 7 - EXAKTES REISEBUDGET
 *
 * Gefährten: 9
 * Mahlzeiten pro Tag insgesamt: 20
 * Reisetage: 5
 * Jeder Gefährte erhält mindestens eine Mahlzeit.
 *
 * Erwartung:
 *
 * Gesamtmahlzeiten: 100
 * Gesamtkosten: 200.0 Goldstücke
 * Restguthaben: 0.0 Goldstücke
 *
 * MISSION STARTED: ROAD TO MORDOR!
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
 * Ihr benötigt KEINE magischen Ringe.
 * Ihr benötigt KEINEN Zauberstab.
 * Ihr benötigt KEINE Adler, die euch nach Mordor fliegen.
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
 * VIEL ERFOLG, GEFÄHRTEN!
 * =============================================================
 *
 * Die sieben goldenen Regeln von Mittelerde:
 *
 * 1. Du sollst keine Strings mit == vergleichen.
 *
 * 2. Du sollst keinen ungültigen Array-Index betreten.
 *
 * 3. Du sollst deine Schleifenbedingung überprüfen.
 *
 * 4. Du sollst niemals das zweite Frühstück vergessen.
 *
 * 5. Du sollst Pippin keine Administratorrechte geben.
 *
 * 6. Du sollst Sauron niemals Zugriff auf GitHub geben.
 *
 * 7. Du sollst niemals freitags nach Mordor deployen.
 *
 * =============================================================
 *
 * Frodo: "Ich kann diese Aufgabe nicht lösen."
 *
 * Sam: "Ich kann den Code nicht für Sie schreiben,
 *       Herr Frodo. Aber ich kann Ihnen beim Debuggen helfen!"
 *
 * =============================================================
 *
 * Die Trilogie:
 *
 * Teil 1: Die Gefährten des Arrays
 * Teil 2: Die zwei Schleifen
 * Teil 3: Die Rückkehr des Compilers
 *
 * =============================================================
 */
}
