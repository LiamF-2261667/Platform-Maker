# UC7 Een platformlevel opslaan

## Fully dressed use case

<ins>Use case</ins> :   Een platformlevel opslaan.
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Precondities</ins> :   Het level moet al aangemaakt zijn.
<br><ins>Postcondities</ins> :   Alle wijzigingen aan een level zijn opgeslagen en de laatst opgeslagen versie van het level wordt getoond in het leveloverzicht.
<br>
| **MAIN SUCCESS SCENARIO** |  |
|---|---|
| 1. Het kind bevindt zich in de editormodus, heeft wijzigingen gemaakt aan een level en wilt deze opslaan. |  |
|  | 2. Het systeem maakt gebruik van de functionaliteit 'automatisch opslaan' om alle wijzigingen periodiek op te slaan. |
| **EXTENSION 1** |  |
| 1a. Het kind verlaat de editormodus. |  |
|  | 2. Het systeem slaat het level op. |
| **EXTENSION 2** |  |
| 2a. Het kind opent de speelmodus om zijn level te spelen. |  |
|  | 3. Het systeem slaat het level op. |

## Systeemsequentiediagram
![Use_case_diagram drawio](Images/SSD_UC7.png)


## Contracten
| | |
|---|---|
| **Name** | modifyLevel() |
| **Cross References** | Een tile plaatsen (1), |
|  | Een platform plaatsen waarop gesprongen kan worden (3) |
|  | De achtergrondmuziek of -afbeelding wijzigen (5) |
|  | Een bestaande tile wijzigen (6) |
|  | Een platformlevel opslaan (7) |
| **Pre-condities** | Een level bestaat en staat open in de editor. |
| **Post-condities** | Een of meerdere elementen in het level of het level zijn gewijzigd. (Instance creation or deletion / Attribute modification) |
| | |
| **Name** | exitLevel() |
| **Cross References** | Een platformlevel opslaan (7) |
| **Pre-condities** | Het level moet al gemaakt zijn en staat open in de editor. |
| **Post-condities** | De editormodus werd afgesloten en het leveloverzicht werd geopend. (Instance creation and deletion) |
|  | Het level werd opgeslagen. (Storage modification) |
| | |
| **Name** | playLevel() |
| **Cross References** | Een platformlevel opslaan (7) |
|  | Een platformlevel spelen (10) |
| **Pre-condities** | Het level moet al gemaakt zijn en staat open in de editor. |
| **Post-condities** | De editormodus werd afgesloten en de speelmodus werd geopend. (Instance creation and deletion) |
|  | Het level werd opgeslagen. (Storage modification) |

## UML Diagrammen ontwerp

![Use_case_diagram drawio](Images/Interactiediagram_UC7.png)

![Use_case_diagram drawio](Images/Klassediagram_UC7.png)
