package tag04.uebungen.schleifen;

public class Tierheim {
    /*
 * =============================================================
 * SHELTER OS - RISE OF THE INFINITE HAMSTER
 * =============================================================
 *
 * Günther hat beschlossen, das Tierheim zu digitalisieren.
 *
 * Sein Ziel:
 * Weniger Arbeit, mehr Thunfisch und langfristig Weltherrschaft.
 *
 * Das Entwicklerteam besteht aus:
 *
 * Günther - Geschäftsführer mit fragwürdigen Entscheidungen
 * Mousse  - Zuständig für die Vernichtung von Schuhen
 * Loop    - Hamster und Systemadministrator
 * Echo    - Akustisches Fehlermeldungssystem
 * Root    - Besitzt Rechte, die er nicht besitzen sollte
 *
 * Leider hat Günther das gesamte IT-Budget für einen
 * RGB-beleuchteten Thunfischautomaten ausgegeben.
 *
 * Jetzt seid ihr für die Entwicklung von ShelterOS zuständig.
 *
 * =============================================================
 * BEVOR IHR ANFANGT
 * =============================================================
 *
 * Versucht zunächst, die Aufgabe ohne Java-Code zu lösen.
 *
 * Überlegt euch:
 *
 * - Welche Informationen benötige ich?
 * - Welche Variablen muss ich erstellen?
 * - Welche Entscheidungen muss das Programm treffen?
 * - Was muss wiederholt werden?
 * - Wann soll die Wiederholung aufhören?
 *
 * Schreibt euren Lösungsweg zunächst als Kommentare.
 * Übersetzt anschließend die Kommentare in Java-Code.
 *
 * =============================================================
 * LEVEL 1 - THUNFISCH-AS-A-SERVICE
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Günther möchte fünf Dosen Thunfisch erhalten.
 *
 * Gebt mithilfe einer for-Schleife folgende Nachrichten aus:
 *
 * Günther erhält Dose 1
 * Günther erhält Dose 2
 * Günther erhält Dose 3
 * Günther erhält Dose 4
 * Günther erhält Dose 5
 *
 * Nach der Schleife:
 *
 * "Günther wurde gefüttert."
 * "Zufriedenheit konnte nicht gefunden werden."
 *
 * BONUS:
 *
 * Lasst den Benutzer entscheiden, wie viele Dosen
 * Günther erhalten soll.
 *
 * =============================================================
 * LEVEL 2 - MOUSSE VS. NIKE
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Mousse hat acht Schuhe im Mitarbeiterraum entdeckt.
 *
 * Solange noch Schuhe vorhanden sind, zerstört Mousse
 * pro Schleifendurchlauf einen Schuh.
 *
 * Gebt nach jedem Durchlauf die verbleibende Anzahl aus.
 *
 * Beispiel:
 *
 * Mousse zerstört einen Schuh.
 * Verbleibende Schuhe: 7
 *
 * Mousse zerstört einen Schuh.
 * Verbleibende Schuhe: 6
 *
 * ...
 *
 * Verbleibende Schuhe: 0
 *
 * "MISSION COMPLETE: Mitarbeiter sind jetzt barfuß."
 *
 * BONUS:
 *
 * Ein Schuh kostet 60 Euro.
 * Berechnet den gesamten verursachten Schaden.
 *
 * =============================================================
 * LEVEL 3 - ECHO HAT EINEN BUG
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Echo hat ein neues Softwareupdate erhalten.
 *
 * Seitdem wiederholt er alles, was man ihm sagt.
 *
 * Fragt den Benutzer:
 *
 * - Was soll Echo sagen?
 * - Wie oft soll Echo es sagen?
 *
 * Beispiel:
 *
 * Nachricht: Günther ist kein guter Geschäftsführer!
 * Wiederholungen: 3
 *
 * Echo 1: Günther ist kein guter Geschäftsführer!
 * Echo 2: Günther ist kein guter Geschäftsführer!
 * Echo 3: Günther ist kein guter Geschäftsführer!
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Die Nachbarn reichen eine Beschwerde ein."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * "ERROR: Echo befindet sich im Energiesparmodus."
 *
 * =============================================================
 * LEVEL 4 - LOOP UND DER SERVERNEUSTART
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: While-Schleife, Scanner und Operatoren
 * Zeit: ca. 5 Minuten
 *
 * Loop muss den Tierheimserver neu starten.
 *
 * Fragt den Benutzer nach der Anzahl der Sekunden
 * bis zum Neustart.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Neustart in: 5
 * Neustart in: 4
 * Neustart in: 3
 * Neustart in: 2
 * Neustart in: 1
 *
 * REBOOTING SHELTER OS...
 * LOADING HAMSTER DRIVERS...
 * SYSTEM ONLINE!
 *
 * Negative Zahlen und 0 sind nicht erlaubt.
 *
 * BONUS:
 *
 * Baut mithilfe von Thread.sleep(1000) und try-catch
 * eine Verzögerung von ungefähr einer Sekunde ein.
 *
 * Wenn die Wartezeit unterbrochen wird, soll der
 * Neustart abgebrochen werden.
 *
 * =============================================================
 * LEVEL 5 - GÜNTHER HAT KEINE KREDITKARTE MEHR
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Nachdem Günther 47.000 Dosen Thunfisch bestellt hat,
 * wurde seine Kreditkarte gesperrt.
 *
 * Pro Bestellung sind jetzt nur noch 1 bis 20 Dosen erlaubt.
 *
 * Fragt Günther nach der gewünschten Anzahl.
 *
 * Solange die Eingabe ungültig ist, muss erneut
 * nach der Anzahl gefragt werden.
 *
 * Beispiel:
 *
 * Anzahl: -5
 * ERROR: Negativer Thunfisch existiert nicht.
 *
 * Anzahl: 47000
 * ERROR: Die Buchhaltung hat einen Nervenzusammenbruch.
 *
 * Anzahl: 8
 * Bestellung erfolgreich!
 *
 * Eine Dose kostet 2.50 Euro.
 *
 * Berechnet die Gesamtkosten der Bestellung.
 *
 * BONUS:
 *
 * Günther besitzt ein Guthaben von 30 Euro.
 *
 * Überprüft zusätzlich, ob er sich die Bestellung
 * überhaupt leisten kann.
 *
 * =============================================================
 * LEVEL 6 - ROOT HAT DAS PASSWORT VERGESSEN
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Strings und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * Root möchte sich am Tierheimserver anmelden.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * Hamster1337
 *
 * Fragt den Benutzer so lange nach dem Passwort,
 * bis es korrekt eingegeben wurde.
 *
 * Bei einem falschen Passwort:
 *
 * ACCESS DENIED!
 *
 * Bei einem richtigen Passwort:
 *
 * ACCESS GRANTED!
 * Willkommen bei ShelterOS.
 *
 * BONUS:
 *
 * Root besitzt maximal drei Anmeldeversuche.
 *
 * Gebt nach jedem falschen Versuch aus, wie viele
 * Versuche noch vorhanden sind.
 *
 * Sind alle Versuche verbraucht:
 *
 * ACCOUNT LOCKED!
 * Root versucht jetzt, den Hamster zu bestechen.
 *
 * =============================================================
 * LEVEL 7 - DIE THUNFISCH-SPARDOSE
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Günther möchte einen goldenen Thunfischautomaten kaufen.
 *
 * Preis: 1000 Euro
 * Startguthaben: 0 Euro
 *
 * Fragt den Benutzer wiederholt, wie viel Geld
 * eingezahlt werden soll.
 *
 * Addiert jede gültige Einzahlung zum Guthaben.
 *
 * Einzahlungen müssen größer als 0 sein.
 *
 * Gebt nach jeder Einzahlung aus:
 *
 * - Aktuelles Guthaben
 * - Noch benötigter Betrag
 *
 * Sobald mindestens 1000 Euro vorhanden sind,
 * wird der Automat gekauft.
 *
 * Zieht den Kaufpreis vom Guthaben ab.
 *
 * Beispiel:
 *
 * Einzahlung: 400
 * Guthaben: 400 Euro
 * Fehlender Betrag: 600 Euro
 *
 * Einzahlung: 700
 *
 * ACHIEVEMENT UNLOCKED: GOLDEN TUNA MACHINE!
 * Restguthaben: 100 Euro
 *
 * =============================================================
 * LEVEL 8 - DIE TIERHEIMDATENBANK
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Tieren:
 *
 * Günther
 * Mousse
 * Loop
 * Echo
 * Root
 *
 * Gebt alle Tiere mithilfe einer for-Schleife aus.
 *
 * Beispiel:
 *
 * Gehege 1: Günther
 * Gehege 2: Mousse
 * Gehege 3: Loop
 * Gehege 4: Echo
 * Gehege 5: Root
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jedes Tier eine individuelle Nachricht aus.
 *
 * Günther: Geschäftsführer erkannt.
 * Mousse: WARNUNG: Schuhe sichern!
 * Loop: Systemadministrator online.
 * Echo: ERROR! ERROR! ERROR!
 * Root: Administratorrechte erkannt.
 *
 * =============================================================
 * LEVEL 9 - DAS TIERHEIM BEKOMMT ZUWACHS
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * Das Tierheim hat einen neuen Gebäudeflügel erhalten.
 *
 * Fragt den Benutzer, wie viele Gehege vorhanden sind.
 *
 * Die Anzahl muss größer als 0 sein.
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt anhand dieser Anzahl ein String-Array.
 *
 * Fragt anschließend für jedes Gehege nach einem Tiernamen.
 *
 * Speichert die Namen im Array.
 *
 * Gebt am Ende sämtliche Tiere aus.
 *
 * Beispiel:
 *
 * Anzahl der Gehege: 3
 *
 * Tier 1: Darth Hamster
 * Tier 2: Obi Wan Kaninobi
 * Tier 3: Professor Flausch
 *
 * ========================================
 *          NEUE TIERHEIMDATENBANK
 * ========================================
 *
 * Gehege 1: Darth Hamster
 * Gehege 2: Obi Wan Kaninobi
 * Gehege 3: Professor Flausch
 *
 * [OK] Alle Tiere wurden registriert.
 *
 * BONUS:
 *
 * Leere Tiernamen sind nicht erlaubt.
 * Fragt so lange erneut, bis ein Name eingegeben wurde.
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: HAMSTER NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Loop ist verschwunden.
 *
 * Vermutlich befindet er sich wieder im Servergehäuse.
 *
 * Erstellt ein Array mit den bekannten fünf Tieren.
 *
 * Fragt den Benutzer, welches Tier gesucht werden soll.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchtes Tier: loop
 *
 * Tier gefunden!
 * Name: Loop
 * Array-Index: 2
 * Gehegenummer: 3
 *
 * Wenn das Tier nicht gefunden wurde:
 *
 * ERROR 404: Animal not found.
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob das Tier gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Tiere bei der Suche überprüft wurden.
 *
 * =============================================================
 * LEVEL 11 - GÜNTHERS FUTTERSTATISTIK
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Arrays, Schleifen und Berechnungen
 * Zeit: ca. 10 Minuten
 *
 * Erstellt zwei Arrays.
 *
 * Tiernamen:
 *
 * Günther, Mousse, Loop, Echo, Root
 *
 * Futterbedarf in Gramm:
 *
 * 500, 800, 50, 100, 300
 *
 * Beide Arrays gehören zusammen.
 *
 * Das Tier an Index 0 benötigt die Futtermenge
 * aus Index 0 des anderen Arrays.
 *
 * Gebt für jedes Tier seinen Futterbedarf aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamte Futtermenge
 * - Durchschnittliche Futtermenge
 * - Höchste Futtermenge
 * - Niedrigste Futtermenge
 * - Name des hungrigsten Tieres
 *
 * Erwartetes Ergebnis:
 *
 * Gesamtfutter: 1750 Gramm
 * Durchschnitt: 350.0 Gramm
 * Hungrigstes Tier: Mousse
 * Höchster Bedarf: 800 Gramm
 * Niedrigster Bedarf: 50 Gramm
 *
 * Günther:
 * "Diese Statistik ist offensichtlich manipuliert."
 *
 * BONUS:
 *
 * Lasst den Benutzer die Futtermengen selbst eingeben.
 *
 * Negative Futtermengen müssen erneut abgefragt werden.
 *
 * =============================================================
 * LEVEL 12 - DAS TIERHEIM IST VOLL
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Das Tierheim besitzt fünf Gehege.
 *
 * Alle Gehege sind bereits belegt:
 *
 * Günther, Mousse, Loop, Echo, Root
 *
 * Vor der Tür steht ein neues Tier.
 *
 * Sein Name: Obi Wan Kaninobi
 *
 * Da Arrays eine feste Größe besitzen, kann das Tier
 * nicht einfach an das bestehende Array angehängt werden.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert alle bisherigen Tiere mithilfe einer Schleife
 * in das neue Array.
 *
 * Fügt Obi Wan Kaninobi hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt alle Tiere aus.
 *
 * [OK] Tierheim erfolgreich erweitert.
 * [ERROR] Baugenehmigung nicht gefunden.
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche Gehege
 * gebaut werden sollen.
 *
 * Ein Gehege kostet 50 Euro.
 * Das Tierheim besitzt ein Budget von 200 Euro.
 *
 * Eine Erweiterung ist nur bei ausreichendem Budget erlaubt.
 *
 * =============================================================
 * LEVEL 13 - MOUSSES SCHUH-SHOP
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Menüs, Schleifen, Scanner und Bedingungen
 * Zeit: ca. 15 Minuten
 *
 * Mousse hat beschlossen, sein Hobby zu monetarisieren.
 *
 * Er verkauft jetzt Schuhe, um sie anschließend
 * selbst wieder zerstören zu können.
 *
 * Startguthaben des Benutzers: 200 Euro
 * Schuhbestand des Benutzers: 0
 *
 * Erstellt folgendes Menü:
 *
 * ========================================
 *          MOUSSES SCHUH-SHOP
 * ========================================
 *
 * 1. Schuhe kaufen
 * 2. Schuhe verkaufen
 * 3. Mousse einen Schuh geben
 * 4. Schuhbestand anzeigen
 * 5. Guthaben anzeigen
 * 0. Shop verlassen
 *
 * ========================================
 *
 * Das Menü soll so lange wiederholt werden,
 * bis der Benutzer die 0 eingibt.
 *
 * OPTION 1:
 *
 * Ein Schuh kostet 20 Euro.
 *
 * Fragt nach der gewünschten Anzahl.
 * Überprüft, ob genügend Guthaben vorhanden ist.
 * Aktualisiert Guthaben und Schuhbestand.
 *
 * OPTION 2:
 *
 * Ein Schuh kann für 10 Euro verkauft werden.
 *
 * Es dürfen nicht mehr Schuhe verkauft werden,
 * als tatsächlich vorhanden sind.
 *
 * OPTION 3:
 *
 * Wenn mindestens ein Schuh vorhanden ist,
 * wird dieser aus dem Bestand entfernt.
 *
 * "Mousse zerstört den Schuh."
 * "Mousse erhält +100 Zufriedenheit."
 *
 * OPTION 4:
 *
 * Gebt den aktuellen Schuhbestand aus.
 *
 * OPTION 5:
 *
 * Gebt das aktuelle Guthaben aus.
 *
 * OPTION 0:
 *
 * Beendet das Programm.
 *
 * "Vielen Dank für euren Besuch."
 * "Bitte verlasst den Shop barfuß."
 *
 * Negative Mengen und ungültige Menüeingaben
 * müssen abgefangen werden.
 *
 * Guthaben und Schuhbestand dürfen niemals negativ sein.
 *
 * =============================================================
 * LEVEL 14 - FINAL BOSS
 * SHELTER OS: ENTERPRISE EDITION
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 30-45 Minuten
 *
 * Günther hat das Tierheim an die Börse gebracht.
 *
 * Leider besitzt das Unternehmen weder eine funktionierende
 * Software noch einen funktionierenden Geschäftsplan.
 *
 * Entwickelt ein Verwaltungssystem für das Tierheim.
 *
 * STARTBEDINGUNGEN:
 *
 * Tierheimkapazität: 5
 * Registrierte Tiere: 3
 * Budget: 250 Euro
 * Futterbestand: 20 Portionen
 *
 * Vorhandene Tiere:
 *
 * Günther
 * Mousse
 * Loop
 *
 * ========================================
 *        SHELTER OS ENTERPRISE
 * ========================================
 *
 * 1. Tiere anzeigen
 * 2. Tier aufnehmen
 * 3. Tier umbenennen
 * 4. Tier suchen
 * 5. Futter kaufen
 * 6. Alle Tiere füttern
 * 7. Tierheim erweitern
 * 8. Spende erhalten
 * 9. Tierheimstatus anzeigen
 * 0. Programm beenden
 *
 * ========================================
 *
 * Das Menü soll wiederholt angezeigt werden,
 * bis der Benutzer das Programm beendet.
 *
 * -------------------------------------------------------------
 * OPTION 1 - TIERE ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt alle registrierten Tiere mit Gehegenummer aus.
 *
 * Freie Gehege sollen nicht als null ausgegeben werden.
 *
 * -------------------------------------------------------------
 * OPTION 2 - TIER AUFNEHMEN
 * -------------------------------------------------------------
 *
 * Fragt nach:
 *
 * - Name des Tieres
 * - Alter des Tieres
 * - Ist das Tier geimpft?
 *
 * Ein Tier darf aufgenommen werden, wenn:
 *
 * - Der Name nicht leer ist.
 * - Das Alter nicht negativ ist.
 * - Das Tier geimpft ist.
 * - Ein freies Gehege vorhanden ist.
 *
 * Speichert den Namen im nächsten freien Array-Platz.
 *
 * Aktualisiert die Anzahl der registrierten Tiere.
 *
 * Alter und Impfstatus müssen in dieser Übung
 * nicht dauerhaft gespeichert werden.
 *
 * -------------------------------------------------------------
 * OPTION 3 - TIER UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt alle Tiere mit ihrer Gehegenummer an.
 *
 * Fragt nach der Gehegenummer und dem neuen Namen.
 *
 * Überprüft, ob das Gehege tatsächlich belegt ist
 * und der neue Name nicht leer ist.
 *
 * Überschreibt den bisherigen Namen.
 *
 * -------------------------------------------------------------
 * OPTION 4 - TIER SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach einem Tiernamen.
 *
 * Durchsucht das Array.
 *
 * Gebt aus, ob und wo das Tier gefunden wurde.
 *
 * Groß- und Kleinschreibung spielen keine Rolle.
 *
 * -------------------------------------------------------------
 * OPTION 5 - FUTTER KAUFEN
 * -------------------------------------------------------------
 *
 * Eine Futterportion kostet 2.50 Euro.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Wenn genügend Budget vorhanden ist:
 *
 * - Budget reduzieren
 * - Futterbestand erhöhen
 *
 * Negative Mengen und 0 sind nicht erlaubt.
 *
 * -------------------------------------------------------------
 * OPTION 6 - ALLE TIERE FÜTTERN
 * -------------------------------------------------------------
 *
 * Jedes Tier benötigt in dieser Übung zwei Futterportionen.
 *
 * Günther benötigt drei zusätzliche Portionen,
 * weil er laut eigener Aussage Geschäftsführer ist.
 *
 * Berechnet zunächst den gesamten Futterbedarf.
 *
 * Wenn ausreichend Futter vorhanden ist,
 * füttert alle Tiere mithilfe einer Schleife.
 *
 * Reduziert den Futterbestand entsprechend.
 *
 * Beispiel:
 *
 * Günther erhält 5 Portionen.
 * Mousse erhält 2 Portionen.
 * Loop erhält 2 Portionen.
 *
 * Verbleibendes Futter: 11 Portionen
 *
 * Wenn nicht ausreichend Futter vorhanden ist,
 * findet keine Fütterung statt.
 *
 * -------------------------------------------------------------
 * OPTION 7 - TIERHEIM ERWEITERN
 * -------------------------------------------------------------
 *
 * Ein neues Gehege kostet 50 Euro.
 *
 * Fragt nach der Anzahl der gewünschten neuen Gehege.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Kosten.
 *
 * Wenn das Budget ausreicht:
 *
 * - Erstellt ein entsprechend größeres Array.
 * - Kopiert die vorhandenen Tiere.
 * - Ersetzt das bisherige Array.
 * - Zieht die Kosten vom Budget ab.
 *
 * -------------------------------------------------------------
 * OPTION 8 - SPENDE ERHALTEN
 * -------------------------------------------------------------
 *
 * Fragt nach der Höhe der Spende.
 *
 * Die Spende muss größer als 0 sein.
 *
 * Addiert den Betrag zum Budget.
 *
 * "Günther bedankt sich für die finanzielle Unterstützung
 *  seiner Weltherrschaft."
 *
 * -------------------------------------------------------------
 * OPTION 9 - TIERHEIMSTATUS
 * -------------------------------------------------------------
 *
 * Gebt folgende Informationen aus:
 *
 * ========================================
 *             SHELTER REPORT
 * ========================================
 *
 * Registrierte Tiere: 3
 * Gesamtkapazität: 5
 * Freie Gehege: 2
 * Futterbestand: 20 Portionen
 * Budget: 250 Euro
 *
 * ========================================
 *
 * Bei einem Budget unter 10 Euro:
 *
 * WARNUNG: Günthers Finanzmanagement erkannt.
 *
 * Wenn alle Gehege belegt sind:
 *
 * WARNUNG: AnimalArray is full.
 *
 * Wenn kein Futter vorhanden ist:
 *
 * CRITICAL ERROR: HungryAnimalsException.
 *
 * -------------------------------------------------------------
 * OPTION 0 - PROGRAMM BEENDEN
 * -------------------------------------------------------------
 *
 * SHUTTING DOWN SHELTER OS...
 * SAVING ANIMAL DATABASE...
 * BACKUP SUCCESSFUL...
 *
 * ERROR: Günther sitzt auf dem Ausschaltknopf.
 *
 * =============================================================
 * BONUS - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt folgende Erfolge beim Anzeigen des Tierheimstatus:
 *
 * Mindestens 10 registrierte Tiere:
 * "ACHIEVEMENT: Animal Collector"
 *
 * Mindestens 100 Futterportionen:
 * "ACHIEVEMENT: Prepper Hamster"
 *
 * Mindestens 1000 Euro Budget:
 * "ACHIEVEMENT: Capitalist Cat"
 *
 * Kein Geld und kein Futter:
 * "ACHIEVEMENT: Günther's Management Simulator"
 *
 * Mindestens 20 Tiere, 200 Futterportionen und 5000 Euro:
 *
 * "SECRET ENDING: WORLD DOMINATION UNLOCKED!"
 *
 * =============================================================
 * ALLGEMEINE REGELN
 * =============================================================
 *
 * Verwendet ausschließlich bisher behandelte Themen.
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Scanner
 * - Arrays
 * - While-Schleifen
 * - Do-While-Schleifen
 * - For-Schleifen
 *
 * Ihr benötigt keine ArrayList, eigenen Methoden,
 * zusätzlichen Klassen oder Datenbanken.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * die erwarteten Datentypen eingibt.
 *
 * Achtet auf die nextLine()-Falle.
 * Schließt euren Scanner am Ende des Programms.
 *
 * Die Futterpreise, Futtermengen und Aufnahmeregeln
 * sind vereinfachte Regeln für diese Programmierübung.
 *
 * =============================================================
 * WICHTIG
 * =============================================================
 *
 * Ihr müsst nicht direkt wissen, wie das gesamte
 * Programm funktioniert.
 *
 * Beginnt mit einer kleinen Funktion.
 * Testet diese.
 * Ergänzt anschließend die nächste Funktion.
 *
 * Ein großes Programm besteht letztendlich aus
 * vielen kleinen Problemen, die ihr einzeln lösen könnt.
 *
 * =============================================================
 *
 * Günther: "Ist die Software schon fertig?"
 *
 * Entwickler: "Wir sind noch in der Planungsphase."
 *
 * Günther: "Dann verkauft schon mal die Premium-Version."
 *
 * =============================================================
 */
}
