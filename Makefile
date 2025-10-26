### VARIABLES ###

# Commande pour la compilation Java
JC = javac
JCFLAGS = -encoding UTF-8 -implicit:none

# Commande pour l'exécution Java
JVM = java
JVMFLAGS = 

# Répertoire source
SRCDIR = src
SRC_PKG = fr/iutfbleau/sae31

# Répertoire de compilation
BUILDDIR = build

# Package principal
PACKAGE = fr.iutfbleau.sae31

# Chemin du JAR MariaDB
MARIADB_JAR = /home/kouami/Documents/CoursDev/DevJava/SAE31_2025/Sae_test/mariadb-java-client-3.5.6.jar

# Répertoire de la doc
DOCDIR = doc

### REGLES ESSENTIELLES ###

# Créer le répertoire de compilation
${BUILDDIR}:
	@mkdir -p ${BUILDDIR}

# Compiler toutes les classes du package
classes: ${BUILDDIR}
	${JC} ${JCFLAGS} -cp "${MARIADB_JAR}" -d ${BUILDDIR} ${SRCDIR}/${SRC_PKG}/*.java

# Générer la Javadoc
javadoc:
	javadoc -d ${DOCDIR} -sourcepath ${SRCDIR} ${PACKAGE}

# Exécuter l'application
run: classes
	${JVM} -cp "${BUILDDIR}:${MARIADB_JAR}" ${PACKAGE}.Main

# Créer un JAR exécutable
jar: classes
	jar cvfe Papillon.jar ${PACKAGE}.Main -C ${BUILDDIR} .

# Exécuter le JAR
run-jar: jar
	${JVM} -cp Papillon.jar:${MARIADB_JAR} ${PACKAGE}.Main

# Nettoyer les fichiers compilés
clean:
	-rm -rf ${BUILDDIR}

# Nettoyer tout y compris le JAR
mrproper: clean
	-rm -f Papillon.jar

### BUTS FACTICES ###
.PHONY: classes javadoc run jar run-jar clean mrproper
### FIN DU MAKEFILE ###