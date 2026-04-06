# UC9 Een platformlevel delen

## Fully dressed use case

<ins>Use case</ins> :   Een platformlevel delen.
<br><ins>Actoren</ins> :   Kind (8-13j), ontvanger (8-13j)
<br><ins>Precondities</ins> :   Er moet minstens 1 level aanwezig zijn.
<br> Het leveloverzicht is actief.
<br><ins>Postcondities</ins> :   De ontvanger heeft het gedeelde level in zijn leveloverzicht gezet.
<br>

| **MAIN SUCCESS SCENARIO** |  |
|---|---|
| 1. Het kind zit op een computer. |  |
| 2. Het kind drukt op de “exporteer”-knop van een level. |  |
|  | 3. Het systeem toont een file dialog om het level op te slaan. |
| 4. Het kind deelt het opgeslagen bestand met iemand anders |  |
| 5. De ontvanger navigeert naar het leveloverzicht. |  |
| 6. De ontvanger drukt op de “importeer”-knop. |  |
|  | 7. Het systeem toont een file dialog om een level in te laden. |
| 8. De ontvanger navigeert naar het verkregen bestand. |  |
|  | 9. Het systeem voegt het gekozen level toe aan het leveloverzicht. |
| **Extension 1** |  |
| 1a. Het kind zit op een mobiel toestel |  |
| 2. Het kind drukt op de “delen”-knop van een level in het leveloverzicht |  |
|  | 3. Het systeem toont een overzicht van apps waarmee hij het level kan delen. |
| 4. Het kind kiest een deeloptie en stuurt het door naar iemand. |  |
|  | 5. Het systeem exporteert het level. |
|  | 6. Het bestand wordt doorgestuurd naar de gevraagde persoon via de geselecteerde methode. |
| 7. De ontvanger download het ontvangen bestand. |  |
| 8. De ontvanger klikt op het gedownloade bestand. |  |
|  | 9. De applicatie start op, importeert het bestand en voegt het level toe aan het leveloverzicht. |
| **Extension 2** |  |
|  | 3a. Het systeem geeft een waarschuwing dat er geen goal is in het level. |
| 4. Het kind kan ervoor kiezen om het level toch te exporteren/delen. |  |
|  | Exporteren gebeurt volgens het hoofd scenario |

## Systeemsequentiediagram
![Use_case_diagram drawio](Images/SSD_UC9.png)

## Contracten
|  |  |
|---|---|
| **Name** | export(level) |
| **Cross References** | Een platformlevel delen (9) |
| **Precondities** | Het level is opgeslagen. |
| **Postcondities** | Het exporteerproces is gestart met een file dialog. (Instance creation) |
|  |  |
| **Name** | atLocation(uri) |
| **Cross References** | Een platformlevel delen (9) |
| **Precondities** | Het exporteerproces is gestart. |
| | Het programma runt op een computer |
| **Postcondities** | Het geselecteerde level bij de start van het exporteerproces is opgeslagen als een enkel bestand op de gegeven locatie (uri). (Instance creation) |
|  | Het file dialog is gesloten (Instance deletion) |
|  |  |
| **Name** | import() |
| **Cross References** | Een platformlevel delen (9) |
| **Precondities** | / |
| **Postcondities** | Het importeerproces is gestart met een file dialog. (Instance creation) |
|  |  |
| **Name** | fromLocation(uri) |
| **Cross References** | Een platformlevel delen (9) |
| **Precondities** | Het importeerproces is gestart|
| **Postcondities** | Het bestand op de gegeven locatie is toegevoegd aan het leveloverzicht. (Instance creation) |
|  | Het file dialog is gesloten. (Instance deletion) |
|  |  |
| **Name** | share(level) |
| **Cross References** | Een platformlevel delen (9) |
| **Precondities** | Het level is opgeslagen. |
| | Het programma runt op een mobiel toestel.|
| **Postcondities** | Het deelproces is gestart met een share dialog. (Instance creation) |
|  |  |
| **Name** | via(method, recipient) |
| **Cross References** | Een platformlevel delen (9) |
| **Precondities** | Het deelproces is gestart. |
| **Postcondities** | Het geselecteerde level bij de start van het deelproces is gedeeld met een gegeven ontvanger via de app naar keuze. (Instance creation) |
|  | De share dialog is gesloten. (Instance deletion) |
|  |  |
| **Name** | startWith(file) |
| **Cross References** | Een platformlevel delen (9) |
| **Precondities** | Het bestand is een geldig level. |
| **Postcondities** | De applicatie is opgestart. (Instance creation) |
|  | Een level volgens het gegeven bestand is toegevoegd aan het leveloverzicht. (Instance creation) |

## UML Diagrammen ontwerp

![Use_case_diagram export pc drawio](Images/Interactiediagram_UC9_export_pc.png)
![Use_case_diagram export mobiel drawio](Images/Interactiediagram_UC9_export_mobiel.png)
![Use_case_diagram import pc drawio](Images/Interactiediagram_UC9_import_pc.png)
![Use_case_diagram import mobiel drawio](Images/Interactiediagram_UC9_import_mobiel.png)

![Use_case_diagram drawio](Images/Klassediagram_UC9.png)
