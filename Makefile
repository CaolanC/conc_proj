run: build
	java -cp "lib/json-simple-4.0.1.jar:." whorchestrator.WarehouseOrchestrator

build:
	javac -cp "lib/json-simple-4.0.1.jar:." whorchestrator/*.java

clean:
	rm whorchestrator/*.class
