# JUnit Tests - Calculator & BankTransfer

## Struktura projektu

```
JUnit/
├── src/
│   ├── main/java/com/
│   │   ├── calculator/
│   │   │   └── Calculator.java
│   │   └── bank/
│   │       └── BankTransfer.java
│   └── test/java/com/
│       ├── calculator/
│       │   └── CalculatorTest.java
│       └── bank/
│           └── BankTransferTest.java
├── lib/
│   ├── junit-jupiter-api-5.9.3.jar
│   ├── junit-jupiter-engine-5.9.3.jar
│   ├── junit-platform-engine-1.9.3.jar
│   ├── junit-platform-commons-1.9.3.jar
│   ├── junit-platform-console-standalone-1.9.3.jar
│   └── opentest4j-1.2.0.jar
├── download-libs.bat
├── run-tests.bat
├── pom.xml
└── README.md
```

## Zadanie 1: Calculator

Kalkulator z historią operacji:
- sum() - dodawanie
- subtract() - odejmowanie
- multiply() - mnożenie
- divide() - dzielenie (z obsługą dzielenia przez zero)
- displayHistory() - wyświetlanie historii
- clearHistory() - czyszczenie historii

### Testy (9):
- testSum, testSubtract, testMultiply, testDivide
- testDivideByZero
- testHistory, testEmptyHistory, testClearHistory
- testMultipleOperations

## Zadanie 2: BankTransfer

Przelew bankowy z serializacją:
- Walidacja numerów kont (26 cyfr, format PL)
- Zapis do pliku (serializacja)
- Odczyt z pliku
- Automatyczna data i godzina
- Nazwa pliku: Nazwisko_YYYY-MM-DD_HH-mm-ss.dat

### Testy (9):
- testConstructor
- testValidAccountNumbers
- testInvalidSourceAccount, testInvalidTargetAccount
- testNegativeAmount, testZeroAmount
- testToString
- testFileCreationAndReading
- testDisplayNonExistentFile

## Uruchomienie

### Opcja 1: Skrypt BAT (najłatwiejsze)
```bash
run-tests.bat
```

### Opcja 2: Maven
```bash
mvn test
```

### Opcja 3: Ręcznie
```bash
javac -d bin src/main/java/com/*/*.java
javac -cp "lib/*;bin" -d bin src/test/java/com/*/*.java
java -jar lib/junit-platform-console-standalone-1.9.3.jar --class-path bin --scan-class-path
```

## Wymagania

- Java 11+
- Biblioteki JUnit 5.9.3 (w katalogu lib/)
