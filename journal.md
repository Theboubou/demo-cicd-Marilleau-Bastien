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

![On voit bien que le run a échoué](image.png)![IDEM](image-1.png)![](image-2.png)
On voit que le build 25 à réussi et que le 21 a échoué, c'est cohérent par rapport aux modifications qu'on a faite dans le ci.yml dans le dernier commit.

erreur indiqué dans github : [ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project demo-cicd: Fatal error compiling: error: release version 25 not supported -> [Help 1]

On refait la même chose pour le build 21 et on voit que les deux build fonctionnent grâce à la rétrocompatibilité  : 
![alt text](image-3.png)


### Étape 9 (partie 4) — upload du fichier et test local


Ouverture de l'app en local :
![alt text](image-4.png)

### Étape 10 — Upload sans fichier
- **Prédiction :** Le job restera vert et aucun artifact ne sera généré.
Après retrait de la ligne if not found, on voit que le build passe malgré un path incorrect.

![alt text](image-5.png)

en revanche on a bien la ligne d'avertissement 
 Warning: No files were found with the provided path: camarcherapas/demo-cicd-*.jar. No artifacts will be uploaded.


 ### TP8

 Partie 1 : 

 exemple d'analyse d'un test AAA.

 Par exemple, pour le test parse_reads_the_three_numbers(),
 le Arrange correspond à la chaine "1.4.2",
 le Act au Version.parse("1.4.2"),
 et le assert à assertEquals(...)

