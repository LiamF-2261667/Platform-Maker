# Platform Maker

## Probleemstelling
Er zijn zeer veel populaire 2D-platformerspellen, zoals de Super Mario-games of meer recent Celeste, Shovel Knight, en meer. Deze spellen zijn zeer populair bij kinderen. Soms raken deze kinderen geïnspireerd en willen ze zelf hun eigen platformlevels of -games creëren. Zonder programmeerervaring is dit eerder lastig om mee te beginnen. Nintendo heeft dit probleem al eens aangepakt met Super Mario Maker, te zien in figuur 1, waarmee fans van de serie makkelijk hun eigen levels kunnen maken, spelen en delen met anderen.

![Super Mario Maker 2 screenshot](docs/Images/mariomaker.jpg)
Figuur 1: Super Mario Maker 2

Het grote probleem met deze software en gelijkaardige platformer-editors is dat er zeer weinig aanpasbaarheid is. Vaak staan alle textures, de muziek en de physics vast. Verder is de enige commercieel succesvolle editor van deze aard, *Super Mario Maker*, alleen verkrijgbaar op consoles (WiiU & Switch). Hieruit volgt dat kinderen met alleen een computer of tablet tot hun beschikking weinig goede opties hebben. Naast specifieke platformer-editors zijn er visuele programmeertalen zoals Scratch, te zien in figuur 2, die intuïtiever zijn voor mensen zonder programmeerervaring. Hiermee een volledige platformergame maken vergt eerder veel tijd en dit is zeker niet makkelijk om aan te beginnen.

![Scratch screenshot](docs/Images/scratch.png)
Figuur 2: Scratch

Verder is het moeilijk een platform-editor voor deze doelgroep te maken. Er moet namelijk met veel dingen rekening gehouden worden, zoals bijvoorbeeld het valideren van haalbare levels. Het is (zeker voor iemand binnen de doelgroep) makkelijk om een onmogelijk level te creëren. Als een sprong te ver is, een obstakel in de weg zit, etc. dan kan het karakter nooit bij de goal geraken. De oplossing die Mario Maker en vele andere platform-editors gebruiken is de speler zelf het level laten halen voordat het wordt goedgekeurd. De doelgroep van 8-13-jarigen zijn echter niet allemaal even goed, zo kan een haalbaar level toch niet goedgekeurd worden.

Ook is het van cruciaal belang dat de gebruiker meteen van start kan gaan en alles duidelijk uitgelegd krijgt. Ons doelpubliek is echter zeer ongeduldig en vragen om een uitgebreide tutorial te volgen zal al snel veel mensen doen afhaken. Constante, subtiele hulp zal dus nodig zijn gedurende het hele creatieproces. Buiten de interface is er ook nog hulp nodig bij het designen van levels. Dat is bijvoorbeeld iets waar Mario Maker veel last van heeft. Spelers worden erin gegooid en maken een paar levels waarbij ze 100 vijanden op elkaar zetten (zie figuur 3) en dan zijn ze het moe. Ook plaatsen ze soms platformen die nooit te bereiken zijn en in het algemeen wordt er een hele hoop nutteloze objecten geplaatst. Om het publiek geïnteresseerd te houden, wordt er dus gevraagd naar begeleiding bij het volledige proces, zowel bij het leren van de interface als bij het designen.

![Super Mario Maker 2 met veel vijanden screenshot](docs/Images/mariomaker_enemies.png)
Figuur 3: Super Mario Maker 2 Goomba Level

Om het andere probleem van Mario Maker op te lossen, zal er een systeem voor eigen objecten moeten zijn. Iets waarmee gebruikers zelf tekeningen, muziek, etc. kunnen toevoegen die bepaalde interacties hebben met de wereld. Dat wordt nog moeilijker gemaakt doordat het ook nog eens heel intuïtief moet zijn. Het systeem zal dus veel aanpasbaarheid moeten toestaan, maar het moet ook simpel genoeg blijven.

Wij willen dus een platform-maker ontwikkelen waar kinderen tussen 8 en 13 jaar makkelijk mee kunnen beginnen en die over een hoge graad van aanpasbaarheid beschikt, onder andere van textures en muziek. Verder kan de gebruiker snel zijn creatie testen, opslaan en delen met andere gebruikers.

## Use case diagram
![Use_case_diagram drawio](docs/Images/Use_Case_Diagram_V2.png)

## Use cases
<details>

<summary>UC1 Een tile plaatsen</summary>

### UC1 Een tile plaatsen

