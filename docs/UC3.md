# UC3 Een platform plaatsen waarop gesprongen kan worden.

## Fully dressed use case

<ins>Use case</ins> :   Een platform plaatsen waarop gesprongen kan worden.
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Precondities</ins> :   Een level staat open in de editor waarin een platform aanwezig is.
<br><ins>Postcondities</ins> :   Er staat een nieuwe tile in het level waarop gesprongen kan worden.
<br>
| **MAIN SUCCESS SCENARIO** |  |
|---|---|
| 1. Het kind plaatst een platformtile. |  |
| | 2. De tile wordt geplaatst op de positie waar het kind het wou plaatsen |
|  | 3. Er wordt gedetecteerd vanwaar er gesprongen kan worden op de tile. |
|  | 4. Het systeem toont een parabolische stippellijn (jumpline) die de mogelijke sprong voorstelt. |
| **EXTENSION 1** |  |
| |4a. Het systeem toont geen jumpline |
| 5. Het kind weet dat de sprong niet rechtstreeks haalbaar is | |
| 6. Het kind verplaatst de platformtile | |
| | 7. De tile wordt geplaatst op de positie waarnaar het kind het wil plaatsen |
| | 8. Er wordt gedetecteerd vanwaar er gesprongen kan worden op de tile |
| | 9. Het systeem toont een jumpline die de mogelijke sprong voorstelt |
| 10. Het kind weet dat de sprong haalbaar is en vanwaar | |


## Systeemsequentiediagram
![Use_case_diagram drawio](Images/SSD_UC3.png)


## Contracten
| | |
|---|---|
| **Name** | placeTile() |
| **Cross References** | Een tile plaatsen (1), |
|  | Eeen platform plaatsen waarop gesprongen kan worden (3) |
| **Pre-condities** | Een level staat open in de editor. |
| **Post-condities** | De tile is geplaatst op de gegeven positie (attribute modification) |
| | De gebruiker heeft gezien vanwaar er allemaal op de tile gesprongen kan worden. (Instance creation) |
| | |
| **Name** | moveTile(tile, newPosition) |
| **Cross References** | Een platform plaatsen waarop gesprongen kan worden (3) |
| **Pre-condities** | Een level staat open in de editor en er bestaat al een tile. |
| **Post-condities** | De tile is verplaatst naar de gegeven positie. (Attribute modification) |
| | De gebruiker heeft gezien vanwaar er allemaal op de tile gesprongen kan worden. (Instance creation) |

## UML Diagrammen ontwerp

![Use_case_diagram drawio](Images/Interactiediagram_UC3.png)

![Use_case_diagram drawio](Images/Klassediagram_UC3.png)
