rm whorchestrator/*.class
javac -cp "lib/json-simple-4.0.1.jar:." whorchestrator/*.java
java -cp "lib/json-simple-4.0.1.jar:." whorchestrator.WarehouseOrchestrator
