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


 Partie 2 : 

@Test
  @DisplayName("a breaking change resets minor and patch")
  void next_major_resets_minor_and_patch() {
    Version next = Version.parse("1.4.2").nextMajor();

    assertEquals("2.0.0", next.toString());
  }


 On écrit tout d'abord un nouveau teste avant même d'écrire la méthode. On doit avoir une erreur rouge au lancement du test, c'est bien le cas ici : 

 [INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  3.171 s
[INFO] Finished at: 2026-12-17T10:53:41+01:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project demo-cicd: Compilation failure
[ERROR] /C:/Users/TRUC/Documents/demo-cicd-Marilleau-Bastien/src/test/java/org/sebsy/cicd/VersionTest.java:[46,42] cannot find symbol
[ERROR]   symbol:   method nextMajor()
[ERROR]   location: class org.sebsy.cicd.Version
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException


On ajoute ensuite la méthode dans le version.java, et cette fois le test passe (vert) : 

/** A breaking change: the major moves and both minor and patch go back to zero. */
  public Version nextMajor() {
    return new Version(major + 1, 0, 0);
  }

 Results:
[INFO] 
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  10.615 s
[INFO] Finished at: 2026-12-17T10:55:56+01:00
[INFO] ------------------------------------------------------------------------


On ajoute deux nouveaux tests :

@Test
  @DisplayName("parse accepts 0.0.0")
  void parse_accepts_all_zeros() {
    Version version = Version.parse("0.0.0");

    assertEquals(0, version.major());
    assertEquals(0, version.minor());
    assertEquals(0, version.patch());
  }

  @Test
  @DisplayName("major takes precedence over minor and patch")
  void compare_prioritizes_major_over_minor_and_patch() {
    Version majorBump = Version.parse("2.0.0");
    Version highMinor = Version.parse("1.99.99");

    assertTrue(majorBump.compareTo(highMinor) > 0);


Le build fonctionne : 

[INFO] --- jacoco:0.8.15:report (report) @ demo-cicd ---
[INFO] Loading execution data file C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien\target\jacoco.exec
[INFO] Analyzed bundle 'demo-cicd' with 2 classes
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  8.588 s
[INFO] Finished at: 2026-12-17T10:59:53+01:00
[INFO] ------------------------------------------------------------------------


Partie 3 : 

On modifie le POM;XML POUR activer le seuill Jacocode 80%

- **Prédiction :** Je pense que le build ne passera probablement pas les 80 % car aucun test n'appelle `nextPatch()`, et les cas d'erreur nombres négatifs et `NumberFormatException` ne sont pas testés non plus.



