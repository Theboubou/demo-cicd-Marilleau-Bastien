## TP 07

### Étapes 4 et 5 — Cache Maven

| Run     | Heure | Durée | Lien du run |
| ------- | ----- | ----- | ----------- |
| prévu   | 11:28 | 1min ?|             |
| 1er run | 11h29 |  24s  |https://github.com/Theboubou/demo-cicd-Marilleau-Bastien/actions/runs/49519020881       |
| 2e run  |11h40  |  22s  |https://github.com/Theboubou/demo-cicd-Marilleau-Bastien/actions/runs/49519020881             |


- **Cache 1er run :** `maven cache is not found`
- **Cache 2eme run :** `Cache hit for: setup-java-Linux-x64-maven-d487742443d557c93d7fb93a80484cbf4450c57ce808688bc68ea41629cddc6f`
- **Diagnostic :** Le 2e run est plus rapide car le cache Maven restauré évite de retélécharger toutes les dépendances du projet depuis Maven Central.


### Étape 7 — Matrice JDK
- **Prédiction :** Seule la branche `build (25)` compilera. Cela est dù au fait qu'on ne connait pas la cible : `--release 25`.
