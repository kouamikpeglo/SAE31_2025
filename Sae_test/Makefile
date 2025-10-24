SRC_DIR = src
BUILD_DIR = build

JAR_NAME = Papillon.jar

MAIN_CLASS = fr.iutfbleau.sae31.PapillonFrame

MARIADB_JAR = /export/documents/mariadb-client.jar

SOURCES = $(shell find $(SRC_DIR) -name "*.java")

all: compile

compile:
	mkdir -p $(BUILD_DIR)
	javac -d $(BUILD_DIR) -cp $(MARIADB_JAR) $(SOURCES)

jar: compile
	jar cvfe $(JAR_NAME) $(MAIN_CLASS) -C $(BUILD_DIR) .

run: compile
	java -cp "$(MARIADB_JAR):$(BUILD_DIR)" $(MAIN_CLASS)

clean:
	rm -rf $(BUILD_DIR) $(JAR_NAME)

rebuild: clean all
