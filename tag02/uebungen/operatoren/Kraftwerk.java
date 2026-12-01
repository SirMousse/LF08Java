package tag02.uebungen.operatoren;

public class Kraftwerk {
    /*
 * ============================================================
 *              原子力発電所 - OPERATION SAKURA
 * ============================================================
 *
 *                  JAPAN - 日本 (Nihon)
 *                       JAHR 2087
 *
 * > システム起動 - SYSTEM STARTING...
 * > 接続完了     - CONNECTION ESTABLISHED...
 * > ようこそ     - WILLKOMMEN, INGENIEUR!
 *
 * Zwischen den Bergen Japans und den Kirschblütenwäldern
 * befindet sich das futuristische Kernkraftwerk Sakura.
 *
 * Du wurdest von der japanischen Energieorganisation
 * Hikari Energy als neuer Softwareentwickler eingestellt.
 *
 * Deine Mission:
 *
 * Entwickle das digitale Verwaltungssystem des Kraftwerks.
 * Analysiere Daten, verwalte Ressourcen und sichere die
 * virtuelle Energieversorgung der Stadt Neo-Tokyo.
 *
 * Alle Berechnungen finden in einer fiktiven Simulation statt.
 *
 * SPIELREGELN:
 *
 * - Erstelle für jede Mission eine eigene Java-Klasse.
 * - Verwende das Package tag02.
 * - Arbeite nach dem EVA-Prinzip.
 * - Verwende sinnvolle Variablennamen.
 * - Verwende passende Datentypen.
 * - Verwende final für Konstanten.
 * - Verwende System.out.println() für deine Ausgaben.
 * - Keine Schleifen, Arrays, Scanner oder If-Abfragen.
 * - Verwende BigDecimal für Geldbeträge.
 *
 * ============================================================
 * LEVEL 1 - 初心者 (SHOSHINSHA) - ANFÄNGER
 * ============================================================
 *
 * MISSION 01 - 技術者 (GIJUTSUSHA)
 * Der neue Ingenieur
 *
 * Schwierigkeit: 1/5
 * Belohnung: 100 XP
 * Klassenname: IngenieurProfil
 *
 * Dein erster Arbeitstag im Kraftwerk beginnt.
 * Erstelle deinen digitalen Mitarbeiterausweis.
 *
 * Speichere folgende Eigenschaften:
 *
 * - Name: Akira
 * - Nachname: Tanaka
 * - Alter: 25
 * - Gewicht: 72.5 kg
 * - Abteilung: Softwareentwicklung
 * - Sicherheitsbereich: A
 * - Mitarbeiter-Level: 1
 * - Zugangsberechtigung: true
 * - Schicht abgeschlossen: false
 *
 * Entscheide selbst, welche Datentypen geeignet sind.
 *
 * Gib sämtliche Eigenschaften in der Konsole aus.
 *
 * BONUS:
 *
 * Speichere zusätzlich folgende Eigenschaften:
 *
 * - Anzahl Kollegen: 42 (byte)
 * - Anzahl archivierter Berichte: 25000 (short)
 * - Mitarbeiter-ID: 2087000123456 (long)
 * - Außentemperatur: 18.5 (float)
 *
 * Lernziel:
 * String, int, double, char, boolean, byte, short, long, float
 *
 * ------------------------------------------------------------
 *
 * MISSION 02 - 電力 (DENRYOKU)
 * Die Energieproduktion
 *
 * Schwierigkeit: 1/5
 * Belohnung: 150 XP
 * Klassenname: EnergieRechner
 *
 * Das virtuelle Kraftwerk besitzt drei simulierte
 * Energieeinheiten.
 *
 * Gegeben:
 *
 * - Anzahl Energieeinheiten: 3
 * - Energieproduktion pro Einheit und Stunde: 250 MWh
 * - Ein Tag hat 24 Stunden.
 * - Eine Woche hat 7 Tage.
 * - 1000 MWh entsprechen 1 GWh.
 *
 * Aufgaben:
 *
 * 1. Berechne die gesamte Energieproduktion pro Stunde.
 * 2. Berechne die Energieproduktion pro Tag.
 * 3. Berechne die Energieproduktion pro Woche.
 * 4. Rechne den Tageswert in GWh um.
 * 5. Rechne den Wochenwert in GWh um.
 * 6. Verwende Konstanten für unveränderliche Werte.
 * 7. Gib alle Ergebnisse aus.
 *
 * Kontrollwerte:
 *
 * Stundenproduktion: 750 MWh
 * Tagesproduktion: 18000 MWh
 * Wochenproduktion: 126000 MWh
 * Tagesproduktion: 18.0 GWh
 * Wochenproduktion: 126.0 GWh
 *
 * Lernziel:
 * EVA-Prinzip, final, Multiplikation, Division
 *
 * ============================================================
 * LEVEL 2 - 研究者 (KENKYUSHA) - FORSCHER
 * ============================================================
 *
 * MISSION 03 - データ解析 (DETA KAISEKI)
 * Das beschädigte Datenarchiv
 *
 * Schwierigkeit: 2/5
 * Belohnung: 200 XP
 * Klassenname: MessdatenArchiv
 *
 * Bei einer Systemmigration wurden einige historische
 * Messdatensätze beschädigt.
 *
 * Du sollst die verbliebenen Daten archivieren.
 *
 * Gegeben:
 *
 * - Ursprüngliche Datensätze: 10000
 * - Beschädigte Datensätze: 137
 * - Verfügbare Archivserver: 8
 *
 * Aufgaben:
 *
 * 1. Berechne die Anzahl unbeschädigter Datensätze.
 * 2. Berechne die Anzahl ganzer Datensätze pro Server.
 * 3. Berechne die übrig gebliebenen Datensätze.
 * 4. Berechne die theoretische Verteilung mit double.
 * 5. Dividiere zwei int-Werte und speichere das Ergebnis
 *    in einer double-Variable.
 * 6. Erkläre den Unterschied zwischen Aufgabe 4 und 5.
 *
 * Kontrollwerte:
 *
 * Unbeschädigte Datensätze: 9863
 * Datensätze pro Server: 1232
 * Übrige Datensätze: 7
 * Gleitkommadivision: 1232.875
 * Ganzzahlig berechneter double: 1232.0
 *
 * Lernziel:
 * Subtraktion, Ganzzahlendivision, Gleitkommadivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 04 - 計算エラー (KEISAN ERA)
 * Der mysteriöse Berechnungsfehler
 *
 * Schwierigkeit: 2/5
 * Belohnung: 250 XP
 * Klassenname: AnalyseAlgorithmus
 *
 * Die Verwaltungssoftware liefert falsche Ergebnisse
 * bei der Berechnung eines virtuellen Bewertungssystems.
 *
 * Dein Vorgesetzter Nakamura-Sensei vermutet einen
 * Fehler in der Operatorenreihenfolge.
 *
 * Gegeben:
 *
 * - Basispunkte: 120
 * - Zusatzpunkte: 80
 * - Bewertungsfaktor: 3
 * - Fehlerabzug: 50
 *
 * Aufgaben:
 *
 * 1. Berechne den fehlerhaften Algorithmus:
 *
 *    Basispunkte + Zusatzpunkte * Bewertungsfaktor
 *
 * 2. Berechne den korrigierten Algorithmus:
 *
 *    (Basispunkte + Zusatzpunkte) * Bewertungsfaktor
 *
 * 3. Ziehe den Fehlerabzug vom korrigierten Ergebnis ab.
 *
 * 4. Berechne folgenden zusätzlichen Ausdruck:
 *
 *    480 / 8 * 2 + 30 - 10
 *
 * 5. Erkläre die Operatorenreihenfolge in einem Kommentar.
 *
 * Kontrollwerte:
 *
 * Fehlerhafter Algorithmus: 360
 * Korrigierter Algorithmus: 600
 * Endbewertung: 550
 * Zusatzberechnung: 140
 *
 * Lernziel:
 * Operatorenreihenfolge, Klammern, Punkt vor Strich
 *
 * ============================================================
 * LEVEL 3 - 技術者 (GIJUTSUSHA) - INGENIEUR
 * ============================================================
 *
 * MISSION 05 - 資源管理 (SHIGEN KANRI)
 * Die Ressourcenverwaltung
 *
 * Schwierigkeit: 3/5
 * Belohnung: 300 XP
 * Klassenname: RessourcenVerwaltung
 *
 * Du verwaltest die Rechenkapazität des digitalen
 * Kraftwerksmodells.
 *
 * Startkapazität: 5000 Recheneinheiten
 *
 * Ereignisse:
 *
 * 1. Ein neuer Computer liefert 2500 Recheneinheiten.
 * 2. Eine Datenanalyse verbraucht 1800 Recheneinheiten.
 * 3. Ein Softwareupgrade verdoppelt die Kapazität.
 * 4. Die Hälfte der Kapazität wird einem Forschungsprojekt
 *    zugeteilt und steht dir nicht mehr zur Verfügung.
 * 5. Ein Forschungsserver liefert 1300 Recheneinheiten.
 * 6. Eine Simulation verbraucht 750 Recheneinheiten.
 *
 * Verwende folgende Zuweisungsoperatoren:
 *
 * +=, -=, *=, /=
 *
 * Gib nach jedem Ereignis die aktuelle Kapazität aus.
 *
 * Kontrollwerte:
 *
 * Startkapazität: 5000
 * Nach Installation: 7500
 * Nach Datenanalyse: 5700
 * Nach Softwareupgrade: 11400
 * Nach Zuteilung: 5700
 * Nach Forschungsserver: 7000
 * Nach Simulation: 6250
 *
 * BONUS:
 *
 * Eine Simulation benötigt 256 Recheneinheiten.
 *
 * Berechne die Anzahl vollständig möglicher Simulationen.
 * Ermittle mit %= die verbleibenden Recheneinheiten.
 *
 * Kontrollwerte:
 *
 * Vollständige Simulationen: 24
 * Verbleibende Recheneinheiten: 106
 *
 * Lernziel:
 * Zuweisungsoperatoren, Ganzzahlendivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 06 - 保守点検 (HOSHU TENKEN)
 * Die Wartung der Computersysteme
 *
 * Schwierigkeit: 3/5
 * Belohnung: 350 XP
 * Klassenname: ComputerWartung
 *
 * Einige Bürocomputer und Archivserver benötigen Wartung.
 * Du sollst ihren Bestand digital verwalten.
 *
 * Startwerte:
 *
 * - Funktionsfähige Computer: 20
 * - Defekte Computer: 10
 * - Reparierte Computer: 0
 * - Ingenieur-Level: 3
 * - Erfahrungspunkte: 200
 *
 * Ereignisse:
 *
 * 1. Ein defekter Computer wird repariert.
 * 2. Vier weitere defekte Computer werden repariert.
 * 3. Zwei funktionsfähige Computer fallen aus.
 * 4. Ein neuer Computer wird installiert.
 * 5. Drei weitere defekte Computer werden repariert.
 * 6. Du erhältst 600 Erfahrungspunkte.
 * 7. Ein Leistungsbonus verdoppelt deine gesamten XP.
 * 8. Dein Ingenieur-Level steigt um 1.
 *
 * Aktualisiere bei jeder Reparatur alle betroffenen Werte.
 *
 * Verwende:
 *
 * ++, --, +=, -=, *=
 *
 * Kontrollwerte:
 *
 * Funktionsfähige Computer: 27
 * Defekte Computer: 4
 * Reparierte Computer: 8
 * Ingenieur-Level: 4
 * Erfahrungspunkte: 1600
 *
 * GEHEIME ZUSATZAUFGABE:
 *
 * Teste den Unterschied zwischen:
 *
 * System.out.println(ingenieurLevel++);
 * System.out.println(++ingenieurLevel);
 *
 * Setze das Level vor jedem Versuch auf 4.
 * Gib anschließend den aktuellen Wert erneut aus.
 * Erkläre den Unterschied in einem Kommentar.
 *
 * Lernziel:
 * Inkrement, Dekrement, Präfix, Postfix, Zuweisungsoperatoren
 *
 * ============================================================
 * LEVEL 4 - 専門家 (SENMONKA) - SPEZIALIST
 * ============================================================
 *
 * MISSION 07 - 予算管理 (YOSAN KANRI)
 * Das Forschungsbudget
 *
 * Schwierigkeit: 4/5
 * Belohnung: 500 XP
 * Klassenname: ForschungsBudget
 *
 * Das Kraftwerk benötigt neue Computerhardware
 * für seine Forschungsabteilung.
 *
 * Die Buchhaltung akzeptiert keine Rundungsfehler.
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 * Importiere java.math.BigDecimal.
 *
 * Startbudget: 500000 Yen
 *
 * Einkaufsliste:
 *
 * - 4 Computer zu jeweils 45000 Yen
 * - 6 Monitore zu jeweils 18500 Yen
 * - 8 SSDs zu jeweils 7500 Yen
 * - 5 Tastaturen zu jeweils 3200 Yen
 *
 * Aufgaben:
 *
 * 1. Berechne den Gesamtpreis jeder Produktart.
 * 2. Berechne die gesamten Einkaufskosten.
 * 3. Ziehe die Kosten vom Startbudget ab.
 * 4. Die Forschungsabteilung erhält zusätzlich 80000 Yen.
 * 5. Addiere den Zuschuss zum verbleibenden Budget.
 * 6. Teile das neue Budget auf zwei Abteilungen auf.
 *
 * Verwende sämtliche BigDecimal-Methoden:
 *
 * add()
 * subtract()
 * multiply()
 * divide()
 *
 * Kontrollwerte:
 *
 * Computer: 180000 Yen
 * Monitore: 111000 Yen
 * SSDs: 60000 Yen
 * Tastaturen: 16000 Yen
 *
 * Gesamtkosten: 367000 Yen
 * Restbudget: 133000 Yen
 * Budget nach Zuschuss: 213000 Yen
 * Budget pro Abteilung: 106500 Yen
 *
 * BONUS:
 *
 * Für einen internationalen Forschungsauftrag werden
 * Rechnungen in Euro erstellt.
 *
 * Berechne folgende Ausdrücke einmal mit double
 * und einmal mit BigDecimal:
 *
 * 0.1 + 0.2
 * 0.3 - 0.1
 * 0.1 * 0.2
 *
 * Vergleiche die Ergebnisse.
 *
 * Lernziel:
 * BigDecimal, exakte Dezimalberechnungen, Methoden
 *
 * ============================================================
 * LEVEL 5 - 主任技術者 (SHUNIN GIJUTSUSHA)
 * LEITENDER INGENIEUR
 * ============================================================
 *
 * MISSION 08 - 光の街 (HIKARI NO MACHI)
 * Die Stadt des Lichts
 *
 * Schwierigkeit: 4/5
 * Belohnung: 600 XP
 * Klassenname: StadtEnergieBilanz
 *
 * Neo-Tokyo wächst immer weiter.
 * Du sollst den virtuellen Energiebedarf der Stadt
 * für einen Planungsbericht berechnen.
 *
 * Stadtbestand:
 *
 * - Wohnhäuser: 1200
 * - Bürogebäude: 80
 * - Einkaufszentren: 10
 * - Schulen: 15
 *
 * Fiktiver täglicher Energiebedarf pro Gebäude:
 *
 * - Wohnhaus: 15 kWh
 * - Bürogebäude: 250 kWh
 * - Einkaufszentrum: 1200 kWh
 * - Schule: 400 kWh
 *
 * Weitere Informationen:
 *
 * - Virtuelles Tagesenergiebudget: 80000 kWh
 * - Strompreis: 0.25 Euro pro kWh
 * - Eine Woche hat 7 Tage.
 * - 1000 kWh entsprechen 1 MWh.
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl aller Gebäude.
 * 2. Berechne den Tagesbedarf jeder Gebäudegruppe.
 * 3. Berechne den gesamten täglichen Energiebedarf.
 * 4. Berechne den Energiebedarf für eine Woche.
 * 5. Rechne den Wochenbedarf in MWh um.
 * 6. Berechne die verbleibende tägliche Energiemenge.
 * 7. Berechne die wöchentlichen Stromkosten.
 *    Verwende hierfür BigDecimal.
 * 8. In der Stadt werden 200 neue Wohnhäuser gebaut.
 * 9. Berechne den neuen täglichen Energiebedarf.
 * 10. Berechne die neue verbleibende Energiemenge.
 *
 * Kontrollwerte:
 *
 * Gesamtanzahl Gebäude: 1305
 *
 * Tagesbedarf Wohnhäuser: 18000 kWh
 * Tagesbedarf Bürogebäude: 20000 kWh
 * Tagesbedarf Einkaufszentren: 12000 kWh
 * Tagesbedarf Schulen: 6000 kWh
 *
 * Gesamter Tagesbedarf: 56000 kWh
 * Wochenbedarf: 392000 kWh
 * Wochenbedarf: 392.0 MWh
 * Verbleibende Tagesenergie: 24000 kWh
 * Wöchentliche Stromkosten: 98000.00 Euro
 *
 * Neuer Tagesbedarf: 59000 kWh
 * Neue verbleibende Tagesenergie: 21000 kWh
 *
 * BONUS:
 *
 * Berechne die prozentuale Auslastung des virtuellen
 * Tagesenergiebudgets vor und nach dem Neubau.
 *
 * Kontrollwerte:
 *
 * Ursprüngliche Auslastung: 70.0 %
 * Neue Auslastung: 73.75 %
 *
 * ============================================================
 * LEVEL 6 - 最終任務 (SAISHU NINMU)
 * DIE LETZTE MISSION
 * ============================================================
 *
 * MISSION 09 - OPERATION SAKURA
 *
 * Schwierigkeit: 5/5
 * Belohnung: 1000 XP
 * Klassenname: OperationSakura
 *
 * > 警告 - WARNING!
 * > データ障害 - DATA FAILURE!
 *
 * Ein schwerer Schneesturm zieht über Japan.
 * Das externe Verwaltungsnetzwerk des Kraftwerks
 * ist ausgefallen.
 *
 * Die unabhängigen technischen Sicherheitssysteme
 * sind nicht Bestandteil deiner Software.
 *
 * Deine Aufgabe besteht darin, die Büro-IT,
 * das Datenarchiv und die Verwaltungssoftware
 * wiederherzustellen.
 *
 * ------------------------------------------------------------
 * PHASE 1 - システム起動 (SYSTEMSTART)
 * ------------------------------------------------------------
 *
 * Stammdaten:
 *
 * - Kraftwerksname: Sakura
 * - Standort: Japan
 * - Ingenieur: Akira Tanaka
 * - Missions-ID: 2087000098765
 * - Sicherheitsbereich: S
 * - Ingenieur-Level: 10
 * - Erfahrungspunkte: 2500
 * - Außentemperatur: -5.5 Grad
 * - IT-Notfallmodus: true
 * - Mission abgeschlossen: false
 *
 * Ressourcen:
 *
 * - Aktive Verwaltungsserver: 15
 * - Defekte Verwaltungsserver: 10
 * - Maximale Serverkapazität: 40
 * - Rechenleistung: 2000 Einheiten
 * - Virtuelle Ressourcenpunkte: 1000
 * - Gerettete Dateien: 0
 * - Budget: 800000 Yen
 *
 * Aufgaben:
 *
 * 1. Speichere alle Werte in passenden Datentypen.
 * 2. Verwende final für unveränderliche Werte.
 * 3. Berechne die Gesamtanzahl der Server.
 * 4. Berechne die Anzahl freier Serverplätze.
 * 5. Gib den vollständigen Ausgangsstatus aus.
 *
 * Kontrollwerte:
 *
 * Gesamtanzahl Server: 25
 * Freie Serverplätze: 15
 *
 * ------------------------------------------------------------
 * PHASE 2 - 復旧 (FUKKYU) - WIEDERHERSTELLUNG
 * ------------------------------------------------------------
 *
 * Ereignisse:
 *
 * 1. Sechs defekte Verwaltungsserver werden repariert.
 * 2. Jede Reparatur kostet in der Simulation
 *    50 Recheneinheiten und 20 Ressourcenpunkte.
 * 3. Fünf neue Verwaltungsserver werden installiert.
 * 4. Jeder neue Server liefert 150 Recheneinheiten.
 * 5. Ein weiterer defekter Server wird repariert.
 *    Dabei entstehen dieselben virtuellen Kosten.
 *
 * Aktualisiere alle betroffenen Variablen.
 *
 * Verwende Zuweisungsoperatoren, ++ und --.
 *
 * Kontrollwerte:
 *
 * Aktive Server: 27
 * Defekte Server: 3
 * Gesamtanzahl Server: 30
 * Freie Serverplätze: 10
 * Rechenleistung: 2400
 * Ressourcenpunkte: 860
 *
 * ------------------------------------------------------------
 * PHASE 3 - 記録保存 (KIROKU HOZON) - ARCHIVIERUNG
 * ------------------------------------------------------------
 *
 * Drei historische Datenarchive wurden gefunden.
 *
 * - Archiv A: 2500 Dateien
 * - Archiv B: 1800 Dateien
 * - Archiv C: 1200 Dateien
 * - Beschädigte Dateien: 237
 * - Verfügbare Speichermedien: 8
 * - Dateigröße pro Datei: 5 MB
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl gefundener Dateien.
 * 2. Ziehe die beschädigten Dateien ab.
 * 3. Aktualisiere die Anzahl geretteter Dateien.
 * 4. Berechne die Anzahl ganzer Dateien pro Speichermedium.
 * 5. Berechne die verbleibenden Dateien mit Modulo.
 * 6. Berechne die gesamte Datenmenge in MB.
 * 7. Rechne die Datenmenge in GB um.
 *
 * Verwende 1000 MB pro GB.
 *
 * Kontrollwerte:
 *
 * Gefundene Dateien: 5500
 * Gerettete Dateien: 5263
 * Dateien pro Speichermedium: 657
 * Übrige Dateien: 7
 * Datenmenge: 26315 MB
 * Datenmenge: 26.315 GB
 *
 * ------------------------------------------------------------
 * PHASE 4 - 購入 (KONYU) - BESCHAFFUNG
 * ------------------------------------------------------------
 *
 * Die Forschungsabteilung benötigt neue Hardware.
 *
 * Einkaufsliste:
 *
 * - 5 Computer zu jeweils 55000 Yen
 * - 8 RAM-Module zu jeweils 12500 Yen
 * - 4 SSDs zu jeweils 15000 Yen
 *
 * Zusätzlich:
 *
 * - IT-Dienstleistung: 45000 Yen
 * - Staatlicher Forschungszuschuss: 250000 Yen
 *
 * Aufgaben:
 *
 * 1. Berechne die Kosten jeder Produktart.
 * 2. Berechne die gesamten Hardwarekosten.
 * 3. Addiere die IT-Dienstleistung.
 * 4. Ziehe sämtliche Ausgaben vom Budget ab.
 * 5. Addiere den Forschungszuschuss.
 * 6. Das Hardwareupgrade verdoppelt die Rechenleistung.
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 *
 * Kontrollwerte:
 *
 * Computer: 275000 Yen
 * RAM-Module: 100000 Yen
 * SSDs: 60000 Yen
 * Hardwarekosten: 435000 Yen
 * Gesamtausgaben: 480000 Yen
 * Budget vor Zuschuss: 320000 Yen
 * Budget nach Zuschuss: 570000 Yen
 * Rechenleistung: 4800
 *
 * ------------------------------------------------------------
 * PHASE 5 - 桜の復活 (SAKURA NO FUKKATSU)
 * DIE WIEDERGEBURT VON SAKURA
 * ------------------------------------------------------------
 *
 * > FINAL DATA RECOVERY INITIATED...
 *
 * Ereignisse:
 *
 * 1. Repariere die drei verbliebenen Verwaltungsserver.
 *    Jede Reparatur kostet 50 Recheneinheiten
 *    und 20 virtuelle Ressourcenpunkte.
 *
 * 2. Eine abschließende Datenanalyse verbraucht
 *    weitere 850 Recheneinheiten.
 *
 * 3. Ein Forschungsprojekt stellt zusätzlich
 *    200 virtuelle Ressourcenpunkte zur Verfügung.
 *
 * 4. Die Archivierung verbraucht 300 Ressourcenpunkte.
 *
 * 5. Du erhältst 1500 Erfahrungspunkte.
 *
 * 6. Ein Missionsbonus verdoppelt deine gesamten XP.
 *
 * 7. Dein Ingenieur-Level steigt um 1.
 *
 * 8. Du erhältst eine Belohnung von 150000 Yen
 *    für das Forschungsbudget.
 *
 * 9. Setze den IT-Notfallmodus auf false.
 *
 * 10. Setze Mission abgeschlossen auf true.
 *
 * Kontrollwerte:
 *
 * Aktive Server: 30
 * Defekte Server: 0
 * Rechenleistung: 3800
 * Ressourcenpunkte: 700
 * Erfahrungspunkte: 8000
 * Ingenieur-Level: 11
 * Budget: 720000 Yen
 *
 * ------------------------------------------------------------
 * PHASE 6 - 最終報告 (SAISHU HOKOKU)
 * DER ABSCHLUSSBERICHT
 * ------------------------------------------------------------
 *
 * Erstelle eine vollständige Konsolenausgabe.
 *
 * Erwartete Endausgabe:
 *
 * ========================================
 *          原子力発電所 SAKURA
 *           OPERATION SAKURA
 * ========================================
 *
 * > システム正常 - SYSTEM NORMAL
 *
 * Ingenieur: Akira Tanaka
 * Standort: Japan
 * Sicherheitsbereich: S
 * Ingenieur-Level: 11
 * Erfahrungspunkte: 8000
 *
 * === SERVER STATUS ===
 *
 * Aktive Server: 30
 * Defekte Server: 0
 * Freie Serverplätze: 10
 *
 * === DATENARCHIV ===
 *
 * Gerettete Dateien: 5263
 * Gerettete Daten: 26.315 GB
 *
 * === RESSOURCEN ===
 *
 * Rechenleistung: 3800
 * Ressourcenpunkte: 700
 *
 * === FINANZEN ===
 *
 * Startbudget: 800000 Yen
 * Gesamtausgaben: 480000 Yen
 * Gesamte Einnahmen: 400000 Yen
 * Restbudget: 720000 Yen
 *
 * === MISSIONSSTATUS ===
 *
 * IT-Notfallmodus: false
 * Mission abgeschlossen: true
 *
 * > 復旧完了 - WIEDERHERSTELLUNG ABGESCHLOSSEN
 * > 任務完了 - MISSION COMPLETE
 *
 * ========================================
 *              おめでとう！
 *             GLÜCKWUNSCH!
 * ========================================
 *
 * ============================================================
 * HARDCORE-MODUS - 改善 (KAIZEN)
 * DIE KUNST DER STÄNDIGEN VERBESSERUNG
 * ============================================================
 *
 * Schwierigkeit: 5/5+
 * Belohnung: 500 zusätzliche XP
 *
 * Ein japanischer Meister verbessert seine Arbeit
 * auch nach erfolgreichem Abschluss einer Mission.
 *
 * Ergänze deinen OperationSakura-Code um folgende Aufgaben:
 *
 * 1. Berechne die prozentuale Serverauslastung.
 *
 * 2. Berechne den prozentualen Anteil der geretteten Dateien.
 *
 * 3. Berechne den prozentualen Anteil beschädigter Dateien.
 *
 * 4. Berechne, wie viel Prozent der ursprünglichen
 *    Ressourcenpunkte noch vorhanden sind.
 *
 * 5. Berechne die Anzahl vollständig möglicher
 *    Datenanalysen mit der verbleibenden Rechenleistung.
 *
 *    Eine Analyse benötigt 256 Recheneinheiten.
 *
 * 6. Berechne die danach verbleibende Rechenleistung.
 *
 * 7. Berechne die Anzahl vollständiger Archivierungsaufträge
 *    mit den verbleibenden Ressourcenpunkten.
 *
 *    Ein Auftrag benötigt 45 Ressourcenpunkte.
 *
 * 8. Berechne die danach verbleibenden Ressourcenpunkte.
 *
 * 9. Kaufe zehn zusätzliche Verwaltungsserver.
 *    Ein Server kostet 55000 Yen.
 *
 * 10. Berechne die Gesamtkosten mit BigDecimal.
 *
 * 11. Berechne das verbleibende Budget.
 *
 * 12. Aktualisiere die Anzahl aktiver Server.
 *
 * 13. Berechne die neue Serverauslastung.
 *
 * Kontrollwerte:
 *
 * Serverauslastung: 75.0 %
 * Gerettete Dateien: ca. 95.69 %
 * Beschädigte Dateien: ca. 4.31 %
 * Verbleibende Ressourcenpunkte: 70.0 %
 *
 * Vollständige Datenanalysen: 14
 * Übrige Rechenleistung: 216
 *
 * Vollständige Archivierungsaufträge: 15
 * Übrige Ressourcenpunkte: 25
 *
 * Kosten neuer Server: 550000 Yen
 * Restbudget: 170000 Yen
 * Aktive Server: 40
 * Neue Serverauslastung: 100.0 %
 *
 * ============================================================
 * SECRET MISSION - 暗号 (ANGO)
 * DAS GEHEIMNIS DER KIRSCHBLÜTE
 * ============================================================
 *
 * Schwierigkeit: 5/5+
 * Belohnung: 250 zusätzliche XP
 * Klassenname: SakuraCode
 *
 * Nakamura-Sensei hinterlässt dir ein mathematisches Rätsel
 * auf einem alten Stück Papier.
 *
 * Rätselzahl: 1986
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
 * 5. Berechne die Quersumme.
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
 * Erste Ziffer: 1
 * Zweite Ziffer: 9
 * Dritte Ziffer: 8
 * Vierte Ziffer: 6
 * Quersumme: 24
 * Produkt: 432
 * Umgekehrte Zahl: 6891
 *
 * Lernziel:
 * Ganzzahlendivision, Modulo, mathematisches Denken
 *
 * ============================================================
 *                   任務記録 - MISSIONSLOGBUCH
 * ============================================================
 *
 * [ ] 01 - IngenieurProfil              100 XP
 * [ ] 02 - EnergieRechner               150 XP
 * [ ] 03 - MessdatenArchiv              200 XP
 * [ ] 04 - AnalyseAlgorithmus           250 XP
 * [ ] 05 - RessourcenVerwaltung         300 XP
 * [ ] 06 - ComputerWartung              350 XP
 * [ ] 07 - ForschungsBudget            500 XP
 * [ ] 08 - StadtEnergieBilanz           600 XP
 * [ ] 09 - OperationSakura             1000 XP
 * [ ] Kaizen-Modus                      500 XP
 * [ ] Secret Mission                   250 XP
 *
 * Abgeschlossene Missionen: 0 / 11
 * Gesammelte Erfahrungspunkte: 0 / 4200 XP
 *
 * ============================================================
 *                   階級 - KARRIERESYSTEM
 * ============================================================
 *
 *    0 XP - Shoshinsha     (Anfänger)
 *  250 XP - Kenshusei      (Auszubildender)
 *  700 XP - Gijutsusha     (Ingenieur)
 * 1350 XP - Kenkyusha      (Forscher)
 * 1850 XP - Senmonka       (Spezialist)
 * 2450 XP - Shunin         (Leitender Ingenieur)
 * 3450 XP - Sensei         (Meister)
 * 3950 XP - Kaizen Master  (Meister der Verbesserung)
 * 4200 XP - Densetsu       (Legende)
 *
 * ============================================================
 *                   JAVA SKILL TREE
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
 *                         桜
 *
 *                       /\
 *                      /  \
 *                     /    \
 *                    /      \
 *                   /--------\
 *                  /          \
 *                 /            \
 *                /______________\
 *
 *                     富士山
 *                    MOUNT FUJI
 *
 *                  七転び八起き
 *
 *         Siebenmal fallen, achtmal aufstehen.
 *
 *                     頑張って！
 *
 *                GANBATTE - VIEL ERFOLG!
 *
 * ============================================================
 */
}
