# UC4 Een nieuwe tile toevoegen

## Fully dressed use case

<ins>Use case</ins> :   Een nieuwe tile toevoegen.
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Precondities</ins> :   De gebruiker zit in de editor van een level.
<br><ins>Postcondities</ins> :   Er is een nieuwe tegel toegevoegd aan de toolbar.
<br>
| **MAIN SUCCESS SCENARIO** |  |
|---|---|
| 1. Het kind drukt op de “toevoegen”-knop in de toolbar. |  |
|  | 2. Het systeem toont het “tegel toevoegen”-modal. |
| 3. Het kind selecteert het gedrag van de tegel. |  |
|  | 4. Het systeem onthoudt het gevraagde gedrag |
| 5. Het kind druk op de “upload”-knop om een texture te selecteren.  |  |
|  | 6. Het bestandssysteem opent. |
| 7. Het kind kiest een foto. |  |
|  | 8. De foto wordt in het systeem gezet en aangepast zodat het in de juiste dimensies voorkomt. |
| 9. Het kind drukt op de “klaar”-knop. |  |
|  | 10. Het systeem voegt een nieuwe tegel toe aan de toolbar met de gegeven texture en gedrag. |
| Extension 1 |  |
| 5a. Het kind selecteert een texture uit een gegeven lijst. |  |
|  | 6. Het systeem onthoudt de gekozen texture. |
| 7. Het kind drukt op de “klaar”-knop. |  |
|  | 8. Het systeem voegt een nieuwe tegel toe aan de toolbar met de gegeven texture en gedrag. |

## Systeemsequentiediagram
![Use_case_diagram drawio](Images/SSD_UC4.png)

## Contracten

|  |  |
|---|---|
| **Name** | createTile() |
| **Cross References** | Een nieuwe tile toevoegen (4) |
| **Precondities** | De gebruiker zit in de editor van een level. |
| **Postcondities** | Het “tegel toevoegen”-modal is geopend. (Instance creation) |
|  |  |
| **Name** | toggleBehaviour(behaviour) |
| **Cross References** | Een nieuwe tile toevoegen (4) |
|  | Een bestaande tile wijzigen (6) |
| **Precondities** | Het “tegel toevoegen”-modal is geopend. |
| **Postcondities** | Het gekozen gedrag is getoggled. (Attribute modification) |
|  |  |
| **Name** | uploadTexture() |
| **Cross References** | Een nieuwe tile toevoegen (4) |
|  | Een bestaande tile wijzigen (6) |
| **Precondities** | Het “tegel toevoegen”-modal is geopend. |
| **Postcondities** | Een file-dialog, die enkel foto’s accepteert, is geopend. (Instance creation) |
|  |  |
| **Name** | useTexture(location) |
| **Cross References** | Een nieuwe tile toevoegen (4) |
|  | Een bestaande tile wijzigen (6) |
| **Precondities** | Een geldig bestand is geselecteerd. |
| **Postcondities** | Er is een nieuwe texture aangemaakt volgens het geselecteerde bestand. (Instance creation) |
|  | De nieuwe texture is automatisch aangepast zodat het binnen het formaat van een tegel past. (Attribute modification) |
|  | De nieuwe texture is ingesteld als de texture voor de nieuwe tegel. (Attribute modification) |
|  |  |
| **Name** | chooseTexture(texture) |
| **Cross References** | Een nieuwe tile toevoegen (4) |
|  | Een bestaande tile wijzigen (6) |
| **Precondities** | Het “tegel toevoegen”-modal is geopend. |
| **Postcondities** | De gekozen texture is ingesteld als de texture voor de nieuwe tegel. (Attribute modification) |
|  |  |
| **Name** | done() |
| **Cross References** | Een nieuwe tile toevoegen (4) |
|  | Een bestaande tile wijzigen (6) |
| **Precondities** | Er is een texture ingesteld voor de nieuwe tegel. |
| **Postcondities** | De nieuwe tegel toegevoegd aan de toolbar volgens de gegeven texture en gedragen. (Attribute modification) |
|  |  |

## UML Diagrammen ontwerp

![Use_case_diagram drawio](Images/Interactiediagram_UC4.png)

![Use_case_diagram drawio](Images/Klassediagram_UC4.png)
