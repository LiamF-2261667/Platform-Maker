# UC1 Een tile plaatsen

## Fully dressed use case

<ins>Use case</ins> :   Een tile plaatsen.
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Precondities</ins> :   De editor modus staat open.
<br><ins>Postcondities</ins> :   Een tile is geplaatst in het level.
<br>
| **MAIN SUCCESS SCENARIO** |  |
|---|---|
| 1. Het kind selecteert de tile die hij wil plaatsen. |  |
| 2. Het kind klikt op de positie in het level waar hij de tile wil plaatsen |  |
|  | 3. Het systeem zet de tile op de aangeduide locatie in het level. |
| **EXTENSION 1** |  |
| 2a. Het kind sleept een reeds geplaatste tile naar een andere locatie in het level. |  |
|  | 3. Het systeem verplaatst de tile van de originele locatie naar de nieuwe aangeduide locatie in het level. |
| **EXTENSION 2** |  |
|  | 3a. Het systeem zet de tile op de aangeduide locatie in het level. |
| 4. Het kind realiseert dat de tile niet op de juiste locatie staat. |  |
| 5. Het kind klikt op de undo knop. |  |
|  | 6. Het systeem verplaatst de tile terug naar de originele locatie in het level. |
| **EXTENSION 3** |  |
|  | 3b. Het systeem zet de tile op de aangeduide locatie in het level. |
| 4. Het kind realiseert dat de tile niet op de juiste locatie staat. |  |
| 5. Het kind selecteert het gom-icoon |  |
|  | 6. Het systeem activeert de gom-modus |
| 7. Het kind klikt opnieuw op de tile. |  |
|  | 8. Het systeem verwijdert de tile uit het level. |

## Systeemsequentiediagram
![Use_case_diagram drawio](Images/SSD_UC1.png)


## Contracten
| | |
|---|---|
| **Name** | selectMaterial(material) |
| **Cross References** | Een tile plaatsen (1), |
|  | Een andere tile selecteren (2) |
| **Pre-condities** | Een level staat open in de editor. |
| **Post-condities** | Er is een nieuw materiaal geselecteerd (Attribute modification) |
| | |
| **Name** | placeTile() |
| **Cross References** | Een tile plaatsen (1), |
|  | Eeen platform plaatsen waarop gesprongen kan worden (3) |
| **Pre-condities** | Een level staat open in de editor. |
| **Post-condities** | De tile is geplaatst op de gegeven positie (attribute modification) |
| | |
| **Name** | selectEraser() |
| **Cross References** | Een tile plaatsen (1) |
| **Pre-condities** | Een level staat open in de editor. |
| **Post-condities** | De eraser-modus werd ingeschakeld. (attribute modification) |
| | |
| **Name** | selectPosition(x, y) |
| **Cross References** | Een tile plaatsen (1) |
| **Pre-condities** | Een level staat open in de editor. |
|  | De gekozen positie is geldig. |
| **Post-condities** | De tile is verwijderd. (Instance deletion) |
| | |
| **Name** | selectUndo() |
| **Cross References** | Een tile plaatsen (1) |
| **Pre-condities** | Een level staat open in de editor. |
|  | Er moet al eens een actie uitgevoerd zijn. |
| **Post-condities** | De vorige actie is ongedaan gemaakt. (Attribute modification) |

## UML Diagrammen ontwerp

![Use_case_diagram drawio](Images/Interactiediagram_UC1.png)

![Use_case_diagram drawio](Images/Klassediagram_UC1.png)