<ins>Use case</ins> :   Een tile plaatsen
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind opent de applicatie en begint een level te maken. Hij gebruikt de standaard geselecteerde tile, een tile van het type platform, en klikt op de positie waar deze geplaatst moet worden.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>Het kind heeft een tile op de foute positie gezet. Hij gebruikt de undo-knop om de laatste actie ongedaan te maken.
<br><br>Het kind heeft een tile op de foute positie gezet. Hij gebruikt de gom en klikt op deze tile om die te verwijderen.
<br><br>Het kind heeft de tile op de foute positie gezet. Hij klikt op deze tile en verplaatst die naar de juiste positie.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC1.md)
</details>

<details>

<summary>UC2 Een andere tile selecteren</summary>

### UC2 Een andere tile selecteren

<ins>Use case</ins> :   Een andere tile selecteren
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind opent de applicatie en begint een level te maken. Hij wil een andere tile plaatsen dan degene die nu geselecteerd is. Hij klikt op een andere tile in het menu om deze te selecteren.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC2.md)
</details>

<details>

<summary>UC3 Een platform plaatsen waarop gesprongen kan worden</summary>

### UC3 Een platform plaatsen waarop gesprongen kan worden

<ins>Use case</ins> :   Een platform plaatsen waarop gesprongen kan worden
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind opent de applicatie en begint een level te maken. Hij plaatst een platformtile. Hij wil een tweede platformtile plaatsen op een bepaalde positie zodat de speler erop kan springen vanaf een andere platformtile. Zolang de positie van de tweede platformtile in het level niet is bevestigd, toont een parabolische stippellijn (jumpline) of de sprong naar de huidige positie van het platform haalbaar is.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
De sprong is niet haalbaar, er zullen geen jumplines zichtbaar zijn. Zo weet het kind dat er geen directe sprong mogelijk is naar de platformtile.
<br><br>Indien er twee mogelijke sprongen zijn vanaf eenzelfde platformtile, wordt de dichtstbijzijnde jumpline getoond.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC3.md)
</details>

<details>

<summary>UC4 Een nieuwe tile toevoegen</summary>

### UC4 Een nieuwe tile toevoegen

<ins>Use case</ins> :   Een nieuwe tile toevoegen
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind wil een eigen tile toevoegen aan het bestaande level met een eigen texture. Hij klikt op de knop om een nieuwe tile toe te voegen. Vervolgens kiest hij het gedrag en de texture van de tile. Die texture kan hij kiezen uit een bestaande lijst, of hij kan er zelf een importeren.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
Het kind heeft niet veel inspiratie, hij kiest uit de ingebouwde alternatieve textures die door de applicatie zijn voorzien.
<br><br>De geïmporteerde file wordt niet herkend. Er wordt een pop-up weergegeven waarin staat dat het importeren mislukt is.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC4.md)
</details>

<details>

<summary>UC5 De achtergrondmuziek of -afbeelding wijzigen</summary>

### UC5 De achtergrondmuziek of -afbeelding wijzigen

<ins>Use case</ins> :   De achtergrondmuziek of -afbeelding wijzigen
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind wil van het huidige level de achtergrondmuziek of -afbeelding wijzigen. Dit kan hij doen via het menu. Er wordt hem dan gevraagd het muziekbestand of de afbeelding te zoeken op zijn apparaat. Deze wordt ingeladen in het level.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
Het kind heeft niet veel inspiratie, hij kiest uit de ingebouwde alternatieve achtergrondmuziek of -afbeeldingen die door de applicatie zijn voorzien.
<br><br>Het gekozen bestand wordt niet herkend. Er wordt een pop-up weergegeven waarin staat dat het importeren is mislukt.
</dd></dl></dd></dl></dd></dl>

</details>

<details>

<summary>UC6 Een bestaande tile wijzigen</summary>

### UC6 Een bestaande tile wijzigen

<ins>Use case</ins> :   Een bestaande tile wijzigen
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind wil een bestaande tile in het huidige level veranderen. Hij activeert een knop om het type van de tile te wijzigen. Hij krijgt vervolgens de mogelijkheid om te kiezen tussen ingebouwde varianten van deze tile of om zelf een texture te importeren. Nadat de verandering van de texture van een tile te zien is in het menu, zullen alle bestaande tiles van dit type in het level de nieuwe texture krijgen.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
Het gekozen bestand wordt niet herkend. Er wordt een pop-up weergegeven waarin staat dat het importeren is mislukt.
<br><br>De tile heeft animaties. Het kind kan kiezen uit varianten, maar kan geen eigen textures importeren.
</dd></dl></dd></dl></dd></dl>

</details>

<details>

<summary>UC7 Een platformlevel opslaan</summary>

