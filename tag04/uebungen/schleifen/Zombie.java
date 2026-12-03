package tag04.uebungen.schleifen;

public class Zombie {
    /*
 * =============================================================
 * THE WALKING DEAD CODE - INFINITE APOCALYPSE
 * =============================================================
 *
 * Wir schreiben das Jahr 2035.
 *
 * Ein Entwickler hat am Freitag um 16:59 Uhr ein Update
 * auf dem Produktionsserver installiert.
 *
 * Was danach geschah:
 *
 * - 99 Prozent der Menschheit wurden zu Zombies.
 * - Stack Overflow ist nicht mehr erreichbar.
 * - Windows möchte trotzdem ein Update installieren.
 * - Die letzten Überlebenden ernähren sich von Dosenravioli.
 * - Projektmanager fragen weiterhin nach dem Projektstatus.
 *
 * Ihr befindet euch im letzten funktionierenden Bunker:
 *
 * BUNKER 404 - HUMANITY NOT FOUND
 *
 * Eure Aufgabe ist es, ApocalypseOS zu entwickeln und
 * das Überleben der Menschheit sicherzustellen.
 *
 * Eure einzigen Waffen:
 *
 * Java, ein Scanner und euer bisheriges Wissen.
 *
 * =============================================================
 * BEVOR IHR ANFANGT
 * =============================================================
 *
 * Überlegt euch zunächst einen Lösungsweg, ohne direkt
 * Java-Code zu schreiben.
 *
 * - Was soll mein Programm machen?
 * - Welche Informationen benötige ich?
 * - Welche Variablen benötige ich?
 * - Welche Entscheidungen muss das Programm treffen?
 * - Welche Vorgänge müssen wiederholt werden?
 * - Wann soll eine Schleife beendet werden?
 *
 * Schreibt euren Lösungsweg zunächst als Kommentare.
 * Übersetzt anschließend die Kommentare in Java-Code.
 *
 * Ihr müsst nicht direkt die gesamte Lösung kennen.
 *
 * =============================================================
 * LEVEL 1 - HELLO ZOMBIE
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Vor dem Bunker befinden sich zehn Zombies.
 *
 * Gebt mithilfe einer for-Schleife folgende Meldungen aus:
 *
 * Zombie 1 wurde entdeckt.
 * Zombie 2 wurde entdeckt.
 * Zombie 3 wurde entdeckt.
 * ...
 * Zombie 10 wurde entdeckt.
 *
 * Nach der Schleife:
 *
 * "SCAN COMPLETE!"
 * "10 Zombies gefunden."
 * "0 intelligente Lebensformen gefunden."
 *
 * BONUS:
 *
 * Lasst den Benutzer entscheiden, wie viele Zombies
 * sich vor dem Bunker befinden.
 *
 * =============================================================
 * LEVEL 2 - DER LETZTE KAFFEE
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Der letzte Java-Entwickler im Bunker besitzt noch
 * acht Tassen Kaffee.
 *
 * Solange Kaffee vorhanden ist, trinkt er pro
 * Schleifendurchlauf eine Tasse.
 *
 * Gebt nach jedem Durchlauf den verbleibenden
 * Kaffeebestand aus.
 *
 * Beispiel:
 *
 * Entwickler trinkt Kaffee.
 * Verbleibende Tassen: 7
 *
 * Entwickler trinkt Kaffee.
 * Verbleibende Tassen: 6
 *
 * ...
 *
 * Verbleibende Tassen: 0
 *
 * CRITICAL ERROR: CoffeeNotFoundException
 *
 * "Der Entwickler ist jetzt gefährlicher als die Zombies."
 *
 * BONUS:
 *
 * Jede Tasse Kaffee liefert in unserem Spiel
 * zehn virtuelle Energiepunkte.
 *
 * Berechnet die insgesamt erhaltenen Energiepunkte.
 *
 * =============================================================
 * LEVEL 3 - ZOMBIE RADIO FM
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Der Bunker besitzt ein altes Funkgerät.
 *
 * Um andere Überlebende zu erreichen, soll eine
 * Nachricht mehrfach gesendet werden.
 *
 * Fragt den Benutzer:
 *
 * - Welche Nachricht soll gesendet werden?
 * - Wie oft soll sie gesendet werden?
 *
 * Beispiel:
 *
 * Nachricht: Bunker 404 benötigt dringend Ravioli!
 * Wiederholungen: 3
 *
 * FUNK 1: Bunker 404 benötigt dringend Ravioli!
 * FUNK 2: Bunker 404 benötigt dringend Ravioli!
 * FUNK 3: Bunker 404 benötigt dringend Ravioli!
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Die Zombies haben den Funkkanal abonniert."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * "ERROR: Keine Nachricht wurde gesendet."
 *
 * =============================================================
 * LEVEL 4 - DIE BUNKERTÜR
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und While-Schleife
 * Zeit: ca. 5 Minuten
 *
 * Eine Gruppe Zombies nähert sich dem Bunker.
 *
 * Die automatische Bunkertür muss geschlossen werden.
 *
 * Fragt den Benutzer, wie viele Sekunden der
 * Countdown dauern soll.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Bunkertür schließt in: 5
 * Bunkertür schließt in: 4
 * Bunkertür schließt in: 3
 * Bunkertür schließt in: 2
 * Bunkertür schließt in: 1
 *
 * BUNKER LOCKED!
 *
 * ERROR: Der Projektmanager steht noch draußen.
 *
 * Negative Zahlen und 0 sind nicht erlaubt.
 *
 * BONUS:
 *
 * Baut mithilfe von Thread.sleep(1000) und try-catch
 * eine Verzögerung von ungefähr einer Sekunde ein.
 *
 * Falls die Wartezeit unterbrochen wird, soll der
 * Countdown abgebrochen werden.
 *
 * In diesem Fall darf die erfolgreiche Schließung
 * nicht ausgegeben werden.
 *
 * =============================================================
 * LEVEL 5 - DIE RAVIOLI-RATIONIERUNG
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Aufgrund der Lebensmittelknappheit darf jeder
 * Überlebende maximal fünf Dosen Ravioli erhalten.
 *
 * Fragt den Benutzer nach der gewünschten Anzahl.
 *
 * Erlaubt sind Werte zwischen 1 und 5.
 *
 * Solange die Eingabe ungültig ist, muss erneut
 * nach der Anzahl gefragt werden.
 *
 * Beispiel:
 *
 * Anzahl: -3
 *
 * ERROR: Negative Ravioli wurden nicht gefunden.
 *
 * Anzahl: 500
 *
 * ERROR: Du bist ein Überlebender, kein Staubsauger.
 *
 * Anzahl: 3
 *
 * RATION APPROVED!
 *
 * Eine Dose besitzt in unserem Spiel 400 Energiepunkte.
 *
 * Berechnet die insgesamt erhaltenen Energiepunkte.
 *
 * BONUS:
 *
 * Im Lager befinden sich nur noch vier Dosen.
 *
 * Überprüft zusätzlich, ob genügend Ravioli
 * vorhanden sind.
 *
 * Aktualisiert bei erfolgreicher Ausgabe den Bestand.
 *
 * =============================================================
 * LEVEL 6 - DER LETZTE ADMINISTRATOR
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Strings und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * Der Zugang zum Bunkercomputer ist passwortgeschützt.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * Ravioli1337
 *
 * Fragt den Benutzer so lange nach dem Passwort,
 * bis es korrekt eingegeben wurde.
 *
 * Groß- und Kleinschreibung müssen berücksichtigt werden.
 *
 * Bei falschem Passwort:
 *
 * ACCESS DENIED!
 * "Bist du möglicherweise ein Zombie?"
 *
 * Bei korrektem Passwort:
 *
 * ACCESS GRANTED!
 * "Willkommen bei ApocalypseOS."
 *
 * BONUS:
 *
 * Der Benutzer besitzt maximal drei Anmeldeversuche.
 *
 * Gebt nach jedem falschen Versuch aus, wie viele
 * Versuche noch vorhanden sind.
 *
 * Sind alle Versuche verbraucht:
 *
 * ACCOUNT LOCKED!
 * "Der Benutzer wurde als Windows-Update klassifiziert."
 *
 * Das Passwort dient ausschließlich dieser Übung.
 *
 * =============================================================
 * LEVEL 7 - DER NOTSTROMGENERATOR
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Der Bunker benötigt 100 Liter Treibstoff, um seinen
 * Notstromgenerator zu starten.
 *
 * Aktueller Treibstoffbestand: 0 Liter
 *
 * Fragt den Benutzer wiederholt, wie viele Liter
 * Treibstoff bei einer Suche gefunden wurden.
 *
 * Addiert jede gültige Menge zum bisherigen Bestand.
 *
 * Die eingegebene Menge muss größer als 0 sein.
 *
 * Gebt nach jeder gültigen Eingabe aus:
 *
 * - Aktueller Treibstoffbestand
 * - Noch benötigter Treibstoff
 *
 * Sobald mindestens 100 Liter vorhanden sind,
 * wird der Generator gestartet.
 *
 * Dabei werden 100 Liter verbraucht.
 *
 * Beispiel:
 *
 * Gefundener Treibstoff: 30
 * Aktueller Bestand: 30 Liter
 * Fehlender Treibstoff: 70 Liter
 *
 * Gefundener Treibstoff: 80
 *
 * GENERATOR ONLINE!
 * Verbleibender Treibstoff: 10 Liter
 *
 * "WLAN wieder verfügbar."
 * "Die Menschheit hat wieder Hoffnung."
 *
 * BONUS:
 *
 * Zählt, wie viele erfolgreiche Suchaktionen
 * benötigt wurden.
 *
 * =============================================================
 * LEVEL 8 - DIE LETZTEN ÜBERLEBENDEN
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Überlebenden:
 *
 * Rick Grimes
 * Daryl Dixon
 * Michonne
 * Glenn Rhee
 * Günther
 *
 * Gebt alle Überlebenden mithilfe einer for-Schleife aus.
 *
 * Beispiel:
 *
 * Überlebender 1: Rick Grimes
 * Überlebender 2: Daryl Dixon
 * Überlebender 3: Michonne
 * Überlebender 4: Glenn Rhee
 * Überlebender 5: Günther
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jeden Überlebenden eine individuelle
 * Beschreibung aus.
 *
 * Rick Grimes:
 * "Gruppenleiter. Hält gerne dramatische Reden."
 *
 * Daryl Dixon:
 * "Hat seit drei Staffeln nicht geduscht."
 *
 * Michonne:
 * "Problemlösung durch Katana."
 *
 * Glenn Rhee:
 * "Zuständig für Pizza und Ressourcenbeschaffung."
 *
 * Günther:
 * "Katze. Hat die Apokalypse nicht einmal bemerkt."
 *
 * =============================================================
 * LEVEL 9 - BUNKER 404 BEKOMMT ZUWACHS
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * Im Bunker wurde ein neuer Schlafbereich eingerichtet.
 *
 * Fragt den Benutzer, wie viele Schlafplätze
 * zur Verfügung stehen.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt anhand dieser Anzahl ein String-Array.
 *
 * Fragt anschließend für jeden Schlafplatz
 * nach dem Namen eines Überlebenden.
 *
 * Speichert die Namen im Array.
 *
 * Gebt anschließend alle registrierten Personen aus.
 *
 * Beispiel:
 *
 * Anzahl der Schlafplätze: 3
 *
 * Überlebender 1: Max Mustermann
 * Überlebender 2: Darth Ravioli
 * Überlebender 3: Professor Survival
 *
 * ========================================
 *           BUNKER DATABASE
 * ========================================
 *
 * Schlafplatz 1: Max Mustermann
 * Schlafplatz 2: Darth Ravioli
 * Schlafplatz 3: Professor Survival
 *
 * [OK] Alle Überlebenden wurden registriert.
 *
 * BONUS:
 *
 * Leere Namen sind nicht erlaubt.
 *
 * Fragt so lange erneut nach dem Namen,
 * bis eine gültige Eingabe erfolgt.
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: HUMAN NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Ein Überlebender wird vermisst.
 *
 * Erstellt folgendes Array:
 *
 * Rick Grimes
 * Daryl Dixon
 * Michonne
 * Glenn Rhee
 * Günther
 *
 * Fragt den Benutzer, nach welcher Person
 * gesucht werden soll.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchte Person: michonne
 *
 * Überlebender gefunden!
 * Name: Michonne
 * Array-Index: 2
 * Schlafplatz: 3
 *
 * Wenn die Person nicht gefunden wurde:
 *
 * ERROR 404: Survivor not found.
 *
 * "Bitte überprüfen Sie den nächstgelegenen Zombie."
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob die gesuchte Person gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Personen überprüft wurden.
 *
 * =============================================================
 * LEVEL 11 - DIE RAVIOLI-STATISTIK
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Parallele Arrays und Berechnungen
 * Zeit: ca. 10 Minuten
 *
 * Die Bunkerleitung möchte wissen, wer die meisten
 * Lebensmittel verbraucht.
 *
 * Erstellt zwei Arrays.
 *
 * Überlebende:
 *
 * Rick Grimes
 * Daryl Dixon
 * Michonne
 * Glenn Rhee
 * Günther
 *
 * Verbrauchte Konservendosen:
 *
 * 3, 5, 2, 4, 8
 *
 * Beide Arrays gehören zusammen.
 *
 * Die Person an Index 0 hat die Anzahl an Dosen
 * aus Index 0 des anderen Arrays verbraucht.
 *
 * Gebt zunächst alle Personen mit ihrem Verbrauch aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamtverbrauch
 * - Durchschnittlicher Verbrauch
 * - Höchster Verbrauch
 * - Niedrigster Verbrauch
 * - Name der Person mit dem höchsten Verbrauch
 * - Name der Person mit dem niedrigsten Verbrauch
 *
 * Bei einem Gleichstand genügt jeweils die erste Person.
 *
 * Erwartetes Ergebnis:
 *
 * ========================================
 *          BUNKER FOOD ANALYSIS
 * ========================================
 *
 * Überlebende: 5
 * Verbrauchte Dosen: 22
 * Durchschnitt: 4.4 Dosen
 *
 * Höchster Verbrauch: Günther
 * Verbrauch: 8 Dosen
 *
 * Niedrigster Verbrauch: Michonne
 * Verbrauch: 2 Dosen
 *
 * ========================================
 *
 * Günther:
 * "Ich bin eine Katze. Ich habe Sonderrechte."
 *
 * BONUS:
 *
 * Lasst den Benutzer den Verbrauch jeder Person
 * selbst eingeben.
 *
 * Negative Werte müssen erneut abgefragt werden.
 *
 * =============================================================
 * LEVEL 12 - DER BUNKER IST VOLL
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Der Bunker besitzt fünf Schlafplätze.
 *
 * Alle Plätze sind bereits belegt:
 *
 * Rick Grimes
 * Daryl Dixon
 * Michonne
 * Glenn Rhee
 * Günther
 *
 * Plötzlich steht Chuck Norris vor dem Bunker.
 *
 * Die Zombies haben daraufhin das Land verlassen.
 *
 * Da Arrays eine feste Größe besitzen, kann Chuck Norris
 * nicht einfach an das bestehende Array angehängt werden.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert alle bisherigen Überlebenden mithilfe
 * einer for-Schleife in das neue Array.
 *
 * Fügt anschließend Chuck Norris hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt alle Überlebenden und die neue Kapazität aus.
 *
 * Erwartetes Ergebnis:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * Schlafplatz 1: Rick Grimes
 * Schlafplatz 2: Daryl Dixon
 * Schlafplatz 3: Michonne
 * Schlafplatz 4: Glenn Rhee
 * Schlafplatz 5: Günther
 * Schlafplatz 6: Chuck Norris
 *
 * [OK] Bunker erfolgreich erweitert.
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche
 * Schlafplätze gebaut werden sollen.
 *
 * Ein zusätzlicher Schlafplatz kostet 20 Ressourcenpunkte.
 *
 * Der Bunker besitzt 100 Ressourcenpunkte.
 *
 * Eine Erweiterung ist nur bei ausreichenden Ressourcen
 * und einer Anzahl größer als 0 erlaubt.
 *
 * =============================================================
 * LEVEL 13 - ZOMBIE SURVIVAL SIMULATOR
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Schleifen, Scanner, Bedingungen und Operatoren
 * Zeit: ca. 15-25 Minuten
 *
 * Entwickelt ein kleines rundenbasiertes Survival-Spiel.
 *
 * Ihr seid allein in einem verlassenen Supermarkt.
 *
 * Leider befinden sich dort auch mehrere Zombies.
 *
 * STARTWERTE:
 *
 * Lebenspunkte: 100
 * Energiepunkte: 50
 * Konservendosen: 3
 * Medikits: 2
 * Zombies: 5
 * Erfolgreich entkommen: false
 *
 * Solange ihr noch Lebenspunkte besitzt und nicht
 * entkommen seid, soll folgendes Menü angezeigt werden:
 *
 * ========================================
 *          ZOMBIE SURVIVAL SIMULATOR
 * ========================================
 *
 * 1. Zombie bekämpfen
 * 2. Konservendose essen
 * 3. Medikit verwenden
 * 4. Hinter einem Regal verstecken
 * 5. Flucht versuchen
 * 6. Status anzeigen
 * 0. Spiel beenden
 *
 * ========================================
 *
 * OPTION 1 - ZOMBIE BEKÄMPFEN:
 *
 * Voraussetzung:
 *
 * - Mindestens ein Zombie vorhanden
 * - Mindestens zehn Energiepunkte vorhanden
 *
 * Bei einem erfolgreichen Kampf:
 *
 * - Anzahl der Zombies um eins reduzieren
 * - Energiepunkte um zehn reduzieren
 * - Lebenspunkte um 15 reduzieren
 *
 * "Zombie erfolgreich deinstalliert."
 *
 * Wenn kein Zombie mehr vorhanden ist:
 *
 * "ERROR: ZombieNotFoundException"
 *
 * Bei zu wenig Energie:
 *
 * "ERROR: Spieler befindet sich im Energiesparmodus."
 *
 * OPTION 2 - KONSERVENDOSE ESSEN:
 *
 * Wenn mindestens eine Dose vorhanden ist:
 *
 * - Konservenbestand um eins reduzieren
 * - Energiepunkte um 25 erhöhen
 *
 * Die Energiepunkte dürfen maximal 100 betragen.
 *
 * "Ravioli.exe wurde erfolgreich ausgeführt."
 *
 * Wenn keine Dose vorhanden ist:
 *
 * "ERROR: RavioliNotFoundException"
 *
 * OPTION 3 - MEDIKIT VERWENDEN:
 *
 * Wenn mindestens ein Medikit vorhanden ist und
 * die Lebenspunkte unter 100 liegen:
 *
 * - Lebenspunkte um 30 erhöhen
 * - Medikits um eins reduzieren
 *
 * Die Lebenspunkte dürfen maximal 100 betragen.
 *
 * Bei voller Gesundheit wird kein Medikit verbraucht.
 *
 * OPTION 4 - VERSTECKEN:
 *
 * Der Spieler versteckt sich hinter einem Regal.
 *
 * Er erhält zehn Energiepunkte zurück.
 *
 * Wenn noch Zombies vorhanden sind, verliert er
 * gleichzeitig fünf Lebenspunkte.
 *
 * Die Energiepunkte dürfen maximal 100 betragen.
 *
 * "Die Zombies haben offenbar ein schlechtes WLAN-Signal."
 *
 * OPTION 5 - FLUCHT VERSUCHEN:
 *
 * Der Spieler kann erfolgreich entkommen, wenn:
 *
 * - Keine Zombies mehr vorhanden sind.
 * - Mindestens 20 Energiepunkte vorhanden sind.
 * - Mindestens ein Lebenspunkt vorhanden ist.
 *
 * Bei erfolgreicher Flucht wird die Schleife beendet.
 *
 * Wenn eine Voraussetzung nicht erfüllt ist,
 * erscheint eine entsprechende Fehlermeldung.
 *
 * OPTION 6 - STATUS ANZEIGEN:
 *
 * ========================================
 *            SURVIVOR STATUS
 * ========================================
 *
 * Lebenspunkte: 100
 * Energiepunkte: 50
 * Konservendosen: 3
 * Medikits: 2
 * Verbleibende Zombies: 5
 *
 * ========================================
 *
 * OPTION 0 - SPIEL BEENDEN:
 *
 * Beendet die Spielschleife.
 *
 * "Der Spieler hat das Spiel freiwillig verlassen."
 *
 * UNGÜLTIGE EINGABE:
 *
 * "ERROR 404: Aktion nicht gefunden."
 *
 * Ungültige Aktionen dürfen keine Spielwerte verändern.
 *
 * Lebenspunkte, Energiepunkte und Gegenstände dürfen
 * niemals negativ werden.
 *
 * -------------------------------------------------------------
 * SPIELENDE
 * -------------------------------------------------------------
 *
 * Wenn der Spieler keine Lebenspunkte mehr besitzt:
 *
 * GAME OVER!
 *
 * "Du bist jetzt Teil der Zombie-Community."
 *
 * Wenn der Spieler erfolgreich entkommen ist:
 *
 * VICTORY!
 *
 * "ACHIEVEMENT UNLOCKED: HUMANITY NOT FOUND!"
 *
 * Wenn der Spieler freiwillig beendet:
 *
 * "Spielstand wurde nicht gespeichert."
 * "Cloud-Server wurde von Zombies gefressen."
 *
 * BONUS:
 *
 * Zählt die Anzahl der besiegten Zombies,
 * verbrauchten Medikits und gegessenen Konservendosen.
 *
 * Gebt am Ende eine vollständige Spielstatistik aus.
 *
 * =============================================================
 * LEVEL 14 - FINAL BOSS
 * APOCALYPSE OS: BUNKER MANAGEMENT SYSTEM
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 45-60 Minuten
 *
 * Die Menschheit benötigt ein Verwaltungssystem
 * für ihre letzten Überlebenden.
 *
 * Leider hat der bisherige Administrator versucht,
 * sämtliche Informationen in einer einzigen
 * String-Variable zu speichern.
 *
 * Er wurde mittlerweile zum Projektmanager befördert.
 *
 * Entwickelt ein vollständiges Bunker-Verwaltungssystem.
 *
 * -------------------------------------------------------------
 * STARTBEDINGUNGEN
 * -------------------------------------------------------------
 *
 * Bunkerkapazität: 5 Personen
 * Registrierte Überlebende: 3
 * Konservenbestand: 30 Dosen
 * Ressourcenpunkte: 200
 * Vergangene Tage: 0
 *
 * Bereits vorhandene Überlebende:
 *
 * Index 0: Rick Grimes
 * Index 1: Daryl Dixon
 * Index 2: Michonne
 * Index 3: null
 * Index 4: null
 *
 * ========================================
 *              APOCALYPSE OS
 * ========================================
 *
 *  1. Überlebende anzeigen
 *  2. Überlebenden aufnehmen
 *  3. Überlebenden umbenennen
 *  4. Überlebenden suchen
 *  5. Ressourcen suchen
 *  6. Konserven kaufen
 *  7. Alle Überlebenden versorgen
 *  8. Bunker erweitern
 *  9. Nächsten Tag starten
 * 10. Bunkerstatus anzeigen
 *  0. Programm beenden
 *
 * ========================================
 *
 * Das Menü soll so lange wiederholt werden,
 * bis der Benutzer die 0 eingibt.
 *
 * Sämtliche Bestände und Spielwerte müssen zwischen
 * den einzelnen Menüdurchläufen erhalten bleiben.
 *
 * -------------------------------------------------------------
 * OPTION 1 - ÜBERLEBENDE ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt alle registrierten Überlebenden mit ihrer
 * Schlafplatznummer aus.
 *
 * Freie Array-Plätze sollen nicht als null
 * ausgegeben werden.
 *
 * Beispiel:
 *
 * Schlafplatz 1: Rick Grimes
 * Schlafplatz 2: Daryl Dixon
 * Schlafplatz 3: Michonne
 *
 * -------------------------------------------------------------
 * OPTION 2 - ÜBERLEBENDEN AUFNEHMEN
 * -------------------------------------------------------------
 *
 * Fragt nach folgenden Informationen:
 *
 * - Name
 * - Alter
 * - Ehemaliger Beruf
 * - Wurde die Person von einem Zombie gebissen?
 *
 * Ein Überlebender darf aufgenommen werden, wenn:
 *
 * - Der Name nicht leer ist.
 * - Das Alter größer als 0 ist.
 * - Die Person nicht gebissen wurde.
 * - Noch ein freier Schlafplatz vorhanden ist.
 *
 * Speichert den Namen im nächsten freien Array-Platz.
 *
 * Aktualisiert die Anzahl der registrierten Überlebenden.
 *
 * Gebt abhängig vom Beruf eine zusätzliche Meldung aus:
 *
 * Arzt:
 * "Medizinische Versorgung verbessert."
 *
 * Koch:
 * "Endlich jemand, der Ravioli richtig aufwärmen kann."
 *
 * Java Entwickler:
 * "SYSTEM ADMINISTRATOR DETECTED!"
 *
 * Manager:
 * "WARNUNG: Ein Daily Meeting wurde geplant."
 *
 * Alle anderen:
 * "Willkommen im Bunker."
 *
 * Alter, Beruf und Infektionsstatus müssen für diese
 * Übung nicht dauerhaft gespeichert werden.
 *
 * -------------------------------------------------------------
 * OPTION 3 - ÜBERLEBENDEN UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt alle Überlebenden mit ihrer Schlafplatznummer an.
 *
 * Fragt nach der Schlafplatznummer und dem neuen Namen.
 *
 * Überprüft, ob der ausgewählte Schlafplatz belegt ist
 * und der neue Name nicht leer ist.
 *
 * Überschreibt anschließend den bisherigen Namen.
 *
 * Beispiel:
 *
 * Daryl Dixon
 *
 * wird zu:
 *
 * Lord Daryl von NullPointer
 *
 * -------------------------------------------------------------
 * OPTION 4 - ÜBERLEBENDEN SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach dem Namen eines Überlebenden.
 *
 * Durchsucht das Array mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Gebt aus, ob und auf welchen Schlafplätzen
 * die gesuchte Person gefunden wurde.
 *
 * Wenn niemand gefunden wurde:
 *
 * "ERROR 404: Survivor not found."
 *
 * -------------------------------------------------------------
 * OPTION 5 - RESSOURCEN SUCHEN
 * -------------------------------------------------------------
 *
 * In der Umgebung befinden sich fünf verlassene Orte.
 *
 * Erstellt ein String-Array mit folgenden Orten:
 *
 * Supermarkt
 * Krankenhaus
 * Tankstelle
 * Restaurant
 * Informatikabteilung
 *
 * Erstellt zusätzlich ein int-Array mit folgenden
 * Ressourcenpunkten:
 *
 * 50, 30, 40, 20, 5
 *
 * Erstellt außerdem ein int-Array mit den dort
 * vorhandenen Konservendosen:
 *
 * 20, 5, 10, 15, 2
 *
 * Alle drei Arrays gehören zusammen.
 *
 * Zeigt sämtliche Orte mit ihren Nummern an.
 *
 * Fragt den Benutzer, welcher Ort durchsucht werden soll.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Ressourcenpunkte zum Bunkerbestand addieren
 * - Konservendosen zum Bunkerbestand addieren
 * - Beide Werte des durchsuchten Ortes auf 0 setzen
 *
 * Dadurch können die Ressourcen eines Ortes
 * nicht mehrfach eingesammelt werden.
 *
 * Die Arrays müssen außerhalb der Menüschleife
 * erstellt werden, damit ihre Werte erhalten bleiben.
 *
 * Wenn beide Werte bereits 0 sind:
 *
 * "ERROR: LootNotFoundException"
 * "Ein anderer Spieler war offenbar schneller."
 *
 * Beispiel:
 *
 * Ausgewählter Ort: Supermarkt
 *
 * Gefundene Ressourcenpunkte: 50
 * Gefundene Konserven: 20
 *
 * Neuer Ressourcenbestand: 250
 * Neuer Konservenbestand: 50
 *
 * -------------------------------------------------------------
 * OPTION 6 - KONSERVEN KAUFEN
 * -------------------------------------------------------------
 *
 * Ein wandernder Händler bietet Konserven an.
 *
 * Eine Konservendose kostet fünf Ressourcenpunkte.
 *
 * Fragt nach der gewünschten Anzahl.
 *
 * Ein Kauf ist nur erfolgreich, wenn:
 *
 * - Die Anzahl größer als 0 ist.
 * - Genügend Ressourcenpunkte vorhanden sind.
 *
 * Bei erfolgreichem Kauf:
 *
 * - Ressourcenpunkte reduzieren
 * - Konservenbestand erhöhen
 *
 * Andernfalls bleiben beide Werte unverändert.
 *
 * "Der Händler akzeptiert keine Kryptowährungen mehr."
 *
 * -------------------------------------------------------------
 * OPTION 7 - ALLE ÜBERLEBENDEN VERSORGEN
 * -------------------------------------------------------------
 *
 * Jeder Überlebende benötigt in unserem Spiel
 * zwei Konservendosen pro Versorgung.
 *
 * Berechnet zunächst den gesamten Bedarf.
 *
 * Wenn genügend Konserven vorhanden sind:
 *
 * Gebt mithilfe einer Schleife für jeden
 * Überlebenden eine Nachricht aus.
 *
 * Beispiel:
 *
 * Rick Grimes erhält 2 Konservendosen.
 * Daryl Dixon erhält 2 Konservendosen.
 * Michonne erhält 2 Konservendosen.
 *
 * Verbrauchte Konserven: 6
 * Verbleibende Konserven: 24
 *
 * Reduziert den Konservenbestand entsprechend.
 *
 * Wenn nicht genügend Konserven vorhanden sind:
 *
 * "CRITICAL ERROR: InsufficientRavioliException"
 *
 * In diesem Fall findet keine Versorgung statt.
 *
 * -------------------------------------------------------------
 * OPTION 8 - BUNKER ERWEITERN
 * -------------------------------------------------------------
 *
 * Ein zusätzlicher Schlafplatz kostet
 * 20 Ressourcenpunkte.
 *
 * Fragt den Benutzer, wie viele zusätzliche
 * Schlafplätze gebaut werden sollen.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Gesamtkosten.
 *
 * Wenn genügend Ressourcen vorhanden sind:
 *
 * - Erstellt ein entsprechend größeres Array.
 * - Kopiert alle bisherigen Überlebenden.
 * - Ersetzt das bisherige Array.
 * - Zieht die Kosten vom Ressourcenbestand ab.
 *
 * Die Anzahl der registrierten Überlebenden
 * verändert sich dadurch nicht.
 *
 * [OK] Bunker successfully upgraded.
 * [ERROR] Baugenehmigung wurde von Zombies gefressen.
 *
 * -------------------------------------------------------------
 * OPTION 9 - NÄCHSTEN TAG STARTEN
 * -------------------------------------------------------------
 *
 * Jeder vergangene Tag kostet Ressourcen.
 *
 * Pro Tag werden benötigt:
 *
 * - Eine Konservendose pro Überlebendem
 * - Fünf Ressourcenpunkte für den Generator
 *
 * Überprüft zunächst, ob beide Bestände ausreichen.
 *
 * Wenn genügend Ressourcen vorhanden sind:
 *
 * - Konservenbestand reduzieren
 * - Ressourcenbestand reduzieren
 * - Anzahl der vergangenen Tage um eins erhöhen
 *
 * Gebt anschließend aus:
 *
 * DAY 1 SURVIVED!
 *
 * "Die Menschheit existiert weiterhin."
 * "Das Internet funktioniert weiterhin nicht."
 *
 * Wenn nicht genügend Ressourcen vorhanden sind,
 * kann der nächste Tag nicht gestartet werden.
 *
 * In diesem Fall bleiben sämtliche Werte unverändert.
 *
 * Bei jedem fünften erfolgreich überstandenen Tag:
 *
 * "ACHIEVEMENT: STILL NOT A ZOMBIE!"
 *
 * Verwendet hierfür den Modulo-Operator.
 *
 * Die Versorgung aus Option 7 ist eine zusätzliche,
 * freiwillige Versorgung und unabhängig vom Tagesverbrauch.
 *
 * -------------------------------------------------------------
 * OPTION 10 - BUNKERSTATUS ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt sämtliche aktuellen Informationen aus.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *              BUNKER REPORT
 * ========================================
 *
 * Überstandene Tage: 0
 * Registrierte Überlebende: 3
 * Bunkerkapazität: 5
 * Freie Schlafplätze: 2
 * Konservenbestand: 30
 * Ressourcenpunkte: 200
 *
 * ========================================
 *
 * Berechnet zusätzlich, wie viele vollständige Tage
 * der Bunker mit den vorhandenen Ressourcen noch
 * überstehen könnte.
 *
 * Berücksichtigt dabei sowohl die Lebensmittel
 * als auch den täglichen Ressourcenverbrauch.
 *
 * Der kleinere der beiden Werte entscheidet.
 *
 * Wenn keine Überlebenden vorhanden sind,
 * darf nicht durch 0 dividiert werden.
 *
 * Bei weniger als zehn Konservendosen:
 *
 * "WARNUNG: Ravioli-Bestand kritisch."
 *
 * Bei weniger als fünf Ressourcenpunkten:
 *
 * "WARNUNG: Generator befindet sich im Sterbemodus."
 *
 * Wenn keine Schlafplätze mehr vorhanden sind:
 *
 * "ERROR: BunkerFullException"
 *
 * Wenn beide Bestände bei 0 liegen:
 *
 * "Günthers Finanzmanagement wurde erkannt."
 *
 * -------------------------------------------------------------
 * OPTION 0 - PROGRAMM BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet die Menüschleife.
 *
 * SHUTTING DOWN APOCALYPSE OS...
 * SAVING SURVIVOR DATABASE...
 * BACKUP SUCCESSFUL...
 *
 * ERROR: Ein Zombie hat das Netzwerkkabel gefressen.
 *
 * =============================================================
 * BONUS 1 - DIE GESUNDHEITSDATENBANK
 * =============================================================
 *
 * Erstellt zusätzlich ein int-Array für die
 * Lebenspunkte aller Überlebenden.
 *
 * Das Array besitzt genauso viele Plätze wie
 * das Array mit den Namen.
 *
 * Jeder registrierte Überlebende beginnt
 * mit 100 Lebenspunkten.
 *
 * Ergänzt einen Menüpunkt, über den die Lebenspunkte
 * eines Überlebenden aktualisiert werden können.
 *
 * Gültige Werte liegen zwischen 0 und 100.
 *
 * Gebt für jeden Überlebenden einen Gesundheitsstatus aus:
 *
 * 100:
 * "Vollständig gesund."
 *
 * 70 - 99:
 * "Bereit für weitere Abenteuer."
 *
 * 30 - 69:
 * "Medikit empfohlen."
 *
 * 1 - 29:
 * "CRITICAL HEALTH WARNING!"
 *
 * 0:
 * "Survivor.exe funktioniert nicht mehr."
 *
 * Ermittelt zusätzlich den Überlebenden mit
 * den niedrigsten Lebenspunkten.
 *
 * Bei einem Gleichstand genügt die erste Person.
 *
 * Achtet darauf, dass bei einer Bunkererweiterung
 * auch das Lebenspunkte-Array vergrößert werden muss.
 *
 * =============================================================
 * BONUS 2 - DER INFEKTIONSSCANNER
 * =============================================================
 *
 * Erstellt zusätzlich ein boolean-Array.
 *
 * Darin soll gespeichert werden, ob ein Überlebender
 * infiziert ist.
 *
 * true  = infiziert
 * false = nicht infiziert
 *
 * Ergänzt einen Menüpunkt zur Aktualisierung
 * des Infektionsstatus.
 *
 * Gebt anschließend aus:
 *
 * - Anzahl gesunder Überlebender
 * - Anzahl infizierter Überlebender
 * - Namen aller infizierten Überlebenden
 *
 * Wenn mindestens eine Person infiziert ist:
 *
 * "WARNUNG: ZombieUpdate.exe wurde erkannt."
 *
 * Bei einer Bunkererweiterung muss auch dieses
 * Array entsprechend vergrößert werden.
 *
 * =============================================================
 * BONUS 3 - QUARANTÄNE
 * =============================================================
 *
 * Voraussetzung: BONUS 2 wurde umgesetzt.
 *
 * Ergänzt einen Menüpunkt, über den infizierte
 * Überlebende aus der aktiven Bunkerliste entfernt
 * und virtuell in Quarantäne versetzt werden können.
 *
 * Fragt nach der Schlafplatznummer.
 *
 * Die Person darf nur verschoben werden,
 * wenn sie tatsächlich infiziert ist.
 *
 * Entfernt die Person aus der aktiven Liste,
 * indem ihr alle nachfolgenden Array-Elemente
 * um einen Platz nach links verschiebt.
 *
 * Setzt den letzten zuvor belegten Platz zurück.
 *
 * String-Array: null
 * boolean-Array: false
 * Lebenspunkte-Array, falls vorhanden: 0
 *
 * Reduziert die Anzahl der aktiven Überlebenden.
 *
 * Achtet darauf, dass sämtliche verwendeten
 * parallelen Arrays gemeinsam verschoben werden.
 *
 * =============================================================
 * BONUS 4 - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt beim Anzeigen des Bunkerstatus folgende Erfolge:
 *
 * Mindestens fünf überstandene Tage:
 *
 * "ACHIEVEMENT: Beginner Survivor"
 *
 * Mindestens 30 überstandene Tage:
 *
 * "ACHIEVEMENT: Apocalypse Veteran"
 *
 * Mindestens zehn registrierte Überlebende:
 *
 * "ACHIEVEMENT: Humanity Restoration Project"
 *
 * Mindestens 100 Konservendosen:
 *
 * "ACHIEVEMENT: Ravioli Overlord"
 *
 * Mindestens 500 Ressourcenpunkte:
 *
 * "ACHIEVEMENT: Capitalism Survived"
 *
 * Keine Konserven und keine Ressourcen:
 *
 * "ACHIEVEMENT: Professional Project Manager"
 *
 * =============================================================
 * BONUS 5 - DER RAVIOLI-KÖNIG
 * =============================================================
 *
 * Ergänzt einen Menüpunkt für einen virtuellen
 * Konservenhandel.
 *
 * Eine Konservendose kann für drei Ressourcenpunkte
 * verkauft werden.
 *
 * Der Benutzer darf entscheiden, wie viele
 * Konservendosen verkauft werden sollen.
 *
 * Überprüft, ob die Anzahl gültig ist und
 * genügend Konserven vorhanden sind.
 *
 * Aktualisiert anschließend beide Bestände.
 *
 * =============================================================
 * BONUS 6 - DIE RÜCKKEHR DER ZIVILISATION
 * =============================================================
 *
 * Ergänzt einen neuen Menüpunkt, über den
 * Ressourcenlieferungen angenommen werden können.
 *
 * Fragt nach:
 *
 * - Name der verbündeten Überlebendengruppe
 * - Gelieferte Ressourcenpunkte
 * - Gelieferte Konservendosen
 *
 * Der Name darf nicht leer sein.
 * Beide Mengen dürfen nicht negativ sein.
 * Mindestens eine der Mengen muss größer als 0 sein.
 *
 * Bei einer gültigen Lieferung werden die
 * entsprechenden Bestände erhöht.
 *
 * "TRADE ALLIANCE ESTABLISHED!"
 *
 * Dadurch können auch nach dem Durchsuchen aller
 * fünf Orte weitere Ressourcen gesammelt werden.
 *
 * =============================================================
 * BONUS 7 - SECRET ENDING
 * =============================================================
 *
 * Voraussetzung: BONUS 6 wurde umgesetzt.
 *
 * Wenn folgende Bedingungen gleichzeitig erfüllt sind:
 *
 * - Mindestens 30 überstandene Tage
 * - Mindestens zehn registrierte Überlebende
 * - Mindestens 200 Konservendosen
 * - Mindestens 1000 Ressourcenpunkte
 *
 * Erscheint folgende Meldung:
 *
 * ========================================
 *           SECRET ENDING UNLOCKED
 * ========================================
 *
 * Die Menschheit wurde gerettet.
 *
 * Die Zivilisation wurde wieder aufgebaut.
 *
 * Stack Overflow ist wieder erreichbar.
 *
 * Java-Entwickler haben wieder Arbeit.
 *
 * Windows installiert gerade Update 1 von 847.
 *
 * Die Menschheit bereut ihre Entscheidung.
 *
 * ========================================
 *
 * =============================================================
 * ALLGEMEINE REGELN
 * =============================================================
 *
 * Verwendet ausschließlich bisher behandelte Themen:
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Logische Operatoren
 * - Scanner
 * - Arrays
 * - While-Schleifen
 * - Do-While-Schleifen
 * - For-Schleifen
 *
 * Optional:
 *
 * - Thread.sleep()
 * - Try-Catch
 *
 * Ihr benötigt keine:
 *
 * - ArrayList
 * - Eigenen Methoden
 * - Zusätzlichen Klassen
 * - Objektorientierte Programmierung
 * - Datenbanken
 * - Game Engine
 * - Echten Zombie
 * - 47.000 Dosen Ravioli
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * die erwarteten Datentypen eingibt.
 *
 * Achtet auf die nextLine()-Falle nach Zahleneingaben
 * und boolean-Eingaben.
 *
 * Schließt euren Scanner am Ende des Programms.
 *
 * Sämtliche Verbrauchswerte, Gesundheitswerte und
 * Spielregeln sind für diese Programmierübung erfunden.
 *
 * =============================================================
 * WICHTIG - WIE FANGE ICH BEIM FINAL BOSS AN?
 * =============================================================
 *
 * Versucht nicht, das gesamte Programm gleichzeitig
 * zu entwickeln.
 *
 * 1. Erstellt eure Startvariablen.
 *
 * 2. Erstellt das Array mit den Überlebenden.
 *
 * 3. Erstellt das Menü.
 *
 * 4. Überprüft, ob das Menü wiederholt angezeigt wird.
 *
 * 5. Überprüft, ob das Menü beendet werden kann.
 *
 * 6. Implementiert den ersten Menüpunkt.
 *
 * 7. Testet den ersten Menüpunkt.
 *
 * 8. Ergänzt den nächsten Menüpunkt.
 *
 * 9. Wiederholt diesen Vorgang.
 *
 * Ein großes Programm besteht aus vielen kleinen
 * Problemen, die ihr einzeln lösen könnt.
 *
 * =============================================================
 *
 * Zombie:
 *
 * "BRAAAAAAINS!"
 *
 * Java-Entwickler:
 *
 * "BRAAAAAAAKEPOINTS!"
 *
 * =============================================================
 *
 * Die eigentliche Zombie-Apokalypse beginnt,
 * wenn jemand vergisst, seinen Schleifenzähler
 * zu aktualisieren.
 *
 * =============================================================
 */
}
