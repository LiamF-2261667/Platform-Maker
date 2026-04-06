# UC2 Een andere tile selecteren


## Fully dressed use case
<ins>Use case</ins> :   Een andere tile selecteren.
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Precondities</ins> :   De editor modus staat open.
<br><ins>Postcondities</ins> :   Het geselecteerde tile is gewijzigd.
| **MAIN SUCCESS SCENARIO** |  |
|---|---|
| Het kind klikt op een ander type tile (dan het huidige geselecteerde type) in het menu. |  |
|  | Het systeem markeert dit type tile als geselecteerd type tile. |


## Systeemsequentiediagram
![Use_case_diagram drawio](Images/SSD_UC2.png)

## Contracten
| | |
|---|---|
| Name | chooseTile() |
| Cross References | Een andere tile selecteren (2), |
|  | Een nieuwe tile toevoegen (4), |
|  | Een bestaande tile wijzigen (6) |
| Pre-condities | Er is een level geopend in de editor. |
| Post-condities | Er is een nieuwe tile geselecteerd. (Association used) |

## UML Diagrammen ontwerp

![Use_case_diagram drawio](Images/Interactiediagram_UC2.png)

![Use_case_diagram drawio](Images/Klassediagram_UC2.png)