### UC7 Een platformlevel opslaan

<ins>Use case</ins> :   Een platformlevel opslaan
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind wil de huidige toestand van zijn level opslaan. Zo kan hij er later verder aan werken. Hij vertrouwt op de functionaliteit 'automatisch opslaan', die het level waaraan wordt gewerkt in de editor elke 10 seconden opslaat.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
Het kind verlaat de editormodus. Het level wordt opgeslagen.
<br><br>Het kind opent de speelmodus vanuit de editormodus. Het level wordt opgeslagen.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC7.md)
</details>

<details>

<summary>UC8 Een platformlevel laden</summary>

### UC8 Een platformlevel laden

<ins>Use case</ins> :   Een platformlevel laden
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind wil een bestaand level openen. Hij navigeert naar het leveloverzicht om zijn level te zoeken en te openen.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
Het kind wil een level van iemand anders inladen. Hij gebruikt de importeerknop in het leveloverzicht om het levelbestand in te laden.
<br><br>Het level heeft een fout en kan niet geïmporteerd worden. Het programma laat onmiddellijk weten dat er iets fout is gelopen.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC8.md)
</details>

<details>

<summary>UC9 Een platformlevel delen</summary>

### UC9 Een platformlevel delen

<ins>Use case</ins> :   Een platformlevel delen
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind gebruikt de exporteerknop om het level te delen met anderen. Er wordt gevraagd of hij het bestand onder een nieuwe naam wil exporteren of niet. Dit bestand deelt hij met anderen via sociale media of een instant messaging-platform naar keuze.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
Er is geen goal in het level. Het kind wordt hier via een pop-up voor gewaarschuwd. Het kind kan dan kiezen of hij het level wil exporteren of niet.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC9.md)
</details>

<details>

<summary>UC10 Een platformlevel spelen</summary>

### UC10 Een platformlevel spelen

<ins>Use case</ins> :   Een platformlevel spelen
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind zit in de editor. Hij heeft een level afgemaakt of heeft een level geïmporteerd. Hij begint het level te spelen. Zijn spelerkarakter start op de beginpositie, die vastgelegd is in het level. Het kind beweegt het spelerkarakter doorheen het level. Het spelerkarakter bereikt het doel en het level eindigt. De editor opent met het huidige level.
</dd></dl></dd></dl></dd></dl>

$\hspace{1cm}$ **"Alternatieve scenario's":**
<dl><dd><dl><dd><dl><dd>
Indien het level is geopend via het leveloverzicht, keert het kind op het einde van het level terug naar het leveloverzicht in plaats van naar de editor.
<br><br>Het level is opgestart vanuit de speelmodus. Het kind haalt het level niet. Hij krijgt kort een verliesscherm te zien waarna het level vanzelf opnieuw begint. Hij probeert opnieuw.
<br><br>Het level is opgestart vanuit de speelmodus. Het kind haalt het level wel. Hij krijgt een winscherm te zien waarna hem wordt gevraagd of hij het level opnieuw wil spelen of terug wil keren naar het leveloverzicht.
<br><br>Het level heeft geen winconditie. Voordat het kind het level begint te spelen, krijgt hij een melding dat er geen winconditie aanwezig is.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC10.md)
</details>

<details>

<summary>UC11 Een nieuw level aanmaken</summary>

### UC11 Een nieuw level aanmaken

<ins>Use case</ins> :   Een nieuw level aanmaken
<br><ins>Actoren</ins> :   Kind (8-13j)
<br><ins>Beschrijving</ins> :
<br>$\hspace{1cm}$ **"Hoofdscenario":**
<dl><dd><dl><dd><dl><dd>
Het kind bevindt zich in het leveloverzicht. Hij drukt op een knop om een nieuw level te maken. Hij voert een naam in  voor dit level. Hij wordt vervolgens naar de editor gebracht en ziet het standaard nieuw level met een eenvoudige, maar haalbare opstelling. Dit level is automatisch opgeslagen op zijn apparaat.
</dd></dl></dd></dl></dd></dl>

[Details](docs/UC11.md)
</details>

 ## Domein model
![Domein_Model_drawio](docs/Images/DomeinModel.png)

## Vereisten (FURPS+)

