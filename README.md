# Lab 18 — ViewModel et LiveData

## Objectif
Comprendre la différence entre une variable d'instance classique (perdue à la rotation)  
et un ViewModel (persistant grâce au ViewModelStore).

---

## Partie 1 — Problème sans ViewModel

**Démonstration vidéo :**  
<video src="video-demo1.mp4" controls width="500"></video>

Dans cette vidéo, j’incrémente le compteur, puis je tourne l’écran.  
On constate que le compteur revient à **0** → les données sont perdues.

---

## Partie 2 — Solution avec ViewModel + LiveData

**Démonstration vidéo :**  
<video src="video-demo2.mp4" controls width="500"></video>

Même scénario : incrémentations, puis rotation de l’écran.  
Cette fois, le compteur **conserve sa valeur** grâce au ViewModel.  
LiveData met à jour l’interface automatiquement.

---

## Bonus — postValue depuis un thread

**Capture d’écran finale :**  
![Interface avec 4 boutons](capture.jpg)

L’application présente désormais **4 boutons** :  
- `Incrémenter` (setValue)  
- `Incrémenter depuis un thread` (postValue)  
- `Reset`  
- `Afficher valeur`

postValue() est thread‑safe, contrairement à setValue() qui doit être appelé sur le thread principal.

---

## Test de persistance
15 incréments → rotation → données intactes (visible dans les vidéos).
