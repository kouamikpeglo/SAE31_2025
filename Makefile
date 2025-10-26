### VARIABLES ###
JC = javac
JFLAGS = -encoding UTF-8 -implicit:none
JVM = java

SRCDIR = src
OUTDIR = build
DOCDIR = doc
LIBDIR = lib
JAR = Papillon.jar
MAIN = fr.iutfbleau.sae31.Main
DRIVER = $(LIBDIR)/mariadb-client.jar

# Tous les fichiers sources Java du projet
SRC = $(shell find $(SRCDIR)/fr/iutfbleau/sae31 -type f -name "*.java")

### REGLES PRINCIPALES ###

# Compilation de tout le projet
all: $(OUTDIR)
	@echo "Compilation du projet..."
	$(JC) $(JFLAGS) -d $(OUTDIR) -cp "$(OUTDIR):$(DRIVER)" $(SRC)
	@echo "Compilation terminée."

# Créer le répertoire de sortie si nécessaire
$(OUTDIR):
	mkdir -p $(OUTDIR)

# Exécution de l'application directement depuis le build
run: all
	$(JVM) -cp "$(OUTDIR):$(DRIVER)" $(MAIN)

# Création d'un JAR exécutable
jar: all
	@echo "Création du JAR..."
	@echo "Manifest-Version: 1.0" > MANIFEST.MF
	@echo "Class-Path: $(DRIVER)" >> MANIFEST.MF
	@echo "Main-Class: $(MAIN)" >> MANIFEST.MF
	jar cfm $(JAR) MANIFEST.MF -C $(OUTDIR) .
	@rm MANIFEST.MF
	@echo "JAR créé avec succès : $(JAR)"

# Exécution directement depuis le JAR
run-jar: jar
	$(JVM) -cp "$(JAR):$(DRIVER)" $(MAIN)

# Nettoyage complet (supprime build, doc et jar)
clean:
	rm -rf $(OUTDIR) $(DOCDIR) $(JAR)

# Nettoyage complet + dossier tmp
clean-all:
	rm -rf $(OUTDIR) $(DOCDIR) $(JAR) tmp/*

# Génération de la documentation Javadoc
javadoc: all
	mkdir -p $(DOCDIR)
	javadoc -encoding UTF-8 -d $(DOCDIR) -cp "$(OUTDIR):$(DRIVER)" -sourcepath $(SRCDIR) fr.iutfbleau.sae31
	@echo "Documentation générée dans $(DOCDIR)."

### BUTS FACTICES ###
.PHONY: all run jar run-jar clean clean-all doc
### FIN DU MAKEFILE ###