### Functionality
1. De gebruiker kan een object plaatsen in een level.
2. De gebruiker kan een ander object selecteren dan het huidige geselecteerde object.
1. De gebruiker kan een platform plaatsen in het level waarop gesprongen kan worden.
1. De gebruiker kan een nieuw object toevoegen om in een level te plaatsen. Hij kan dit object zijn eigen texture en gedrag geven.
1. De gebruiker kan de achtergrondmuziek of -afbeelding van een level wijzigen.
1. De gebruiker kan een bestaand object wijzigen in het level.
1. De gebruiker kan een platformlevel maken.
1. De gebruiker kan bij het maken van een nieuw level kiezen uit verschillende thema's die elk een verschillend palet aan tiles binnen handbereik van de gebruiker plaatsen.
1. De gebruiker kan  de startpositie van het spelerkarakter kiezen.
1. De gebruiker kan bepalen op welke manieren het level kan worden gewonnen of verloren.
1. De gebruiker kan een platformlevel opslaan onder een bepaalde naam.
1. De gebruiker kan een platformlevel delen met iemand anders zodat die het kan spelen of bewerken.
1. De gebruiker kan een platformlevel laden dat door hemzelf of iemand anders is gemaakt.
1. De gebruiker kan een platformlevel spelen dat door hemzelf of iemand anders is gemaakt. Hierbij kan hij gebruik maken van toetsenbord of touch controls om zijn karakter te laten bewegen.

### Usability
1. Training time: De software moet intuïtief zijn en makkelijk op te pakken zijn voor kinderen. In principe zou je na het installeren direct moeten kunnen beginnen.
1. Accessibility: Het programma moet geïnstalleerd en gebruikt kunnen worden op Windows, Linux, Mac, Android en iOS.
1. Navigation rules: Om te navigeren in de menu’s en de editor zal een muis gebruikt moeten worden (met de mogelijkheid om het toetsenbord te gebruiken voor sneltoetsen), terwijl voor het spelen van een level het toetsenbord gebruikt zal moeten worden. Bij het gebruik van de applicatie op een mobiel toestel gebruiken we als alternatief touch in combinatie met ghost buttons. 
1. Usability standards: Het programma volgt zo veel mogelijk UI-standaarden die gebruikt worden in andere software of games om de training time te verminderen.

### Reliability
1. Availability: Het programma is altijd lokaal te gebruiken en is niet afhankelijk van een internetverbinding.
1. Accuracy: Het programma biedt functies die makkelijk te begrijpen zijn. Verwarring bij de gebruiker wordt zo veel mogelijk vermeden. De gewenste actie moet met een nauwkeurigheid van 90% kunnen worden uitgevoerd.
1. Recoverability: Er is een autosave die de voortgang van het bewerken van een level periodiek opslaat zodat de voortgang niet verloren gaat als er iets mis gaat. Verder heeft de gebruiker zelf de mogelijkheid om aanpassingen terug te draaien zodat hij fouten ongedaan kan maken.

### Performance
1. Capacity: De gebruiker moet zo veel levels kunnen maken en opslaan als hij of zij wil.
1. Response time: De software moet snel (zeker binnen 500 ms) reageren op acties van de gebruiker zodat deze het uitvoeren van zijn acties als onmiddellijk ervaart.
1. Scalability: De software moet zeker een level met 100.000 objecten kunnen ondersteunen.

### Supportability
1. Configurability: De gebruiker kan het programma aanpassen aan zijn voorkeuren. De gebruiker kan zijn eigen textures, muziek, etc. inlezen en gebruiken in zijn levels.
1. Installability: Het programma moet makkelijk en simpel te installeren zijn. De installer heeft niet meer dan 4 schermen en 8 regels tekst.

### Plus
1. Ontwerp requirements
   1. Meerdere levels kunnen dezelfde naam hebben.
   1. Achtergrondmuziek is maximaal 10 MB groot, zodat deze kan worden gecomprimeerd tot 3 MB.
   1. Geëxporteerde levels zijn maximaal 10 MB groot, zodat ze vrij gedeeld kunnen worden via bv. Discord.
   1. Een achtergrondafbeelding is maximaal 10 MB, zodat deze kan worden gecomprimeerd tot 1 MB.
   1. Een tile houdt rekening met zijn buren en past zijn texture aan hen aan zodat ze samen als één geheel kunnen worden gezien.
1. Implementatie requirements
   1. Het programma wordt geschreven in Java. 
   1. De code en de documentatie worden geschreven in het Engels.
   1. We volgen vooraf vastgelegde standaarden voor het coderen.
1. Interface requirements
   1. De gebruiker kan navigeren door het programma met behulp van pictogrammen.
   1. In zeldzame gevallen (niet meer dan 5) wordt er tekst gebruikt.
   1. De interface is niet complex maar eenvoudig voor een kind om te begrijpen. Hij kan binnen 15 minuten een eigen level gemaakt hebben.
