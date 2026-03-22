

# MARS GRID - Sistem de Management Energetic pentru o Colonie pe Marte
Realizat de: Patras Ionut-Marcelin

Proiectul simuleaza Mars Grid, o retea energetica autonoma formata din producatori, 
consumatori si baterii. Obiectivul este balansarea energiei la fiecare pas de simulare 
(tick), aplicand concepte POO precum: incapsulare, abstractizare, mostenire si polimorfism.

### Ierarhia de clase:

Sistemul se bazeaza pe clasa abstracta ComponentaRetea (id, statusOperational), extinsa 
de trei categorii principale:

A. ProducatorEnergie (Abstract) Defineste metoda abstracta calculeazaProductie(). Clasele 
derivate (PanouSolar, TurbinaEoliana, ReactorNuclear) implementeaza aceasta metoda polimorfic.

B. ConsumatorEnergie (Abstract) Gestioneaza cererea si prioritatea (1-Critica, 
2-Normala, 3-Scazuta). Subclasele isi seteaza prioritatea automat. Consumatorii 
cu Prioritate 1 nu sunt decuplati niciodata.

C. Baterie Gestioneaza stocarea tampon prin metodele incarca() si descarca(), 
intervenind direct in ecuatia de balansare.

Logica Centrala (GridController):

Clasa GridController gestioneaza listele de componente si orchestreaza simularea in metoda 
simuleazaTick():


Balansare (Delta):

Surplus: Energia extra incarca bateriile.

Deficit: Se descarca bateriile. Daca nu ajunge, se activeaza Triage-ul.

Triage: Consumatorii sunt decuplati in ordinea prioritatii (3, apoi 2).

Blackout: Daca deficitul persista, sistemul intra in avarie totala si opreste simularea.

Functionalitate Blackout Guard: Orice comanda de modificare a structurii retelei este blocata 
automat daca sistemul este in Blackout.


### Interactiunea Cu Utilizatorul:

Clasa App implementeaza o bucla principala care:

Parseaza comenzile numerice (0-7).

Valideaza tipurile de date (ex: previne erorile daca se introduce text in loc de numar).

Apeleaza metodele din GridController si afiseaza rezultatele, separand complet logica 
de procesare de cea de afisare.

### BONUS: Cazuri limita tratate/care pot fi tratate

A. Aplicatia a fost extinsa pentru a trata logic factorii de mediu dincolo de limitele 
fizice (ex: vant negativ). Spre excemplu comanda: "3 -1 0" v-a returna "EROARE: Factor 
soare negativ" si simularea tick ului nu se v-a mai intampla.

B. Stabilitate la Inactivitate (Grid Gol): A fost tratat scenariul rularii comenzii "next_tick" 
pe o retea complet goala (fara producatori/consumatori). Exemplu: comanda "3 1 1" pe un grid gol 
v-a rezulta linia: "EROARE: Gridul este gol, adauga producatori si/sau consumatori.".

C. In scenariul in care mai multi consumatori au aceeasi prioritate (ex: 3 laboratoare
cu Prioritate 2), testele standard permit decuplarea aleatorie. Am putea implementa 
o sortare secundara implicita (probabil bazata pe id, sau ordinea declarari consumatorilor) 
pentru a garanta ca rularea aceluiasi scenariu produce mereu aceleasi rezultate.


