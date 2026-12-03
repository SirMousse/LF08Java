package tag04.uebungen.arrays;

public class Dinos {
    /*
 * =============================================================
 * ÜBUNG: JURASSIC PARK - ARRAY EXTINCTION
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
 * Willkommen im Jurassic Park NullPointer!
 *
 * Wissenschaftler haben es geschafft, Dinosaurier
 * wieder zum Leben zu erwecken.
 *
 * Leider haben sie bei der Entwicklung der Parksoftware
 * etwas weniger Talent bewiesen.
 *
 * Der aktuelle Zustand des Parks:
 *
 * - Der T-Rex hat den Systemadministrator gefressen.
 * - Die Velociraptoren haben das WLAN-Passwort erraten.
 * - Ein Triceratops sitzt auf dem Server.
 * - Der Brachiosaurus passt nicht ins Büro.
 * - Der Kaffeeautomat läuft mit Windows 95.
 *
 * Die Dinosaurier-Datenbank wurde versehentlich gelöscht.
 *
 * Das letzte Backup stammt aus der Kreidezeit.
 *
 * Eure Aufgabe ist es, ein neues Verwaltungssystem
 * für den Dinosaurierpark zu entwickeln.
 *
 * Projektname: JurassicOS
 * Betriebssystem: Dino/Linux
 * Serverstandort: Isla NullPointer
 * Entwicklungszeit: 30 Minuten
 * Parkbudget: 1000 Euro
 * Überlebenswahrscheinlichkeit der IT-Abteilung: Unbekannt
 *
 * =============================================================
 * AUFGABE 1 - DIE DINOSAURIER-DATENBANK (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens JurassicPark
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Der Dinosaurierpark besitzt insgesamt fünf Gehege.
 *
 * Erstellt ein String-Array mit fünf Plätzen.
 *
 * Die ersten drei Gehege sind bereits belegt:
 *
 * Index 0: Tyrannosaurus Rex
 * Index 1: Velociraptor
 * Index 2: Triceratops
 * Index 3: Frei
 * Index 4: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der Dinosaurier: 3    (int)
 * - Parkbudget: 1000.0           (double)
 * - Preis pro kg Futter: 5.0     (double)
 *
 * Gebt alle vorhandenen Dinosaurier mithilfe
 * einer for-Schleife aus.
 *
 * Achtet darauf, nur die tatsächlich belegten
 * Array-Plätze auszugeben.
 *
 * Berechnet außerdem die Anzahl der freien Gehege.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *           JURASSIC OS 1.0
 * ========================================
 *
 * [OK] Dinosaurier-Datenbank geladen
 * [OK] Gehege registriert
 * [OK] Gummiente einsatzbereit
 * [ERROR] Systemadministrator nicht gefunden
 * [WARNUNG] T-Rex sieht verdächtig satt aus
 *
 * Registrierte Dinosaurier:
 *
 * 1. Tyrannosaurus Rex
 * 2. Velociraptor
 * 3. Triceratops
 *
 * Dinosaurier: 3
 * Gesamtkapazität: 5
 * Freie Gehege: 2
 *
 * =============================================================
 * AUFGABE 2 - NEUE DINOSAURIER AUFNEHMEN (7 Minuten)
 * =============================================================
 *
 * Im Genlabor wurden zwei neue Dinosaurier erschaffen.
 *
 * Fragt für jeden Dinosaurier folgende Informationen ab:
 *
 * - Name                         (String)
 * - Gewicht in Kilogramm         (double)
 * - Ist Fleischfresser?          (boolean)
 * - Gehege vorbereitet?          (boolean)
 *
 * Ein Dinosaurier darf nur aufgenommen werden, wenn:
 *
 * - Sein Gewicht größer als 0 ist.
 * - Ein Gehege vorbereitet wurde.
 * - Noch ein Platz im Array verfügbar ist.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Bei erfolgreicher Aufnahme:
 *
 * - Speichert den Namen am nächsten freien Index.
 * - Erhöht die Anzahl der Dinosaurier um 1.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Wenn der Dinosaurier ein Fleischfresser ist,
 * erscheint zusätzlich folgende Meldung:
 *
 * "WARNUNG: Mitarbeiter sind kein Futter!"
 *
 * Andernfalls:
 *
 * "Pflanzenfresser erkannt. Salatbestand überprüfen."
 *
 * Bei einer abgelehnten Aufnahme:
 *
 * "ERROR: Dinosaurier konnte nicht aufgenommen werden."
 *
 * Wenn der Park voll ist:
 *
 * "ERROR 507: Not enough dinosaur storage."
 *
 * Wiederholt den Aufnahmevorgang mithilfe einer
 * for-Schleife für insgesamt zwei Dinosaurier.
 *
 * ACHTUNG:
 *
 * Dinosauriernamen dürfen aus mehreren Wörtern bestehen.
 *
 * Verwendet deshalb nextLine().
 *
 * Denkt an den Zeilenrest nach nextBoolean().
 *
 * BEISPIEL:
 *
 * Name: Brachiosaurus
 * Gewicht: 25000
 * Fleischfresser? false
 * Gehege vorbereitet? true
 *
 * [OK] Brachiosaurus wurde aufgenommen.
 *
 * Pflanzenfresser erkannt.
 * Salatbestand überprüfen.
 *
 * Dinosaurier: 4/5
 *
 * Name: Indominus Rex
 * Gewicht: 8000
 * Fleischfresser? true
 * Gehege vorbereitet? false
 *
 * ERROR: Dinosaurier konnte nicht aufgenommen werden.
 *
 * Die Geschäftsführung:
 *
 * "Was soll schon schiefgehen?"
 *
 * Die IT-Abteilung:
 *
 * "ALLES!"
 *
 * =============================================================
 * AUFGABE 3 - EINEN DINOSAURIER UMBENENNEN (5 Minuten)
 * =============================================================
 *
 * Die Marketingabteilung findet die wissenschaftlichen
 * Namen der Dinosaurier zu langweilig.
 *
 * Der Tyrannosaurus Rex soll künftig
 * "Sir Schnappi von Beisshausen" heißen.
 *
 * Entwickelt eine Möglichkeit, einen beliebigen
 * Dinosaurier umzubenennen.
 *
 * Gebt zunächst alle registrierten Dinosaurier
 * mit ihrer Gehegenummer aus.
 *
 * Beispiel:
 *
 * 1. Tyrannosaurus Rex
 * 2. Velociraptor
 * 3. Triceratops
 * 4. Brachiosaurus
 *
 * Fragt anschließend:
 *
 * Welcher Dinosaurier soll umbenannt werden?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die eingegebene Gehegenummer
 * gültig ist.
 *
 * Sie muss zwischen 1 und der Anzahl der
 * registrierten Dinosaurier liegen.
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
 * "ERROR 404: Dinosaur not found."
 *
 * ACHTUNG:
 *
 * Gehegenummern beginnen bei 1.
 * Array-Indizes beginnen bei 0.
 *
 * Rechnet die eingegebene Nummer entsprechend um.
 *
 * Denkt an die nextLine()-Falle nach nextInt().
 *
 * BEISPIEL:
 *
 * Gehegenummer: 1
 *
 * Bisheriger Name: Tyrannosaurus Rex
 * Neuer Name: Sir Schnappi von Beisshausen
 *
 * [OK] Dinosaurier erfolgreich umbenannt.
 * [OK] Marketingabteilung zufrieden.
 * [WARNUNG] Dinosaurier weiterhin gefährlich.
 *
 * =============================================================
 * AUFGABE 4 - DIE DINOSAURIER-FUTTERBUCHHALTUNG (8 Minuten)
 * =============================================================
 *
 * Dinosaurier benötigen Futter.
 *
 * Sehr viel Futter.
 *
 * Der letzte Praktikant hat versucht, einen T-Rex
 * mit einem Käsebrötchen zufriedenzustellen.
 *
 * Er arbeitet inzwischen in einer anderen Abteilung.
 *
 * Erstellt ein int-Array, in dem die benötigte
 * Futtermenge jedes Dinosauriers gespeichert wird.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Array mit den Dinosauriernamen.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index       Dinosaurier                   Futter in kg
 * ------------------------------------------------------
 *   0         Sir Schnappi von Beisshausen       80
 *   1         Velociraptor                        20
 *   2         Triceratops                         40
 *   3         Brachiosaurus                       50
 *   4         null                                 0
 *
 * Mithilfe des gleichen Index können wir auf
 * einen Dinosaurier und seine Futtermenge zugreifen.
 *
 * Ein Kilogramm Futter kostet in unserer Simulation
 * unabhängig von der Futterart 5 Euro.
 *
 * Erstellt eine for-Schleife, die alle registrierten
 * Dinosaurier durchläuft.
 *
 * Fragt bei jedem Dinosaurier:
 *
 * Wie viele kg Futter benötigt [Name]?
 *
 * Speichert die Eingabe am entsprechenden Index
 * im Futter-Array.
 *
 * Negative Futtermengen sind nicht erlaubt.
 *
 * Bei einer negativen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen den Wert 0.
 *
 * "ERROR: Negative Steaks existieren nicht."
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche Futtermengen zusammenrechnet.
 *
 * Berechnet anschließend:
 *
 * Gesamtkosten = Gesamtfuttermenge * Preis pro kg
 *
 * Überprüft, ob das Parkbudget ausreicht.
 *
 * Bei ausreichendem Budget:
 *
 * - Zieht die Futterkosten vom Budget ab.
 * - Gebt eine Erfolgsmeldung aus.
 * - Speichert den erfolgreichen Einkauf als boolean.
 *
 * Bei zu wenig Budget:
 *
 * - Das Budget bleibt unverändert.
 * - Der Einkauf gilt als nicht erfolgreich.
 * - Gebt eine Warnung aus.
 *
 * "ERROR 402: Insufficient dinosaur funding."
 * "Die Geschäftsführung hat ein Problem."
 *
 * BEISPIEL:
 *
 * Sir Schnappi von Beisshausen: 80 kg
 * Velociraptor:                 20 kg
 * Triceratops:                  40 kg
 * Brachiosaurus:                50 kg
 *
 * Gesamtfuttermenge: 190 kg
 * Gesamtkosten: 950.0 Euro
 * Restbudget: 50.0 Euro
 *
 * =============================================================
 * AUFGABE 5 - DER JURASSIC-PARK-BERICHT (5 Minuten)
 * =============================================================
 *
 * Die Geschäftsführung benötigt einen vollständigen
 * Bericht über alle registrierten Dinosaurier.
 *
 * Gebt mithilfe einer for-Schleife alle Dinosaurier
 * und ihre benötigten Futtermengen aus.
 *
 * Bestimmt zusätzlich die humoristische Futterklasse
 * jedes Dinosauriers.
 *
 * -------------------------------------------------------------
 * Futtermenge         Futterklasse
 * -------------------------------------------------------------
 * 100 kg oder mehr    Biologischer Staubsauger
 * 50 bis 99 kg        All-You-Can-Eat-Maschine
 * 20 bis 49 kg        Professioneller Vielfraß
 * 1 bis 19 kg         Dino im Energiesparmodus
 * 0 kg                Futterplanung vergessen
 * -------------------------------------------------------------
 *
 * Diese Kategorien sind frei erfundene Spielregeln
 * und keine wissenschaftlichen Futterempfehlungen.
 *
 * Verwendet if, else if und else.
 *
 * Gebt anschließend folgende Informationen aus:
 *
 * - Anzahl der Dinosaurier
 * - Gesamtkapazität des Parks
 * - Anzahl der freien Gehege
 * - Gesamtfuttermenge
 * - Gesamtkosten
 * - Verbleibendes Parkbudget
 * - Futter erfolgreich bestellt? Ja/Nein
 *
 * Der Park darf in unserer Simulation öffnen, wenn:
 *
 * - Mindestens drei Dinosaurier registriert sind.
 * - Das Futter erfolgreich bestellt wurde.
 * - Jeder Dinosaurier eine Futtermenge größer 0 besitzt.
 *
 * Verwendet logische Operatoren und bei Bedarf
 * zusätzliche boolean-Variablen.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * "JURASSIC PARK IS OPEN!"
 *
 * Andernfalls:
 *
 * "PARK CLOSED!"
 * "Die Geschäftsführung befindet sich im Debugging."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *           JURASSIC PARK REPORT
 * ========================================
 *
 * Gehege 1: Sir Schnappi von Beisshausen
 * Futter: 80 kg
 * Klasse: All-You-Can-Eat-Maschine
 *
 * Gehege 2: Velociraptor
 * Futter: 20 kg
 * Klasse: Professioneller Vielfraß
 *
 * Gehege 3: Triceratops
 * Futter: 40 kg
 * Klasse: Professioneller Vielfraß
 *
 * Gehege 4: Brachiosaurus
 * Futter: 50 kg
 * Klasse: All-You-Can-Eat-Maschine
 *
 * ----------------------------------------
 *
 * Dinosaurier:          4
 * Gesamtkapazität:      5
 * Freie Gehege:         1
 *
 * Gesamtfutter:       190 kg
 * Futterkosten:      950.0 Euro
 * Restbudget:         50.0 Euro
 *
 * Futter bestellt: Ja
 *
 * JURASSIC PARK IS OPEN!
 *
 * ========================================
 *
 * [OK] Dinosaurier registriert
 * [OK] Futter bestellt
 * [OK] Parkverwaltung abgeschlossen
 * [ERROR] Velociraptor hat GitHub-Account erstellt
 * [WARNUNG] T-Rex benötigt eine größere Tastatur
 *
 * =============================================================
 * BONUS 1 - DAS ARRAY IST VOLL
 * =============================================================
 *
 * Das Genlabor hat einen weiteren Dinosaurier erschaffen.
 *
 * Name: Debuggosaurus Rex
 *
 * Besondere Fähigkeiten:
 *
 * - Findet jeden Programmierfehler
 * - Frisst fehlerhaften Java-Code
 * - Hasst fehlende Semikolons
 * - Kann NullPointerExceptions riechen
 *
 * Wenn noch ein Gehege frei ist, nehmt ihn direkt auf.
 *
 * Wenn das Array bereits vollständig belegt ist,
 * müsst ihr den Park erweitern.
 *
 * Erstellt ein neues String-Array, das einen Platz
 * größer ist als das bisherige Array.
 *
 * Verwendet dafür die bisherige Array-Länge + 1.
 *
 * Kopiert mithilfe einer for-Schleife alle bisherigen
 * Dinosauriernamen in das neue Array.
 *
 * Weist das neue Array der bisherigen Array-Variable zu.
 *
 * Fügt Debuggosaurus Rex am nächsten freien Index hinzu.
 *
 * Erhöht die Anzahl der Dinosaurier.
 *
 * Falls das Array vergrößert wurde, müsst ihr auch
 * das Futter-Array vergrößern und kopieren.
 *
 * Debuggosaurus Rex beginnt mit 0 kg geplantem Futter.
 * Seine Futterbestellung erfolgt erst später.
 *
 * Gebt alle Dinosaurier und die neue Kapazität aus.
 *
 * Der bisherige Öffnungsstatus des Parks gilt nicht
 * automatisch für den neu aufgenommenen Dinosaurier.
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
 * [OK] Park erweitert
 * [OK] Dinosaurier hinzugefügt
 * [ERROR] Baugenehmigung aus der Kreidezeit abgelaufen
 *
 * =============================================================
 * BONUS 2 - EIN DINOSAURIER IST VERSCHWUNDEN
 * =============================================================
 *
 * Ein Mitarbeiter behauptet, dass ein Dinosaurier
 * nicht mehr in der Datenbank vorhanden ist.
 *
 * Fragt den Benutzer nach einem Dinosauriernamen.
 *
 * Durchsucht die belegten Plätze des Arrays
 * mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase() für den Vergleich.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn der Dinosaurier gefunden wurde:
 *
 * - Gebt seinen Namen aus.
 * - Gebt seinen Index aus.
 * - Gebt seine Gehegenummer aus.
 * - Gebt seine geplante Futtermenge aus.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn der Dinosaurier nicht gefunden wurde:
 *
 * "ERROR 404: Dinosaur not found."
 * "Bitte überprüfen Sie den Parkplatz."
 *
 * =============================================================
 * BONUS 3 - WER IST DER GRÖSSTE VIElFRASS?
 * =============================================================
 *
 * Findet mithilfe einer for-Schleife heraus,
 * welcher Dinosaurier die größte Futtermenge benötigt.
 *
 * Speichert dazu:
 *
 * - Die bisher höchste Futtermenge
 * - Den Index des entsprechenden Dinosauriers
 *
 * Vergleicht bei jedem Schleifendurchlauf die
 * aktuelle Futtermenge mit dem bisherigen Maximum.
 *
 * Bei einem Gleichstand gewinnt der erste Dinosaurier
 * mit der höchsten Futtermenge.
 *
 * Gebt anschließend den Gewinner aus.
 *
 * ========================================
 *            DINO OF THE MONTH
 * ========================================
 *
 * Gewinner: Sir Schnappi von Beisshausen
 * Futtermenge: 80 kg
 *
 * Preis:
 *
 * Ein goldenes Steak
 * und ein eigener Parkplatz.
 *
 * ========================================
 *
 * =============================================================
 * BONUS 4 - DIE DINOSAURIER-GEHEGE
 * =============================================================
 *
 * Erstellt ein boolean-Array, in dem gespeichert wird,
 * ob das jeweilige Gehege geschlossen ist.
 *
 * Das Array besitzt genauso viele Plätze
 * wie das Dinosaurier-Array.
 *
 * Fragt für jeden registrierten Dinosaurier:
 *
 * Ist das Gehege von [Name] geschlossen? true/false
 *
 * Speichert die Eingabe am entsprechenden Index.
 *
 * Gebt anschließend alle Dinosaurier und ihren
 * jeweiligen Gehegestatus aus.
 *
 * Beispiel:
 *
 * Tyrannosaurus Rex: geschlossen
 * Velociraptor: offen
 * Triceratops: geschlossen
 *
 * Wenn mindestens ein belegtes Gehege offen ist,
 * bleibt der Park in unserer Simulation geschlossen.
 *
 * "WARNUNG: Dinosaurier hat den vorgesehenen
 *  Array-Bereich verlassen!"
 *
 * Java:
 *
 * "DinosaurOutOfBoundsException"
 *
 * =============================================================
 * BONUS 5 - DAS GENLABOR
 * =============================================================
 *
 * Erstellt folgendes String-Array mit verfügbaren
 * Dinosaurier-DNA-Proben:
 *
 * "Tyrannosaurus Rex"
 * "Velociraptor"
 * "Triceratops"
 * "Stegosaurus"
 * "Brachiosaurus"
 * "Spinosaurus"
 *
 * Gebt alle verfügbaren DNA-Proben nummeriert aus.
 *
 * Fragt den Benutzer, welche DNA-Probe er für
 * einen neuen virtuellen Dinosaurier verwenden möchte.
 *
 * Überprüft, ob die eingegebene Nummer gültig ist.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt den Namen des ausgewählten Dinosauriers aus.
 * - Ersetzt die ausgewählte DNA-Probe durch "Verbraucht".
 *
 * Eine bereits verbrauchte Probe darf nicht erneut
 * verwendet werden.
 *
 * Wiederholt die Auswahl, bis der Benutzer 0 eingibt.
 *
 * "ERROR 409: DNA already used."
 *
 * Gebt am Ende alle DNA-Proben und ihren Status aus.
 *
 * =============================================================
 * BONUS 6 - DER DINOSAURIER-ADMINISTRATOR
 * =============================================================
 *
 * Bevor das Verwaltungssystem gestartet wird,
 * soll ein Passwort abgefragt werden.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * Dino1337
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
 * "Welcome to Jurassic OS."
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
 * "Ein Velociraptor übernimmt den technischen Support."
 *
 * Hinweis:
 *
 * Das fest eingetragene Passwort dient nur dieser Übung.
 * Echte Passwörter gehören nicht in den Quellcode.
 *
 * =============================================================
 * BONUS 7 - DAS INTERAKTIVE JURASSIC-OS-MENÜ
 * =============================================================
 *
 * Erweitert das Programm um ein Menü.
 *
 * Das Menü soll immer wieder angezeigt werden,
 * bis der Benutzer die Option 0 auswählt.
 *
 * ========================================
 *              JURASSIC OS
 * ========================================
 *
 * 1. Dinosaurier anzeigen
 * 2. Dinosaurier aufnehmen
 * 3. Dinosaurier umbenennen
 * 4. Dinosaurier suchen
 * 5. Futterbericht anzeigen
 * 6. Parkbudget anzeigen
 * 7. Gehegestatus anzeigen
 * 8. Genlabor öffnen
 * 0. Parkverwaltung beenden
 *
 * ========================================
 *
 * Verwendet eine while- oder do-while-Schleife.
 *
 * Beim Anzeigen des Futterberichts dürfen die
 * Futterkosten nicht erneut abgezogen werden.
 *
 * Wenn das Dinosaurier-Array erweitert wird,
 * müssen alle dazugehörigen Arrays ebenfalls
 * erweitert werden.
 *
 * Bei Auswahl 0:
 *
 * "SHUTTING DOWN JURASSIC OS..."
 * "SAVING DINOSAUR DATABASE..."
 * "BACKUP SUCCESSFUL..."
 * "ERROR: Dinosaur is sitting on the power button."
 *
 * =============================================================
 * BONUS 8 - DAS GEHEIME ENDE
 * =============================================================
 *
 * Ein unbekanntes Wesen erscheint vor dem Park.
 *
 * Name: Günthersaurus Rex
 * Gewicht: 6 kg
 * Nahrung: Thunfisch
 * Gefährlichkeit: Geschäftsführer
 *
 * Wenn ein Dinosaurier mit dem Namen
 * "Günthersaurus Rex" registriert wurde,
 * erscheint folgende Meldung:
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * Günther hat den Jurassic Park übernommen.
 *
 * Seine erste Amtshandlung:
 *
 * - Der T-Rex wird zum Praktikanten degradiert.
 * - Die Velociraptoren übernehmen die IT-Abteilung.
 * - Der Triceratops arbeitet in der Buchhaltung.
 * - Thunfisch wird zur offiziellen Parkwährung.
 * - Mousse erhält ein eigenes Schuhgehege.
 *
 * Die Dinosaurier haben 165 Millionen Jahre überlebt.
 *
 * Ob sie Günthers Management überleben,
 * wird das nächste Softwareupdate zeigen.
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - DER VOLLE DINOSAURIERPARK
 *
 * Beide neuen Dinosaurier besitzen ein positives
 * Gewicht und ein vorbereitetes Gehege.
 *
 * Erwartung:
 *
 * 5 Dinosaurier
 * 0 freie Gehege
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - DER UNGÜLTIGE DINOSAURIER
 *
 * Erster Dinosaurier:
 *
 * Name: Negativeosaurus
 * Gewicht: -500
 * Fleischfresser: true
 * Gehege vorbereitet: true
 *
 * Zweiter Dinosaurier:
 *
 * Name: Stegosaurus
 * Gewicht: 3000
 * Fleischfresser: false
 * Gehege vorbereitet: true
 *
 * Erwartung:
 *
 * Negativeosaurus wird abgelehnt.
 * Stegosaurus wird aufgenommen.
 *
 * 4 Dinosaurier
 * 1 freies Gehege
 * Keine Lücke im Array.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - DAS NICHT EXISTIERENDE GEHEGE
 *
 * Beim Umbenennen wird die Gehegenummer 99 eingegeben.
 *
 * Erwartung:
 *
 * ERROR 404: Dinosaur not found.
 *
 * Keine ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - NEGATIVE STEAKS
 *
 * Ein Dinosaurier benötigt -20 kg Futter.
 *
 * Erwartung:
 *
 * Fehlermeldung.
 * Im Futter-Array wird 0 gespeichert.
 * Der Park bleibt geschlossen.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - DER NORMALE PARKBETRIEB
 *
 * Dinosaurier: 5
 *
 * Futtermengen:
 *
 * Tyrannosaurus Rex:  80 kg
 * Velociraptor:       20 kg
 * Triceratops:        40 kg
 * Stegosaurus:        30 kg
 * Brachiosaurus:      20 kg
 *
 * Erwartung:
 *
 * Gesamtfutter: 190 kg
 * Futterkosten: 950.0 Euro
 * Restbudget: 50.0 Euro
 *
 * JURASSIC PARK IS OPEN!
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - DER T-REX ESKALIERT
 *
 * Der T-Rex benötigt alleine 500 kg Futter.
 *
 * Erwartung:
 *
 * Futterkosten von mindestens 2500 Euro.
 * Zu wenig Parkbudget.
 * Das Parkbudget bleibt bei 1000 Euro.
 *
 * ERROR 402: Insufficient dinosaur funding.
 *
 * PARK CLOSED!
 *
 * -------------------------------------------------------------
 *
 * TEST 7 - EXAKTES PARKBUDGET
 *
 * Alle Dinosaurier benötigen zusammen 200 kg Futter.
 * Jeder Dinosaurier benötigt mindestens 1 kg.
 *
 * Erwartung:
 *
 * Futterkosten: 1000.0 Euro
 * Restbudget: 0.0 Euro
 * Bestellung erfolgreich.
 *
 * JURASSIC PARK IS OPEN!
 *
 * -------------------------------------------------------------
 *
 * TEST 8 - DAS ARRAY WIRD ERWEITERT
 *
 * Alle fünf Gehege sind bereits belegt.
 *
 * Debuggosaurus Rex wird über Bonus 1 aufgenommen.
 *
 * Erwartung:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 * Dinosaurier: 6
 * Alle bisherigen Dinosaurier sind weiterhin vorhanden.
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
 * Ihr benötigt KEINE Kenntnisse der Paläontologie.
 * Ihr benötigt KEINE Zeitmaschine.
 * Ihr benötigt KEINE in Bernstein eingeschlossene Mücke.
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
 * VIEL ERFOLG, DINO-DEVELOPER!
 * =============================================================
 *
 * Die goldenen Regeln des Jurassic Parks:
 *
 * 1. Niemals Strings mit == vergleichen.
 *
 * 2. Niemals einen ungültigen Array-Index verwenden.
 *
 * 3. Niemals ohne Backup Dinosaurier erschaffen.
 *
 * 4. Niemals Velociraptoren Administratorrechte geben.
 *
 * 5. Niemals den T-Rex zum Code-Review einladen.
 *
 * 6. Niemals Dinosaurier mit JavaScript programmieren.
 *
 * 7. Niemals freitags einen Dinosaurier deployen.
 *
 * =============================================================
 *
 * Die vollständige Jurassic-Java-Filmreihe:
 *
 * Teil 1: Jurassic Park - Die Variablen
 * Teil 2: Vergessene Welt - Die Arrays
 * Teil 3: Jurassic Park III - Die Endlosschleife
 * Teil 4: Jurassic World - Die Methoden
 * Teil 5: Das gefallene Königreich der Exceptions
 * Teil 6: Jurassic World - Die Herrschaft der Objekte
 *
 * =============================================================
 *
 * [OK] Java detected
 * [OK] Scanner initialized
 * [OK] Arrays allocated
 * [OK] Dinosaurs loaded
 * [OK] Rubber duck connected
 * [ERROR] Rubber duck eaten
 *
 * LIFE FINDS A WAY.
 * JAVA FINDS AN EXCEPTION.
 *
 * =============================================================
 */
}
