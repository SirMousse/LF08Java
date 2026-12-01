package tag02.uebungen.operatoren;

public class Hacker {
    /*
 * ============================================================
 *                  O P E R A T I O N
 *                    B L A C K O U T
 * ============================================================
 *
 * > INITIALIZING SYSTEM...
 * > ESTABLISHING CONNECTION...
 * > ACCESS GRANTED.
 *
 * Willkommen, Agent Root.
 *
 * Wir schreiben das Jahr 2077.
 * Die Hackergruppe NullSector hat die Kontrolle über
 * zahlreiche Computersysteme der Stadt NeoBerlin übernommen.
 *
 * Du wurdest von der geheimen Organisation ZERO-DAY
 * rekrutiert, um die digitale Infrastruktur zu retten.
 *
 * Deine einzige Waffe: JAVA.
 *
 * Absolviere alle Missionen, verbessere deine Fähigkeiten
 * und werde zum legendären Hacker.
 *
 * SPIELREGELN:
 *
 * - Erstelle für jede Mission eine eigene Java-Klasse.
 * - Verwende das Package tag02.
 * - Arbeite nach dem EVA-Prinzip.
 * - Verwende sinnvolle Variablennamen.
 * - Verwende passende Datentypen.
 * - Verwende final für Konstanten.
 * - Nutze System.out.println() für deine Ausgaben.
 * - Keine Schleifen, Arrays, Scanner oder If-Abfragen.
 * - Alle Systeme und Hackeraktionen sind simuliert.
 *
 * ============================================================
 * LEVEL 1 - SCRIPT KIDDIE
 * ============================================================
 *
 * MISSION 01 - Create your Identity
 *
 * Schwierigkeit: 1/5
 * Belohnung: 100 XP
 * Klassenname: HackerProfil
 *
 * Bevor du Zugang zum geheimen Netzwerk erhältst,
 * musst du deine digitale Identität erstellen.
 *
 * Speichere folgende Eigenschaften:
 *
 * - Codename: Root
 * - Organisation: ZERO-DAY
 * - Alter: 24
 * - Hacker-Level: 1
 * - Sicherheitsrang: C
 * - Kontostand: 500 Credits
 * - CPU-Temperatur: 42.5 Grad
 * - Online: true
 * - Administrator: false
 *
 * Entscheide selbst, welche Datentypen geeignet sind.
 *
 * Gib alle Eigenschaften als Hackerprofil aus.
 *
 * Beispiel:
 *
 * > LOADING AGENT PROFILE...
 * > Codename: Root
 * > Organisation: ZERO-DAY
 * > Sicherheitsrang: C
 * > Online: true
 *
 * BONUS:
 *
 * Speichere zusätzlich folgende Eigenschaften:
 *
 * - Anzahl CPU-Kerne: 16 (byte)
 * - Anzahl Dateien: 25000 (short)
 * - System-ID: 9876543210123 (long)
 * - CPU-Taktfrequenz: 4.2 GHz (float)
 *
 * Lernziel:
 * String, int, double, char, boolean, byte, short, long, float
 *
 * ------------------------------------------------------------
 *
 * MISSION 02 - Data Transfer
 *
 * Schwierigkeit: 1/5
 * Belohnung: 150 XP
 * Klassenname: DatenTransfer
 *
 * Dein Auftraggeber stellt dir wichtige Forschungsdaten
 * auf einem autorisierten Testserver zur Verfügung.
 *
 * Berechne die Größe der zu übertragenden Daten.
 *
 * Gegeben:
 *
 * - Anzahl Dateien: 24
 * - Dateigröße pro Datei: 250 MB
 * - Downloadgeschwindigkeit: 100 MB pro Sekunde
 * - 1000 MB entsprechen 1 GB.
 * - 60 Sekunden entsprechen einer Minute.
 *
 * Aufgaben:
 *
 * 1. Berechne die gesamte Datenmenge in MB.
 * 2. Rechne die Datenmenge in GB um.
 * 3. Berechne die Downloadzeit in Sekunden.
 * 4. Rechne die Downloadzeit in Minuten um.
 * 5. Verwende Konstanten für die Umrechnungen.
 * 6. Gib sämtliche Ergebnisse aus.
 *
 * Kontrollwerte:
 *
 * Datenmenge: 6000 MB
 * Datenmenge: 6.0 GB
 * Downloadzeit: 60 Sekunden
 * Downloadzeit: 1.0 Minuten
 *
 * Lernziel:
 * EVA-Prinzip, final, Multiplikation, Division
 *
 * ============================================================
 * LEVEL 2 - TERMINAL EXPLORER
 * ============================================================
 *
 * MISSION 03 - Fragmented Files
 *
 * Schwierigkeit: 2/5
 * Belohnung: 200 XP
 * Klassenname: DatenFragmente
 *
 * NullSector hat das digitale Stadtarchiv beschädigt.
 * Du sollst gerettete Datenfragmente auf Datenträger
 * verteilen.
 *
 * Gegeben:
 *
 * - Ursprüngliche Datenfragmente: 2000
 * - Beschädigte Fragmente: 463
 * - Anzahl Datenträger: 8
 *
 * Aufgaben:
 *
 * 1. Berechne die Anzahl unbeschädigter Fragmente.
 * 2. Berechne, wie viele ganze Fragmente auf jeden
 *    Datenträger verteilt werden können.
 * 3. Berechne die übrig gebliebenen Fragmente.
 * 4. Berechne die theoretische Verteilung mit double.
 * 5. Dividiere zwei int-Werte und speichere das Ergebnis
 *    in einer double-Variable.
 * 6. Erkläre den Unterschied zwischen Aufgabe 4 und 5.
 *
 * Kontrollwerte:
 *
 * Unbeschädigte Fragmente: 1537
 * Fragmente pro Datenträger: 192
 * Übrige Fragmente: 1
 * Gleitkommadivision: 192.125
 * Ganzzahlig berechneter double: 192.0
 *
 * Lernziel:
 * Subtraktion, Ganzzahlendivision, Gleitkommadivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 04 - The Corrupted Algorithm
 *
 * Schwierigkeit: 2/5
 * Belohnung: 250 XP
 * Klassenname: SystemAlgorithmus
 *
 * Ein fehlerhafter Algorithmus berechnet die Leistung
 * deiner Computer falsch.
 *
 * Untersuche den Fehler und stelle die korrekte
 * Operatorenreihenfolge wieder her.
 *
 * Gegeben:
 *
 * - Grundleistung: 20
 * - Zusatzleistung: 15
 * - Leistungsfaktor: 4
 * - Leistungsverlust: 10
 *
 * Aufgaben:
 *
 * 1. Berechne den fehlerhaften Algorithmus:
 *
 *    Grundleistung + Zusatzleistung * Leistungsfaktor
 *
 * 2. Berechne den korrigierten Algorithmus:
 *
 *    (Grundleistung + Zusatzleistung) * Leistungsfaktor
 *
 * 3. Ziehe vom korrigierten Ergebnis den
 *    Leistungsverlust ab.
 *
 * 4. Berechne folgenden zusätzlichen Algorithmus:
 *
 *    240 / 6 * 2 + 15 - 5
 *
 * 5. Erkläre in einem Kommentar, warum die Ergebnisse
 *    der ersten beiden Berechnungen unterschiedlich sind.
 *
 * Kontrollwerte:
 *
 * Fehlerhafter Algorithmus: 80
 * Korrigierter Algorithmus: 140
 * Effektive Leistung: 130
 * Zusatzalgorithmus: 90
 *
 * Lernziel:
 * Operatorenreihenfolge, Klammern, Punkt vor Strich
 *
 * ============================================================
 * LEVEL 3 - CODE RUNNER
 * ============================================================
 *
 * MISSION 05 - Resource Management
 *
 * Schwierigkeit: 3/5
 * Belohnung: 300 XP
 * Klassenname: ServerRessourcen
 *
 * Dein geheimer Stützpunkt benötigt Rechenleistung.
 * Während einer Nacht verändern sich deine Ressourcen.
 *
 * Startleistung: 1000 Recheneinheiten
 *
 * Ereignisse:
 *
 * 1. Ein neuer Server liefert 500 Recheneinheiten.
 * 2. Eine Datenanalyse verbraucht 300 Recheneinheiten.
 * 3. Ein Upgrade verdoppelt deine verfügbare Leistung.
 * 4. Ein Stromausfall halbiert deine Leistung.
 * 5. Ein Ersatzserver liefert 750 Recheneinheiten.
 * 6. Eine Simulation verbraucht 200 Recheneinheiten.
 *
 * Verwende möglichst kurze Zuweisungsoperatoren:
 *
 * +=, -=, *=, /=
 *
 * Gib nach jedem Ereignis die aktuelle Leistung aus.
 *
 * Kontrollwerte:
 *
 * Startleistung: 1000
 * Nach Serverinstallation: 1500
 * Nach Datenanalyse: 1200
 * Nach Upgrade: 2400
 * Nach Stromausfall: 1200
 * Nach Ersatzserver: 1950
 * Nach Simulation: 1750
 *
 * BONUS:
 *
 * Ein Analyseauftrag benötigt 128 Recheneinheiten.
 *
 * Berechne, wie viele vollständige Aufträge du mit
 * deiner verbleibenden Leistung bearbeiten kannst.
 *
 * Ermittle mit %= die übrigen Recheneinheiten.
 *
 * Kontrollwerte:
 *
 * Vollständige Aufträge: 13
 * Übrige Recheneinheiten: 86
 *
 * Lernziel:
 * Zuweisungsoperatoren, Division, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 06 - Network Recovery
 *
 * Schwierigkeit: 3/5
 * Belohnung: 350 XP
 * Klassenname: NetzwerkVerwaltung
 *
 * Mehrere Server der Stadt sind ausgefallen.
 * Du musst das Netzwerk wiederherstellen.
 *
 * Startwerte:
 *
 * - Aktive Server: 12
 * - Defekte Server: 8
 * - Reparierte Server: 0
 * - Hacker-Level: 3
 * - Erfahrungspunkte: 100
 *
 * Ereignisse:
 *
 * 1. Ein defekter Server wird repariert.
 * 2. Drei weitere defekte Server werden repariert.
 * 3. Zwei aktive Server fallen aus.
 * 4. Ein neuer Server wird installiert.
 * 5. Zwei weitere defekte Server werden repariert.
 * 6. Du erhältst 500 Erfahrungspunkte.
 * 7. Ein Bonus verdoppelt deine gesamten XP.
 * 8. Dein Hacker-Level steigt um 1.
 *
 * Aktualisiere bei jeder Reparatur sowohl die aktiven
 * als auch die defekten Server und den Reparaturzähler.
 *
 * Verwende:
 *
 * ++, --, +=, -=, *=
 *
 * Kontrollwerte:
 *
 * Aktive Server: 17
 * Defekte Server: 4
 * Reparierte Server: 6
 * Hacker-Level: 4
 * Erfahrungspunkte: 1200
 *
 * GEHEIME ZUSATZAUFGABE:
 *
 * Untersuche den Unterschied zwischen:
 *
 * System.out.println(hackerLevel++);
 * System.out.println(++hackerLevel);
 *
 * Setze das Hacker-Level vor jedem Versuch auf 4.
 * Gib anschließend den aktuellen Wert erneut aus.
 * Erkläre den Unterschied in einem Kommentar.
 *
 * Lernziel:
 * Inkrement, Dekrement, Präfix, Postfix, Zuweisungsoperatoren
 *
 * ============================================================
 * LEVEL 4 - CYBER SPECIALIST
 * ============================================================
 *
 * MISSION 07 - The Darknet Merchant
 *
 * Schwierigkeit: 4/5
 * Belohnung: 500 XP
 * Klassenname: CyberShop
 *
 * Ein Händler im geheimen Netzwerk deiner Organisation
 * verkauft Hardware und Sicherheitssoftware.
 *
 * Das digitale Zahlungssystem akzeptiert keine
 * Rundungsfehler.
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 * Importiere java.math.BigDecimal.
 *
 * Startguthaben: 1000.00 Credits
 *
 * Einkaufsliste:
 *
 * - 3 Prozessoren zu jeweils 129.99 Credits
 * - 4 RAM-Module zu jeweils 49.95 Credits
 * - 2 SSDs zu jeweils 89.50 Credits
 * - 5 Softwarelizenzen zu jeweils 9.99 Credits
 *
 * Aufgaben:
 *
 * 1. Berechne den Gesamtpreis jeder Produktart.
 * 2. Berechne die Kosten des gesamten Einkaufs.
 * 3. Ziehe die Gesamtkosten vom Startguthaben ab.
 * 4. Dein Auftraggeber überweist 250.00 Credits.
 * 5. Addiere die Belohnung zu deinem Guthaben.
 * 6. Teile dein Guthaben auf zwei digitale Konten auf.
 *
 * Verwende alle vier BigDecimal-Methoden:
 *
 * add()
 * subtract()
 * multiply()
 * divide()
 *
 * Kontrollwerte:
 *
 * Prozessoren: 389.97 Credits
 * RAM-Module: 199.80 Credits
 * SSDs: 179.00 Credits
 * Softwarelizenzen: 49.95 Credits
 *
 * Gesamtkosten: 818.72 Credits
 * Restguthaben: 181.28 Credits
 * Guthaben nach Belohnung: 431.28 Credits
 * Guthaben pro Konto: 215.64 Credits
 *
 * BONUS:
 *
 * Berechne folgende Rechnungen einmal mit double
 * und einmal mit BigDecimal:
 *
 * 0.1 + 0.2
 * 0.3 - 0.1
 * 0.1 * 0.2
 *
 * Vergleiche die Ergebnisse.
 * Erkläre, warum BigDecimal für Geldbeträge sinnvoll ist.
 *
 * Lernziel:
 * BigDecimal, exakte Dezimalberechnungen, Methoden
 *
 * ============================================================
 * LEVEL 5 - SYSTEM ARCHITECT
 * ============================================================
 *
 * MISSION 08 - Operation Server Farm
 *
 * Schwierigkeit: 4/5
 * Belohnung: 600 XP
 * Klassenname: Rechenzentrum
 *
 * Deine Organisation betreibt ein geheimes Rechenzentrum.
 * Du bist für dessen Energieversorgung verantwortlich.
 *
 * Serverbestand:
 *
 * - Analyse-Server: 8
 * - Datenbank-Server: 6
 * - Backup-Server: 4
 *
 * Durchschnittlicher Stromverbrauch pro Server:
 *
 * - Analyse-Server: 500 Watt
 * - Datenbank-Server: 350 Watt
 * - Backup-Server: 200 Watt
 *
 * Weitere Informationen:
 *
 * - Ein Tag hat 24 Stunden.
 * - Eine Woche hat 7 Tage.
 * - 1000 Watt entsprechen einem Kilowatt.
 * - Strompreis: 0.35 Euro pro kWh
 * - Verfügbare Energiereserve: 2000 kWh
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl aller Server.
 * 2. Berechne die Leistung jeder Servergruppe in Watt.
 * 3. Berechne die gesamte Leistung in Watt.
 * 4. Rechne die Gesamtleistung in Kilowatt um.
 * 5. Berechne den Energieverbrauch pro Tag in kWh.
 * 6. Berechne den Energieverbrauch pro Woche in kWh.
 * 7. Berechne die wöchentlichen Stromkosten.
 *    Verwende hierfür BigDecimal.
 * 8. Berechne die verbleibende Energiereserve
 *    nach einer Woche.
 * 9. Installiere zwei zusätzliche Analyse-Server.
 * 10. Berechne die neue Gesamtleistung.
 * 11. Berechne den neuen täglichen Energieverbrauch.
 *
 * Verwende Konstanten für unveränderliche Werte.
 * Beachte das EVA-Prinzip.
 *
 * Kontrollwerte:
 *
 * Anzahl Server: 18
 * Analyse-Server: 4000 Watt
 * Datenbank-Server: 2100 Watt
 * Backup-Server: 800 Watt
 *
 * Gesamtleistung: 6900 Watt
 * Gesamtleistung: 6.9 kW
 * Tagesverbrauch: 165.6 kWh
 * Wochenverbrauch: 1159.2 kWh
 * Wöchentliche Stromkosten: 405.72 Euro
 * Verbleibende Energiereserve: 840.8 kWh
 *
 * Neue Gesamtleistung: 7900 Watt
 * Neuer Tagesverbrauch: 189.6 kWh
 *
 * BONUS:
 *
 * Berechne die Stromkosten für 30 Tage mit der
 * ursprünglichen Serveranzahl.
 *
 * Kontrollwert: 1738.80 Euro
 *
 * Lernziel:
 * EVA-Prinzip, Konstanten, Datentypen, Rechenoperatoren,
 * Zuweisungsoperatoren, BigDecimal
 *
 * ============================================================
 * LEVEL 6 - GHOST IN THE MACHINE
 * ============================================================
 *
 * MISSION 09 - OPERATION BLACKOUT
 *
 * Schwierigkeit: 5/5
 * Belohnung: 1000 XP
 * Klassenname: OperationBlackout
 *
 * > WARNING!
 * > CRITICAL SYSTEM FAILURE!
 * > CITY NETWORK OFFLINE!
 *
 * NullSector hat einen simulierten digitalen Angriff
 * auf die Infrastruktur von NeoBerlin gestartet.
 *
 * Krankenhäuser, Verkehrssysteme und Kommunikationsnetze
 * sind ausgefallen.
 *
 * Du bist die letzte Hoffnung der Stadt.
 *
 * Entwickle ein Programm, das den gesamten Ablauf
 * der Wiederherstellung simuliert.
 *
 * ------------------------------------------------------------
 * PHASE 1 - INITIALIZE SYSTEM
 * ------------------------------------------------------------
 *
 * Speichere folgende Stammdaten:
 *
 * - Codename: Root
 * - Organisation: ZERO-DAY
 * - Missionsname: Blackout
 * - Missions-ID: 2077000000123
 * - Sicherheitsrang: S
 * - Hacker-Level: 10
 * - Erfahrungspunkte: 2500
 * - CPU-Temperatur: 45.5 Grad
 * - Notfallmodus: true
 * - Mission abgeschlossen: false
 *
 * Ressourcen:
 *
 * - Aktive Server: 12
 * - Defekte Server: 18
 * - Maximale Serverkapazität: 40
 * - Rechenleistung: 1000 Einheiten
 * - Energiereserve: 500 Einheiten
 * - Gerettete Dateien: 0
 * - Budget: 2000.00 Credits
 *
 * Aufgaben:
 *
 * 1. Verwende passende Datentypen.
 * 2. Verwende final für unveränderliche Werte.
 * 3. Berechne die Gesamtanzahl aller Server.
 * 4. Berechne die freien Serverplätze.
 * 5. Gib den vollständigen Systemstatus aus.
 *
 * Kontrollwerte:
 *
 * Gesamtanzahl Server: 30
 * Freie Serverplätze: 10
 *
 * ------------------------------------------------------------
 * PHASE 2 - RESTORE THE NETWORK
 * ------------------------------------------------------------
 *
 * > RESTORING CRITICAL INFRASTRUCTURE...
 *
 * Ereignisse:
 *
 * 1. Du reparierst 8 defekte Server.
 * 2. Die Reparaturen verbrauchen jeweils
 *    25 Recheneinheiten und 10 Energieeinheiten.
 * 3. Du installierst 4 neue Server.
 * 4. Jeder neue Server liefert 100 Recheneinheiten.
 * 5. Ein weiterer defekter Server wird repariert.
 *    Dabei entstehen dieselben Reparaturkosten.
 *
 * Aktualisiere sämtliche Ressourcen und Serverbestände.
 *
 * Verwende möglichst kurze Zuweisungsoperatoren.
 *
 * Kontrollwerte:
 *
 * Aktive Server: 25
 * Defekte Server: 9
 * Gesamtanzahl Server: 34
 * Freie Serverplätze: 6
 * Rechenleistung: 1175
 * Energiereserve: 410
 *
 * ------------------------------------------------------------
 * PHASE 3 - RECOVER LOST DATA
 * ------------------------------------------------------------
 *
 * > SCANNING BACKUP STORAGE...
 * > DATA FRAGMENTS FOUND.
 *
 * Du findest drei beschädigte Datensicherungen.
 *
 * - Backup A: 1200 Dateien
 * - Backup B: 850 Dateien
 * - Backup C: 450 Dateien
 * - Nicht wiederherstellbare Dateien: 137
 * - Verfügbare Speichermedien: 8
 * - Dateigröße pro geretteter Datei: 4 MB
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl aller gefundenen Dateien.
 * 2. Ziehe die nicht wiederherstellbaren Dateien ab.
 * 3. Aktualisiere die Anzahl geretteter Dateien.
 * 4. Berechne die Anzahl ganzer Dateien pro Speichermedium.
 * 5. Berechne die verbleibenden Dateien mit Modulo.
 * 6. Berechne die gesamte gerettete Datenmenge in MB.
 * 7. Rechne die Datenmenge in GB um.
 *
 * Verwende 1000 MB pro GB.
 *
 * Kontrollwerte:
 *
 * Gefundene Dateien: 2500
 * Gerettete Dateien: 2363
 * Dateien pro Speichermedium: 295
 * Übrige Dateien: 3
 * Datenmenge: 9452 MB
 * Datenmenge: 9.452 GB
 *
 * ------------------------------------------------------------
 * PHASE 4 - UPGRADE YOUR HARDWARE
 * ------------------------------------------------------------
 *
 * > INSUFFICIENT SYSTEM RESOURCES.
 * > HARDWARE UPGRADE REQUIRED.
 *
 * Du musst zusätzliche Hardware kaufen.
 *
 * Einkaufsliste:
 *
 * - 4 Prozessoren zu jeweils 149.99 Credits
 * - 6 RAM-Module zu jeweils 39.95 Credits
 * - 2 SSDs zu jeweils 89.50 Credits
 *
 * Zusätzlich:
 *
 * - Reparaturkosten: 125.00 Credits
 * - Missionsvorschuss: 350.00 Credits
 *
 * Aufgaben:
 *
 * 1. Berechne die Kosten jeder Produktart.
 * 2. Berechne die gesamten Hardwarekosten.
 * 3. Addiere die Reparaturkosten.
 * 4. Ziehe sämtliche Ausgaben vom Budget ab.
 * 5. Addiere den Missionsvorschuss.
 * 6. Das Hardware-Upgrade verdoppelt deine
 *    aktuelle Rechenleistung.
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 *
 * Kontrollwerte:
 *
 * Prozessoren: 599.96 Credits
 * RAM-Module: 239.70 Credits
 * SSDs: 179.00 Credits
 * Hardwarekosten: 1018.66 Credits
 * Gesamtausgaben: 1143.66 Credits
 * Budget vor Vorschuss: 856.34 Credits
 * Budget nach Vorschuss: 1206.34 Credits
 * Rechenleistung: 2350
 *
 * ------------------------------------------------------------
 * PHASE 5 - FINAL SYSTEM RECOVERY
 * ------------------------------------------------------------
 *
 * > FINAL RECOVERY SEQUENCE INITIATED.
 *
 * Die letzte Phase der Wiederherstellung beginnt.
 *
 * Ereignisse:
 *
 * 1. Repariere alle 9 verbleibenden defekten Server.
 *    Jede Reparatur kostet 25 Recheneinheiten
 *    und 10 Energieeinheiten.
 *
 * 2. Die abschließende Systemanalyse verbraucht
 *    weitere 450 Recheneinheiten.
 *
 * 3. Die Notstromversorgung liefert zusätzlich
 *    150 Energieeinheiten.
 *
 * 4. Die Wiederherstellung des Stadtnetzwerks
 *    verbraucht 200 Energieeinheiten.
 *
 * 5. Du erhältst 1500 Erfahrungspunkte.
 *
 * 6. Ein Missionsbonus verdoppelt deine gesamten XP.
 *
 * 7. Dein Hacker-Level steigt um 1.
 *
 * 8. Du erhältst 750.50 Credits als Belohnung.
 *
 * 9. Setze den Notfallmodus auf false.
 *
 * 10. Setze Mission abgeschlossen auf true.
 *
 * Kontrollwerte:
 *
 * Aktive Server: 34
 * Defekte Server: 0
 * Rechenleistung: 1675
 * Energiereserve: 270
 * Erfahrungspunkte: 8000
 * Hacker-Level: 11
 * Budget: 1956.84 Credits
 *
 * ------------------------------------------------------------
 * PHASE 6 - MISSION REPORT
 * ------------------------------------------------------------
 *
 * Erstelle eine vollständige Konsolenausgabe.
 *
 * Erwartete Endausgabe:
 *
 * ========================================
 *          O P E R A T I O N
 *            B L A C K O U T
 * ========================================
 *
 * > ACCESS GRANTED
 *
 * Agent: Root
 * Organisation: ZERO-DAY
 * Sicherheitsrang: S
 * Hacker-Level: 11
 * Erfahrungspunkte: 8000
 *
 * === NETWORK STATUS ===
 *
 * Aktive Server: 34
 * Defekte Server: 0
 * Freie Serverplätze: 6
 *
 * === DATA RECOVERY ===
 *
 * Gerettete Dateien: 2363
 * Gerettete Daten: 9.452 GB
 *
 * === SYSTEM RESOURCES ===
 *
 * Rechenleistung: 1675
 * Energiereserve: 270
 *
 * === FINANCIAL STATUS ===
 *
 * Startbudget: 2000.00 Credits
 * Gesamtausgaben: 1143.66 Credits
 * Gesamte Einnahmen: 1100.50 Credits
 * Restbudget: 1956.84 Credits
 *
 * === MISSION STATUS ===
 *
 * Notfallmodus: false
 * Mission abgeschlossen: true
 *
 * > CITY NETWORK RESTORED.
 * > ALL SYSTEMS OPERATIONAL.
 * > NULLSECTOR DEFEATED.
 *
 * ========================================
 *            MISSION COMPLETE
 * ========================================
 *
 * ============================================================
 * NIGHTMARE MODE - THE ELITE HACKER
 * ============================================================
 *
 * Schwierigkeit: 5/5+
 * Belohnung: 500 zusätzliche XP
 *
 * Du hast die Stadt gerettet.
 * Doch ein Elite-Hacker beendet seine Arbeit niemals
 * ohne eine vollständige Systemanalyse.
 *
 * Ergänze deinen OperationBlackout-Code um folgende
 * Berechnungen:
 *
 * 1. Berechne die prozentuale Serverauslastung.
 *    Aktive Server im Verhältnis zur maximalen Kapazität.
 *
 * 2. Berechne den prozentualen Anteil der
 *    erfolgreich geretteten Dateien.
 *
 * 3. Berechne den prozentualen Anteil der
 *    nicht wiederherstellbaren Dateien.
 *
 * 4. Berechne, wie viel Prozent der ursprünglichen
 *    Energiereserve noch vorhanden sind.
 *
 * 5. Berechne, wie viele vollständige Analyseaufträge
 *    mit der verbleibenden Rechenleistung möglich sind.
 *
 *    Ein Analyseauftrag benötigt 128 Recheneinheiten.
 *
 * 6. Berechne die danach verbleibende Rechenleistung.
 *
 * 7. Berechne, wie viele vollständige Stunden die
 *    verbleibende Energiereserve ausreicht.
 *
 *    Verbrauch pro Stunde: 35 Energieeinheiten.
 *
 * 8. Berechne die danach verbleibende Energie.
 *
 * 9. Du möchtest weitere 6 Server installieren.
 *    Ein Server kostet 249.99 Credits.
 *    Berechne die Gesamtkosten mit BigDecimal.
 *
 * 10. Berechne dein verbleibendes Budget.
 *
 * 11. Aktualisiere die Anzahl der aktiven Server.
 *
 * 12. Berechne die neue prozentuale Serverauslastung.
 *
 * Kontrollwerte:
 *
 * Serverauslastung: 85.0 %
 * Gerettete Dateien: 94.52 %
 * Verlorene Dateien: 5.48 %
 * Verbleibende Energiereserve: 54.0 %
 *
 * Vollständige Analyseaufträge: 13
 * Übrige Rechenleistung: 11
 *
 * Vollständige Energiestunden: 7
 * Übrige Energie: 25
 *
 * Kosten neuer Server: 1499.94 Credits
 * Restbudget: 456.90 Credits
 * Aktive Server: 40
 * Neue Serverauslastung: 100.0 %
 *
 * ============================================================
 *                    SECRET MISSION
 * ============================================================
 *
 * MISSION X - BREAK THE CODE
 *
 * Schwierigkeit: 5/5+
 * Belohnung: 250 zusätzliche XP
 * Klassenname: GeheimCode
 *
 * Dein Auftraggeber hat dir einen geheimen vierstelligen
 * Zahlencode hinterlassen.
 *
 * Geheimcode: 7394
 *
 * Zerlege die Zahl ausschließlich mithilfe von
 * Ganzzahlendivision und Modulo in ihre einzelnen Ziffern.
 *
 * Aufgaben:
 *
 * 1. Ermittle die erste Ziffer.
 * 2. Ermittle die zweite Ziffer.
 * 3. Ermittle die dritte Ziffer.
 * 4. Ermittle die vierte Ziffer.
 * 5. Berechne die Summe aller Ziffern.
 * 6. Berechne das Produkt aller Ziffern.
 * 7. Setze die Ziffern in umgekehrter Reihenfolge
 *    wieder zu einer ganzen Zahl zusammen.
 *
 * Keine Strings zur Zerlegung verwenden.
 * Keine Arrays verwenden.
 * Keine Schleifen verwenden.
 *
 * Kontrollwerte:
 *
 * Erste Ziffer: 7
 * Zweite Ziffer: 3
 * Dritte Ziffer: 9
 * Vierte Ziffer: 4
 * Quersumme: 23
 * Produkt: 756
 * Umgekehrter Code: 4937
 *
 * Lernziel:
 * Ganzzahlendivision, Modulo, mathematisches Denken
 *
 * ============================================================
 *                  TERMINAL - MISSION LOG
 * ============================================================
 *
 * [ ] 01 - HackerProfil                 100 XP
 * [ ] 02 - DatenTransfer                150 XP
 * [ ] 03 - DatenFragmente                200 XP
 * [ ] 04 - SystemAlgorithmus            250 XP
 * [ ] 05 - ServerRessourcen             300 XP
 * [ ] 06 - NetzwerkVerwaltung           350 XP
 * [ ] 07 - CyberShop                    500 XP
 * [ ] 08 - Rechenzentrum                600 XP
 * [ ] 09 - OperationBlackout           1000 XP
 * [ ] Nightmare Mode                    500 XP
 * [ ] Secret Mission                    250 XP
 *
 * Abgeschlossene Missionen: 0 / 11
 * Gesammelte Erfahrungspunkte: 0 / 4200 XP
 *
 * ============================================================
 *                      HACKER RANKS
 * ============================================================
 *
 *    0 XP - Script Kiddie
 *  250 XP - Terminal Explorer
 *  700 XP - Code Runner
 * 1350 XP - Cyber Specialist
 * 1850 XP - Network Guardian
 * 2450 XP - System Architect
 * 3450 XP - Ghost in the Machine
 * 3950 XP - Elite Hacker
 * 4200 XP - ROOT ACCESS
 *
 * ============================================================
 *                     JAVA SKILL TREE
 * ============================================================
 *
 * [ ] EVA-Prinzip
 * [ ] String
 * [ ] byte
 * [ ] short
 * [ ] int
 * [ ] long
 * [ ] float
 * [ ] double
 * [ ] char
 * [ ] boolean
 * [ ] final
 * [ ] Addition
 * [ ] Subtraktion
 * [ ] Multiplikation
 * [ ] Ganzzahlendivision
 * [ ] Gleitkommadivision
 * [ ] Modulo
 * [ ] Operatorenreihenfolge
 * [ ] Zuweisungsoperatoren
 * [ ] Inkrement
 * [ ] Dekrement
 * [ ] Präfix und Postfix
 * [ ] BigDecimal
 * [ ] Konsolenausgabe
 *
 * ============================================================
 *
 *             01010010 01001111 01001111 01010100
 *
 *                    .---------------.
 *                    |  ROOT@SYSTEM  |
 *                    |               |
 *                    |  > ACCESS     |
 *                    |    GRANTED_   |
 *                    '---------------'
 *                       /_________\
 *
 *             KNOWLEDGE IS YOUR GREATEST WEAPON.
 *
 *                    HAPPY CODING, ROOT.
 *
 * ============================================================
 */
}
