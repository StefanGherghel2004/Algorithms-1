#### STUDENT -  Gherghel Stefan-Ciprian 323CA

## TEMA 1 - Proiectarea Algoritmilor

Pentru implementarea problemelor in **Java** am folosit **scheletul**
problemelor de la **laborator**, modificand minimal gestionarea input-ului
diferit al fiecarei probleme in parte.

#### FERIBOT

Problema **Feribot** a fost destul de **greu de gandit initial** din cauza
conceptului de **minimizare** a unei **greutati maxime** transportate de
feriboturi. Dupa cateva incercari esuate "pur greedy" (in stilul de a repartiza
feriboturilor intai masini mai usoare, nefiind atent la **pastrarea ordinii
mentionata in enunt**) am reusit sa "vad" **cautarea binara**.

In cadrul unei iteratii din while calculam **mijlocul** intervalului care
**va reprezenta** pentru iteratia curenta **capacitatea maxima** pe care o poate
transporta un feribot. Iteram prin greutatile masinilor si actualizam greutatea
tranportata de feribotul curent, incrementand numarul de feriboturi daca
capacitatea este depasita. Daca **am reusit sa transportam toate masinile cu cel
mult K feriboturi** putem sa cautam o solutie **mai restrictiva in partea
stanga** (o capacitate maxima a feriboturilor mai mica), **actualizand
rezultatul** curent cu mijlocul intervalului. Altfel cautam in partea din
dreapta.

Din punct de vedere **spatial** problema foloseste un **spatiu O(N)**, respectiv
**vectorul** ce stocheaza greutatile celor N masini.

Din punct de vedere **temporal** solutia are o complexitate de **O(Nlog(sum))**
(facem cautare binara de la maxWeight la sum iar la fiecare iteratie din while
facem o parcurgere prin cele N masini).

#### WALSH

Problema **Walsh** a fost destul de **intuitiv** de rezolvat deoarece prin
enuntul ei este evidenta **natura recursiva si abordarea Divide et Impera**.
Implementarea consta intr-o functie recursiva care calculeaza **pozitia
relativa** a unui element din matricea N x N in **cadranul corespunzator**
(daca elementul se afla in **cadranul din dreapta jos** atunci **valoarea**
returnata de apelul recursiv este **negata** precum in algoritmul de generare al
matricei Walsh). **Cazul de baza** al recurentei este reprezentat de **matricea
Walsh initiala, respectiv elementul 0**. **Indexarea de la 1** a necesitat o
verificare in plus in functia de calculare a coordonatei relative. Am folosit
**clasa Pair** doar pentru a stoca input-ul de perechi intr-un singur
vector.

Din **punct de vedere spatial** este o solutie cu un spatiu **( O(N) )
(nu stocheaza vreo matrice**, implementarea bazandu-se pe **relatiile
matematice** ce stau la baza constructiei matricei Walsh). Complexitatea este
generata de cele N "interogari" ale caror rezultate sunt stocate in
**vectorul result.**.

Din punct de vedere **temporal** solutia are o complexitate **O(Klog(N))**,
unde K este numarul de elemente din matricea Walsh pentru care vrem
sa determinam valoarea iar N este ordinul matricei Walsh (determinarea valorii
se face in timp logaritmic deoarece injumatatim ordinul matricei pana acesta
este egal cu 1).

#### BADGPT

Primul **impediment** intampinat pentru mine in rezolvarea problemei Badgpt
(dupa ce am descoperit **regula numerelor** ce trebuie inmultite repetat,
respectiv numerele din **sirul lui Fibonacci**) a fost gestionarea initiala a
input-ului (voiam sa preiau doar ce ma interesa, respectiv doar literele u si
n urmate de numarul de aparitii). Dupa ce am incercat cateva variante cu metode
din **clasa Scanner care nu mi se pareau deloc elegante sau eficiente** am gasit
o postare pe StackOverFlow care mi-a dat ideea de utilizare a **claselor Pattern
si Matcher.**

Prima incercare de abordare a problemei a fost sa implementez **solutia
DP bottom-up prezentata la curs**, respectiv utilizarea relatiei de recurenta
intr-un vector. Aceasta solutie trecea ca timp pentru primele 10 teste dar dupa
picau (alocam un numar "long" de elemente intr-un vector). Apoi am trecut la
**solutia cu matricea** la care simteam ca e necesar sa fac **exponentierea
logaritmica** pentru a trece testele (deoarece a fost **prezentata de asemenea
la curs).** Nu a fost necesar sa mai fac vreun fel de memoizare pentru eficienta
in plus. O alta problema intampinata a fost ca faceam **(number % mod)** cand
pasam ca argument functiei powMatrix. Pentru a evita **apelurile recursive
redundante** (care cresc semnificativ timpul de executie al programului) am
utilizat aceasta abordare in functia powMatrix:

````java
// good
	int[][] halfPowMat = powMatrix(matrix, n / 2);
	int[][] mulHalfPow = matMul(halfPowMat, halfPowMat);

	if (n % 2 == 0) {
		return mulHalfPow;
	}

	return matMul(mulHalfPow, matrix);
````
````java
// bad
	if (n % 2 == 0) {
	    return matMul(powMatrix(matrix, n / 2), powMatrix(matrix, n / 2));
	}

	return matMul(matMul(powMatrix(matrix, n / 2), powMatrix(matrix, n / 2)), matrix);
````
Fara aceasta imbunatatire testele mari nu treceau.

Din punct de vedere al complexitatii **spatiale** solutia foloseste un
spatiu **O(log(K))**, unde **K este numarul maxim de aparitii ale unuia dintre
caracterele u sau n** (spatiu reprezentat de stiva apelurilor recursive).

Din punct de vedere **temporal solutia este O(NlogK)**, unde N este **numarul de
match-uri** din string-ul dat iar K este cel de mai sus.