1. Fysieke requirements (hardware)
   1. Het programma kan enerzijds gebruikt worden op een low-end computer ( onder 750 euro) met Windows, Linux of macOS en anderzijds op een tablet of smartphone (niet ouder dan 5 jaar) met iOS of Android.
   1. De schermgrootte voor de editor is minimaal 768px bij 1024px en maximaal 4K. De schermgrootte voor de speelmodus is minimaal 360px bij 740px en maximaal 4K.

## Technologie
Onze applicatie zal volledig gemaakt worden in het libGDX-framework. 
Dit is een cross-platform Lightweight Java Game Library ([LWJGL](https://www.lwjgl.org/)) framework en ondersteunt naast Windows, macOS en Linux ook Android en iOS. 
Uiteraard wordt onze applicatie dus in Java geschreven. 

Aangezien we een cross-platform applicatie gaan creëren lijkt het gepast om Android Studio te gebruiken om het project in te maken. 
Hiervoor biedt  [libGDX](https://libgdx.com/) een setup tool die het framework klaarmaakt, waarbij Android en iOS support inbegrepen zijn.

Verder biedt libGDX veel features die ons snel van start kunnen laten gaan. 
De features waaruit we vooral veel voordeel halen, zijn:
- Muziek streaming & sound-effect support
- Een inbegrepen 2D UI library
- 2D physics met de hulp van de [Box2D](https://libgdx.com/wiki/extensions/physics/box2d) physics library
- High level input interface voor o.a. muis, toetsenbord en touchscreen
- Renderen van de applicatie & de levels

Hiermee hebben we bijna alle features die we nodig hebben om onze applicatie te maken en moeten we verder geen andere technologieën gebruiken.
Toch hebben we andere opties overwogen voordat we tot deze conclusie kwamen:

- C++ leek een degelijke optie als programmeertaal vanwege de hoge snelheden die de taal biedt en vanwege de meerdere libraries die OpenGL & Direct3D ondersteunen.
Hiervoor hadden we twee gelijkaardige libraries gevonden:
    - [Simple DirectMedia Layer (SDL)](https://www.libsdl.org/) is één van deze libraries en wordt veel gebruikt in de game-industrie.
Het biedt low-level toegang tot audio, input en graphic configuratie. 
Alhoewel het een veel gebruikte library is, leek het niet geschikt voor ons project: SDL is geschreven in C waardoor het moeilijker te integreren is tot een OO-structuur. Bovendien vergt onze applicatie veel werk aan UI waardoor de low level-aanpak dit proces drastisch zal vertragen. 

    - [Simple and Fast Multimedia Library (SFML)](https://www.sfml-dev.org/) is een alternatieve library die ongeveer hetzelfde biedt als SDL met een paar verschillen. 
SFML is geschreven in C++ met een OO-aanpak in gedachten, waardoor het makkelijker te gebruiken is. 
Dit is wel een minder bekende library en deze heeft ook minder documentatie. 
Alhoewel dit een voordeligere keuze lijkt, bestaat het probleem van weinig UI-support hier nog steeds.

- Buiten libraries kunnen we ook game engines beschouwen zoals [Unity](https://unity.com/) of [Godot](https://godotengine.org/). 
Beide engines zijn geen slechte keuzes omdat ze specifiek gericht zijn op het maken van games en dus veel features hierrond bieden. 
Maar, aangezien we slechts een klein aantal van deze features gaan gebruiken, lijkt dit een eerder overbodige optie.

- Een oplossing aan de hand van web-based frameworks geeft geen native applicatie, wat belangrijk is, aangezien we de applicatie ook willen laten werken zonder internet.
Iets zoals [Electron](https://www.electronjs.org/) kan dat probleem oplossen, maar aangezien dat werkt op basis van Chromium, zou dat in de hele applicatie zorgen voor overhead.
Dit is dus zeker niet de beste oplossing.

- Java bleef dan al snel over als cross-platform omgeving, maar ook daar zijn er verschillende opties. 
We zouden op basis van OpenGL (met LWJGL) kunnen werken in combinatie met een physics library zoals [Dyn4j](https://dyn4j.org/).
Een volledig framework maken om sprites te renderen in OpenGL zou echter veel te veel werk zijn. Een andere optie zou dan zijn om Swing of [JavaFX](https://openjfx.io/) te gebruiken.
Dat zou werken, maar tegenover libGDX komt er dan nog meer werk bij. Het komt er dus op neer dat libGDX het meeste voor ons voorziet, 
waardoor we kunnen focussen op het belangrijkste binnen ons project.

## Andere bestanden
- [Meetings lijst](docs/Meetings/index.md)
- [Backlog](docs/Backlog/link.md)




