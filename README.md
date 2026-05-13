

https://github.com/user-attachments/assets/04059381-4164-4398-bdc1-32bfe14a4a13

# Lab 18 — ViewModel et LiveData

## Objectif
Comprendre la différence entre une variable d'instance classique (perdue à la rotation)  
et un ViewModel (persistant grâce au ViewModelStore).

---

## Partie 1 — Problème sans ViewModel

**Démonstration vidéo :**  


https://github.com/user-attachments/assets/3ff00fde-8ac1-4131-bf61-30d0ffdc96e2


Dans cette vidéo, j’incrémente le compteur, puis je tourne l’écran.  
On constate que le compteur revient à **0** → les données sont perdues.

---

## Partie 2 — Solution avec ViewModel + LiveData

**Démonstration vidéo :**  


https://github.com/user-attachments/assets/6938b673-3fce-40f1-bfb1-8124a39dd685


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
