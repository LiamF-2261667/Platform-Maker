# UC8 Een level inladen

## Fully dressed use case

<ins>Use case</ins> :   Een level inladen.
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Precondities</ins> :   Er moet minstens 1 level aanwezig zijn.
<br><ins>Postcondities</ins> :   Het level wordt geladen of er wordt een foutmelding gegeven.
<br>

| **MAIN SUCCESS SCENARIO** |  |
|---|---|
| 1. Het kind wilt een level inladen. |  |
| 2. Het kind navigeert naar het leveloverzicht. |  |
|  | 3. Het systeem toont het leveloverzicht. |
| 4. Het kind selecteert de edit-knop van het level dat hij wilt inladen. |  |
|  | 5. Het systeem toont dit level in de editor. |
| **EXTENSION 1** |  |
| 2a. Het kind drukt op de importeerknop. |  |
| 3. Het kind zoekt in zijn extern bestandssysteem het level dat hij wilt importeren. |  |
|  | 4. Het systeem importeert het level. |
|  | 5. Het level wordt in het leveloverzicht getoond. |
| **EXTENSION 2** |  |
| 2a.3a. Het kind zoekt in zijn extern bestandssysteem het level dat hij wilt importeren. |  |
|  | 4. Het systeem slaagt er niet in het level te importeren. |
|  | 5. Het systeem toont een foutmelding. |

## Systeemsequentiediagram
![Use_case_diagram drawio](Images/SSD_UC8.png)

## Contracten

|  |  |
|---|---|
| **Name** | goToOverview() |
| **Cross References** | Een platformlevel laden (8) |
|  | Een platformlevel spelen (10) |
| **Precondities** | / |
| **Postcondities** | Het leveloverzicht is geopend.(Association formed) |
|  |  |
| **Name** | importLevel() |
| **Cross References** | Een platformlevel laden (8) |
| **Precondities** | Toegang moet gegeven worden tot bestanden op het apparaat. |
| **Postcondities** | De bestandsmanager heeft een nieuw level aan de lijst van levels in het leveloverzicht toegevoegd of stuurde een error-melding. (Instance creation, Attribute modification) |
|  |  |
| **Name** | openLevelInEditorl() |
| **Cross References** | Een platformlevel laden (8) |
|| Een platformlevel spelen (10)|
| **Precondities** | Het level moet bestaan. |
| **Postcondities** | De editor heeft een level geopend. (Attribute modification) |

## UML Diagrammen ontwerp

![Use_case_diagram drawio](Images/Interactiediagram_UC8.png)

![Use_case_diagram drawio](Images/Klassediagram_UC8.png)
