package tag04.uebungen.arrays;

public class HarryPotter {
    /*
 * =============================================================
 * ÜBUNG: HARRY POTTER UND DIE KAMMER DER ARRAYS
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
 * - Berechnungen mit Variablen
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Willkommen in Hogwarts, der Schule für Hexerei,
 * Zauberei und objektorientierte Softwareentwicklung.
 *
 * In Hogwarts herrscht absolutes Chaos.
 *
 * Dumbledore hat sein Administratorpasswort vergessen.
 * Hermine hat bereits die Java-Dokumentation gelesen.
 * Ron versucht, seinen Zauberstab über Bluetooth zu verbinden.
 * Harry hat eine NullPointerException überlebt.
 * Snape verteilt Minuspunkte für schlecht formatierten Code.
 *
 * Neville hat versehentlich die Schülerdatenbank gelöscht.
 *
 * Der Wiederherstellungszauber funktioniert nicht,
 * weil Hogwarts keine Backups erstellt hat.
 *
 * Professor McGonagall hat deshalb beschlossen,
 * dass ihr eine neue Schülerverwaltung entwickeln müsst.
 *
 * Projektname: HogwartsOS
 * Betriebssystem: Wizard/Linux
 * Serverstandort: Kammer des Schreckens
 * Administrator: Albus Dumbledore
 * Entwicklungszeit: 30 Minuten
 * Projektbudget: 200 Galleonen
 *
 * Verbotene Technologien:
 *
 * - Dunkle Magie
 * - Unverzeihliche Flüche
 * - ArrayList (zumindest heute)
 *
 * =============================================================
 * AUFGABE 1 - DIE SCHÜLERDATENBANK (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Hogwarts
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Unsere Schülergruppe besitzt insgesamt fünf Plätze.
 *
 * Erstellt ein String-Array mit fünf Plätzen.
 *
 * Die ersten drei Plätze sind bereits belegt:
 *
 * Index 0: Harry Potter
 * Index 1: Hermine Granger
 * Index 2: Ron Weasley
 * Index 3: Frei
 * Index 4: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der Schüler: 3         (int)
 * - Schulbudget: 200.0            (double)
 * - Preis pro Zaubertrank: 15.0   (double)
 *
 * Gebt alle vorhandenen Schüler mithilfe einer
 * for-Schleife aus.
 *
 * Achtet darauf, nur die tatsächlich belegten
 * Array-Plätze auszugeben.
 *
 * Berechnet außerdem die Anzahl der freien Plätze.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *             HOGWARTS OS 1.0
 * ========================================
 *
 * [OK] Magische Datenbank geladen
 * [OK] Zauberstäbe verbunden
 * [OK] Dobby als Systemadministrator erkannt
 * [ERROR] Voldemort konnte nicht geladen werden
 * [WARNUNG] Ron hat seinen Zauberstab vergessen
 *
 * Registrierte Schüler:
 *
 * 1. Harry Potter
 * 2. Hermine Granger
 * 3. Ron Weasley
 *
 * Schüler: 3
 * Kapazität: 5
 * Freie Plätze: 2
 *
 * =============================================================
 * AUFGABE 2 - NEUE SCHÜLER AUFNEHMEN (7 Minuten)
 * =============================================================
 *
 * Zwei neue Bewerber möchten Hogwarts besuchen.
 *
 * Fragt jeden Bewerber nach folgenden Informationen:
 *
 * - Vollständiger Name          (String)
 * - Alter                       (int)
 * - Besitzt einen Zauberstab?   (boolean)
 * - Kann zaubern?               (boolean)
 *
 * Ein Bewerber wird nur aufgenommen, wenn:
 *
 * - Er mindestens 11 Jahre alt ist.
 * - Er einen Zauberstab besitzt.
 * - Er zaubern kann.
 * - Noch ein Platz im Array verfügbar ist.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * - Speichert den Namen am nächsten freien Index.
 * - Erhöht die Anzahl der Schüler um 1.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei einer abgelehnten Aufnahme:
 *
 * "ACCESS DENIED!"
 * "Bitte besuche zunächst eine Muggelschule."
 *
 * Wenn kein Platz mehr verfügbar ist:
 *
 * "ERROR 507: Not enough magical storage."
 *
 * Wiederholt den Aufnahmevorgang mithilfe einer
 * for-Schleife für insgesamt zwei Bewerber.
 *
 * ACHTUNG:
 *
 * Der vollständige Name darf aus mehreren Wörtern
 * bestehen. Verwendet deshalb nextLine().
 *
 * Denkt an den Zeilenrest nach nextBoolean().
 *
 * BEISPIEL:
 *
 * Name: Luna Lovegood
 * Alter: 13
 * Besitzt einen Zauberstab? true
 * Kann zaubern? true
 *
 * ACCESS GRANTED!
 *
 * Luna Lovegood wurde aufgenommen.
 *
 * Schüler: 4/5
 *
 * Name: Dudley Dursley
 * Alter: 15
 * Besitzt einen Zauberstab? false
 * Kann zaubern? false
 *
 * ACCESS DENIED!
 *
 * Snape:
 *
 * "Offensichtlich wurde hier ein Muggel instanziiert."
 *
 * =============================================================
 * AUFGABE 3 - EINEN SCHÜLER UMBENENNEN (5 Minuten)
 * =============================================================
 *
 * Ein Schüler hat bei einem misslungenen Zauber
 * versehentlich seinen Namen verändert.
 *
 * Die Schülerdatenbank muss korrigiert werden.
 *
 * Gebt zunächst alle registrierten Schüler mit
 * ihrer Schülernummer aus.
 *
 * Beispiel:
 *
 * 1. Harry Potter
 * 2. Hermine Granger
 * 3. Ron Weasley
 * 4. Luna Lovegood
 *
 * Fragt anschließend:
 *
 * Welcher Schüler soll umbenannt werden?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die eingegebene Schülernummer
 * gültig ist.
 *
 * Sie muss zwischen 1 und der Anzahl der
 * registrierten Schüler liegen.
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
 * "ERROR 404: Wizard not found."
 *
 * ACHTUNG:
 *
 * Schülernummern beginnen bei 1.
 * Array-Indizes beginnen bei 0.
 *
 * Rechnet die eingegebene Nummer entsprechend um.
 *
 * Denkt an die nextLine()-Falle nach nextInt().
 *
 * BEISPIEL:
 *
 * Schülernummer: 3
 *
 * Bisheriger Name: Ron Weasley
 * Neuer Name: Ronald Bilius Weasley
 *
 * [OK] Schülerdaten aktualisiert
 * [OK] Namenszauber erfolgreich
 *
 * Hermine:
 *
 * "Es heißt Array-Index, nicht Array-Indeeex!"
 *
 * =============================================================
 * AUFGABE 4 - DER ZAUBERTRANKUNTERRICHT (8 Minuten)
 * =============================================================
 *
 * Professor Snape benötigt für seinen Unterricht
 * verschiedene Zaubertränke.
 *
 * Jeder Schüler darf eine bestimmte Anzahl
 * an Zaubertränken bestellen.
 *
 * Ein Zaubertrank kostet 15 Galleonen.
 *
 * Erstellt ein int-Array, in dem die Anzahl der
 * bestellten Zaubertränke gespeichert wird.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Array mit den Schülernamen.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index       Schüler                   Zaubertränke
 * ---------------------------------------------------
 *   0         Harry Potter                    3
 *   1         Hermine Granger                 4
 *   2         Ronald Bilius Weasley           2
 *   3         Luna Lovegood                   1
 *   4         null                            0
 *
 * Mithilfe des gleichen Index können wir auf
 * einen Schüler und seine Zaubertränke zugreifen.
 *
 * Erstellt eine for-Schleife, die alle registrierten
 * Schüler durchläuft.
 *
 * Fragt bei jedem Schüler:
 *
 * Wie viele Zaubertränke benötigt [Name]?
 *
 * Speichert die Eingabe am entsprechenden Index
 * im Zaubertrank-Array.
 *
 * Negative Werte sind nicht erlaubt.
 *
 * Bei einer negativen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen den Wert 0.
 *
 * Snape:
 *
 * "Negative Zaubertränke? Zehn Punkte Abzug
 *  für mangelnde mathematische Kompetenz!"
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche bestellten Zaubertränke zusammenrechnet.
 *
 * Berechnet anschließend:
 *
 * Gesamtkosten = Gesamtanzahl Zaubertränke * 15
 *
 * Überprüft, ob das Schulbudget ausreicht.
 *
 * Bei ausreichendem Budget:
 *
 * - Zieht die Kosten vom Schulbudget ab.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei zu wenig Budget:
 *
 * - Das Schulbudget bleibt unverändert.
 * - Gebt eine Warnung aus.
 *
 * "ERROR 402: Insufficient Galleons."
 *
 * BEISPIEL:
 *
 * Harry Potter benötigt: 3
 * Hermine Granger benötigt: 4
 * Ronald Bilius Weasley benötigt: 2
 * Luna Lovegood benötigt: 1
 *
 * Zaubertränke insgesamt: 10
 * Gesamtkosten: 150.0 Galleonen
 * Restbudget: 50.0 Galleonen
 *
 * =============================================================
 * AUFGABE 5 - DER HOGWARTS-ABSCHLUSSBERICHT (5 Minuten)
 * =============================================================
 *
 * Dumbledore benötigt einen vollständigen Bericht
 * über die registrierten Schüler.
 *
 * Gebt mithilfe einer for-Schleife alle Schüler
 * und ihre bestellten Zaubertränke aus.
 *
 * Bestimmt zusätzlich den humoristischen
 * Zaubertrankstatus jedes Schülers.
 *
 * -------------------------------------------------------------
 * Zaubertränke        Status
 * -------------------------------------------------------------
 * 10 oder mehr        Meister der Zaubertränke
 * 5 bis 9             Professor in Ausbildung
 * 3 bis 4             Fortgeschrittener Zauberer
 * 1 bis 2             Hogwarts-Anfänger
 * 0                   Muggel im Energiesparmodus
 * -------------------------------------------------------------
 *
 * Verwendet if, else if und else.
 *
 * Gebt anschließend folgende Informationen aus:
 *
 * - Anzahl der registrierten Schüler
 * - Gesamtkapazität
 * - Anzahl der freien Plätze
 * - Gesamtanzahl der Zaubertränke
 * - Gesamtkosten
 * - Verbleibendes Schulbudget
 * - Bestellung erfolgreich? Ja/Nein
 *
 * Wenn alle Plätze belegt sind:
 *
 * "STATUS: Hogwarts-Schülergruppe vollständig."
 *
 * Andernfalls:
 *
 * "Weitere Zauberer können aufgenommen werden."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *             HOGWARTS REPORT
 * ========================================
 *
 * 1. Harry Potter
 *    Zaubertränke: 3
 *    Status: Fortgeschrittener Zauberer
 *
 * 2. Hermine Granger
 *    Zaubertränke: 4
 *    Status: Fortgeschrittener Zauberer
 *
 * 3. Ronald Bilius Weasley
 *    Zaubertränke: 2
 *    Status: Hogwarts-Anfänger
 *
 * 4. Luna Lovegood
 *    Zaubertränke: 1
 *    Status: Hogwarts-Anfänger
 *
 * ----------------------------------------
 *
 * Schüler:              4
 * Gesamtkapazität:      5
 * Freie Plätze:         1
 *
 * Zaubertränke:        10
 * Gesamtkosten:       150.0 Galleonen
 * Restbudget:         50.0 Galleonen
 *
 * Bestellung erfolgreich: Ja
 *
 * ========================================
 *
 * Dumbledore: "Ausgezeichnet!"
 * Hermine: "Ich habe bereits alle Bonusaufgaben gelöst."
 * Ron: "Kann man Java eigentlich essen?"
 * Harry: "Warum passiert das immer mir?"
 * Snape: "Fünfzig Punkte Abzug für Gryffindor."
 *
 * =============================================================
 * BONUS 1 - HOGWARTS IST VOLL
 * =============================================================
 *
 * Ein außergewöhnlicher neuer Schüler erscheint.
 *
 * Es handelt sich um Günther, die Katze aus dem
 * Tierheim NullPointer.
 *
 * Name: Günther McSchnurr
 * Haus: Slytherin
 * Lieblingszauber: Accio Thunfisch
 * Berufswunsch: Dunkler Lord und Geschäftsführer
 *
 * Dumbledore macht für Günther eine Ausnahme
 * von den normalen Aufnahmeregeln.
 *
 * Wenn noch ein Platz frei ist, nehmt ihn direkt auf.
 *
 * Wenn das Array bereits vollständig belegt ist,
 * müsst ihr die Schülerdatenbank erweitern.
 *
 * Erstellt ein neues String-Array, das einen Platz
 * größer ist als das bisherige Array.
 *
 * Verwendet dafür die bisherige Array-Länge + 1.
 *
 * Kopiert mithilfe einer for-Schleife alle bisherigen
 * Schülernamen in das neue Array.
 *
 * Weist das neue Array der bisherigen Array-Variable zu.
 *
 * Fügt Günther am nächsten freien Index hinzu.
 *
 * Erhöht die Anzahl der registrierten Schüler.
 *
 * Falls das Array vergrößert wurde, müsst ihr auch
 * das Zaubertrank-Array vergrößern und kopieren.
 *
 * Günther beginnt mit 0 bestellten Zaubertränken.
 *
 * Gebt alle Schüler und die neue Kapazität aus.
 *
 * Erwartetes Ergebnis bei einem vollen Array:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * WICHTIG:
 *
 * Das ursprüngliche Array wurde nicht vergrößert.
 *
 * Ihr habt ein neues Array erstellt und die
 * bisherigen Werte hineinkopiert.
 *
 * Günther:
 *
 * "Hogwarts ist nur der erste Schritt
 *  auf dem Weg zur Weltherrschaft."
 *
 * =============================================================
 * BONUS 2 - HARRY UNTER DEM TARNUMHANG
 * =============================================================
 *
 * Harry Potter hat seinen Tarnumhang angezogen.
 *
 * Niemand weiß, wo er sich befindet.
 *
 * Fragt den Benutzer nach einem Schülernamen.
 *
 * Durchsucht die belegten Plätze des Arrays
 * mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase() für den Vergleich.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn der Schüler gefunden wurde:
 *
 * - Gebt seinen Namen aus.
 * - Gebt seinen Index aus.
 * - Gebt seine Schülernummer aus.
 * - Gebt seine bestellten Zaubertränke aus.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn der Schüler nicht gefunden wurde:
 *
 * "ERROR 404: Wizard not found."
 *
 * Wenn Harry gefunden wurde:
 *
 * "Invisibility mode disabled."
 *
 * =============================================================
 * BONUS 3 - DER SPRECHENDE HUT
 * =============================================================
 *
 * Erstellt ein weiteres String-Array für die
 * Hogwarts-Häuser der Schüler.
 *
 * Das Array besitzt genauso viele Plätze
 * wie das Schüler-Array.
 *
 * Der Sprechende Hut befragt jeden Schüler:
 *
 * Welche Eigenschaft beschreibt dich am besten?
 *
 * 1. Mut
 * 2. Intelligenz
 * 3. Loyalität
 * 4. Ehrgeiz
 *
 * Verwendet Bedingungen für die Zuordnung:
 *
 * 1 -> Gryffindor
 * 2 -> Ravenclaw
 * 3 -> Hufflepuff
 * 4 -> Slytherin
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR: Personality not found."
 *
 * Speichert in diesem Fall "Nicht zugeteilt".
 *
 * Speichert das jeweilige Haus am gleichen Index
 * wie den dazugehörigen Schülernamen.
 *
 * Gebt anschließend alle Schüler und Häuser aus.
 *
 * BEISPIEL:
 *
 * Harry Potter - Gryffindor
 * Hermine Granger - Ravenclaw
 * Ron Weasley - Hufflepuff
 * Günther McSchnurr - Slytherin
 *
 * Die Zuordnung erfolgt in unserer Simulation
 * anhand der Benutzereingaben und nicht anhand
 * der ursprünglichen Häuser aus den Büchern.
 *
 * =============================================================
 * BONUS 4 - DER HAUSPOKAL
 * =============================================================
 *
 * Erstellt ein weiteres int-Array für die Hauspunkte.
 *
 * Das Array besitzt genauso viele Plätze
 * wie das Schüler-Array.
 *
 * Fragt jeden Schüler nach seinen erreichten Punkten.
 *
 * Negative Punkte sind erlaubt, denn Snape
 * verteilt gerne Strafpunkte.
 *
 * Findet anschließend mithilfe einer for-Schleife
 * heraus, welcher Schüler die meisten Punkte besitzt.
 *
 * Speichert dazu:
 *
 * - Die bisher höchste Punktzahl
 * - Den Index des entsprechenden Schülers
 *
 * HINWEIS:
 *
 * Beginnt mit der Punktzahl des ersten Schülers
 * als bisherigem Maximum und nicht automatisch mit 0.
 *
 * Es könnte sein, dass alle Schüler Minuspunkte haben.
 *
 * Bei einem Gleichstand gewinnt der erste Schüler
 * mit der höchsten Punktzahl.
 *
 * Gebt anschließend den Gewinner aus.
 *
 * ========================================
 *            WIZARD OF THE MONTH
 * ========================================
 *
 * Gewinner: Hermine Granger
 * Hauspunkte: 150
 *
 * Preis:
 *
 * Ein goldener Zauberstab
 * und ein kostenloser Java-Kurs.
 *
 * Snape:
 *
 * "Ich verlange eine Neuauszählung."
 *
 * =============================================================
 * BONUS 5 - DIE KAMMER DES SCHRECKENS
 * =============================================================
 *
 * Der Zugang zur Kammer des Schreckens ist gesperrt.
 *
 * Um die Kammer zu öffnen, muss ein Passwort
 * eingegeben werden.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * Parsel1337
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
 * "Die Kammer des Schreckens wurde geöffnet."
 *
 * Beendet die Passwortabfrage sofort.
 *
 * Bei falschem Passwort:
 *
 * "ACCESS DENIED!"
 *
 * Gebt die verbleibenden Versuche aus.
 *
 * Wenn alle Versuche verbraucht wurden:
 *
 * "ACCOUNT LOCKED!"
 *
 * "Der Basilisk wurde über deinen Loginversuch informiert."
 *
 * Hinweis:
 *
 * Das fest eingetragene Passwort dient nur dieser Übung.
 * Echte Passwörter gehören nicht in den Quellcode.
 *
 * =============================================================
 * BONUS 6 - SNAPES SONDERREGELN
 * =============================================================
 *
 * Während der Zaubertrankberechnung sollen bestimmte
 * Schüler besondere Meldungen erhalten.
 *
 * Harry Potter:
 *
 * "Zehn Punkte Abzug für Gryffindor."
 *
 * Hermine Granger:
 *
 * "Die Hausaufgaben wurden bereits für 2035 erledigt."
 *
 * Ron Weasley:
 *
 * "WARNUNG: Zauberstab nicht kompatibel."
 *
 * Neville Longbottom:
 *
 * "WARNUNG: Bitte keine weiteren Kessel zerstören."
 *
 * Günther McSchnurr:
 *
 * Erhält zwei zusätzliche Zaubertränke.
 *
 * "CEO erkannt. Management-Bonus aktiviert."
 *
 * Berücksichtigt die zusätzlichen Zaubertränke
 * im Array und bei der Kostenberechnung.
 *
 * Verwendet equalsIgnoreCase() für die Namensvergleiche.
 *
 * =============================================================
 * BONUS 7 - DOBBY UND DIE SOCKEN-DATENBANK
 * =============================================================
 *
 * Dobby möchte endlich seine Freiheit verwalten.
 *
 * Erstellt folgendes String-Array:
 *
 * "Rote Socke"
 * "Blaue Socke"
 * "Magische Socke"
 * "Unsichtbare Socke"
 * "USB-C Socke"
 *
 * Fragt den Benutzer, welche Socke Dobby erhalten soll.
 *
 * Überprüft, ob die eingegebene Nummer gültig ist.
 *
 * Gebt bei einer gültigen Auswahl die entsprechende
 * Socke aus.
 *
 * Ersetzt anschließend den ausgewählten Array-Wert
 * durch den String "Vergeben".
 *
 * Wenn die Socke bereits vergeben wurde:
 *
 * "ERROR 409: Sock already assigned."
 *
 * Gebt anschließend das gesamte Socken-Array aus.
 *
 * Dobby:
 *
 * "Dobby ist ein freier Entwickler!"
 *
 * =============================================================
 * BONUS 8 - DAS INTERAKTIVE HOGWARTS-MENÜ
 * =============================================================
 *
 * Erweitert das Programm um ein Menü.
 *
 * Das Menü soll immer wieder angezeigt werden,
 * bis der Benutzer die Option 0 auswählt.
 *
 * ========================================
 *              HOGWARTS OS
 * ========================================
 *
 * 1. Schüler anzeigen
 * 2. Schüler aufnehmen
 * 3. Schüler umbenennen
 * 4. Schüler suchen
 * 5. Zaubertrankbericht anzeigen
 * 6. Schulbudget anzeigen
 * 7. Sprechenden Hut starten
 * 8. Kammer des Schreckens öffnen
 * 9. Dobby eine Socke schenken
 * 0. Hogwarts verlassen
 *
 * ========================================
 *
 * Verwendet eine while- oder do-while-Schleife.
 *
 * Falls ihr das Schüler-Array erweitert, müssen
 * alle dazugehörigen Arrays ebenfalls erweitert werden.
 *
 * Beim Anzeigen des Zaubertrankberichts dürfen
 * die Kosten nicht erneut abgezogen werden.
 *
 * Bei Auswahl 0:
 *
 * "SHUTTING DOWN HOGWARTS OS..."
 * "SAVING MAGICAL DATABASE..."
 * "DISCONNECTING WANDS..."
 * "MISCHIEF MANAGED."
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - ERFOLGREICHE AUFNAHME
 *
 * Beide Bewerber sind mindestens 11 Jahre alt,
 * besitzen einen Zauberstab und können zaubern.
 *
 * Erwartung:
 *
 * 5 registrierte Schüler
 * 0 freie Plätze
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - EIN MUGGEL IN HOGWARTS
 *
 * Erster Bewerber:
 *
 * Name: Dudley Dursley
 * Alter: 15
 * Zauberstab: false
 * Kann zaubern: false
 *
 * Zweiter Bewerber:
 *
 * Name: Luna Lovegood
 * Alter: 13
 * Zauberstab: true
 * Kann zaubern: true
 *
 * Erwartung:
 *
 * Dudley wird abgelehnt.
 * Luna wird aufgenommen.
 *
 * 4 registrierte Schüler
 * 1 freier Platz
 * Keine Lücke im Array.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - GLEIS 9 3/4 IST KEIN ARRAY-INDEX
 *
 * Beim Umbenennen wird die Schülernummer 99 eingegeben.
 *
 * Erwartung:
 *
 * ERROR 404: Wizard not found.
 *
 * Keine ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - NEGATIVE ZAUBERTRÄNKE
 *
 * Ein Schüler bestellt -5 Zaubertränke.
 *
 * Erwartung:
 *
 * Fehlermeldung.
 * Im Array wird 0 gespeichert.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - DER NORMALE ZAUBERTRANKUNTERRICHT
 *
 * Registrierte Schüler: 5
 *
 * Bestellte Zaubertränke:
 *
 * Harry Potter:       3
 * Hermine Granger:    4
 * Ron Weasley:        2
 * Luna Lovegood:      1
 * Neville Longbottom: 2
 *
 * Erwartung:
 *
 * Zaubertränke insgesamt: 12
 * Gesamtkosten: 180.0 Galleonen
 * Restbudget: 20.0 Galleonen
 *
 * Bestellung erfolgreich.
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - HERMINE ESKALIERT
 *
 * Hermine bestellt alleine 100 Zaubertränke.
 *
 * Erwartung:
 *
 * Gesamtkosten von mindestens 1500 Galleonen.
 * Zu wenig Schulbudget.
 * Das Schulbudget bleibt bei 200 Galleonen.
 *
 * ERROR 402: Insufficient Galleons.
 *
 * -------------------------------------------------------------
 *
 * TEST 7 - EXAKTES SCHULBUDGET
 *
 * Setzt zum Testen das Startbudget auf 150 Galleonen.
 *
 * Alle Schüler bestellen zusammen 10 Zaubertränke.
 *
 * Erwartung:
 *
 * Gesamtkosten: 150.0 Galleonen
 * Restbudget: 0.0 Galleonen
 *
 * Bestellung erfolgreich.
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
 * Ihr benötigt KEINEN Zauberstab.
 * Ihr benötigt KEINEN Zeitumkehrer.
 * Ihr benötigt KEINEN Horkrux.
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
 *
 * =============================================================
 * VIEL ERFOLG, JUNGE ZAUBERER!
 * =============================================================
 *
 * Die goldenen Regeln von Hogwarts:
 *
 * 1. Niemals Strings mit == vergleichen.
 *
 * 2. Niemals einen ungültigen Array-Index betreten.
 *
 * 3. Niemals Voldemort Administratorrechte geben.
 *
 * 4. Niemals ohne Backup zaubern.
 *
 * 5. Niemals Ron die Produktionsdatenbank überlassen.
 *
 * 6. Niemals Java mit JavaScript verwechseln.
 *
 * 7. Niemals freitags einen Zauber deployen.
 *
 * =============================================================
 *
 * Die vollständige Java-Buchreihe:
 *
 * Band 1: Harry Potter und der Stein der Variablen
 * Band 2: Harry Potter und die Kammer der Arrays
 * Band 3: Harry Potter und der Gefangene von GitHub
 * Band 4: Harry Potter und der Feuerkelch der Schleifen
 * Band 5: Harry Potter und der Orden der Methoden
 * Band 6: Harry Potter und der Halbblut-Compiler
 * Band 7: Harry Potter und die Heiligtümer der Objekte
 *
 * =============================================================
 *
 * [OK] Java detected
 * [OK] Scanner initialized
 * [OK] Arrays allocated
 * [OK] Magic enabled
 * [ERROR] VoldemortException
 *
 * EXPECTO COMPILUM!
 *
 * =============================================================
 */
}
