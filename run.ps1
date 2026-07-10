# Java OOP & Problem Solving Runner Script for Mohamed
# Run this script using: .\run.ps1

$JDK_BIN = "C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin"
$JAVAC = Join-Path $JDK_BIN "javac.exe"
$JAVA = Join-Path $JDK_BIN "java.exe"

if (-not (Test-Path $JAVAC)) {
    Write-Error "JDK compiler not found at expected path: $JAVAC"
    exit 1
}

function Show-Menu {
    Clear-Host
    Write-Host "==========================================================" -ForegroundColor Cyan
    Write-Host "   Java OOP & Problem Solving Study Repository - Runner" -ForegroundColor Cyan
    Write-Host "==========================================================" -ForegroundColor Cyan
    Write-Host "Please select what you would like to run:"
    Write-Host ""
    Write-Host "--- OOP Concept Demos ---" -ForegroundColor Yellow
    Write-Host " 1) Abstraction - Interface Demo (WebDriver Simulation)"
    Write-Host " 2) Abstraction - Abstract Class Demo (UI Component Simulation)"
    Write-Host " 3) Inheritance - BaseTest & LoginTest Demo"
    Write-Host " 4) Polymorphism - Overloading & Overriding Demo"
    Write-Host " 5) Encapsulation - LoginPage POM Demo"
    Write-Host ""
    Write-Host "--- Coding Exercises (Your Implementations) ---" -ForegroundColor Yellow
    Write-Host " 6) String Exercises (Reverse String, Palindrome, Anagram)"
    Write-Host " 7) Array Exercises (Duplicates, Max/Min, Two Sum)"
    Write-Host " 8) Logic Exercises (FizzBuzz, Fibonacci)"
    Write-Host ""
    Write-Host "--- Solutions (To Study & Compare) ---" -ForegroundColor Yellow
    Write-Host " 9) String Solutions"
    Write-Host "10) Array Solutions"
    Write-Host "11) Logic Solutions"
    Write-Host ""
    Write-Host " Q) Exit Runner"
    Write-Host "==========================================================" -ForegroundColor Cyan
}

do {
    Show-Menu
    $choice = Read-Host "Enter your selection (1-11 or Q)"
    Write-Host ""

    switch ($choice) {
        "1" {
            Write-Host "Compiling and running Abstraction (Interface)..." -ForegroundColor Green
            & $JAVAC oop/abstraction/interface_demo/*.java
            & $JAVA oop.abstraction.interface_demo.AbstractionInterfaceDemo
        }
        "2" {
            Write-Host "Compiling and running Abstraction (Abstract Class)..." -ForegroundColor Green
            & $JAVAC oop/abstraction/abstract_class/*.java
            & $JAVA oop.abstraction.abstract_class.AbstractionAbstractClassDemo
        }
        "3" {
            Write-Host "Compiling and running Inheritance..." -ForegroundColor Green
            & $JAVAC oop/inheritance/*.java
            & $JAVA oop.inheritance.InheritanceDemo
        }
        "4" {
            Write-Host "Compiling and running Polymorphism..." -ForegroundColor Green
            & $JAVAC oop/polymorphism/overload/*.java oop/polymorphism/override/*.java
            & $JAVA oop.polymorphism.override.PolymorphismDemo
        }
        "5" {
            Write-Host "Compiling and running Encapsulation..." -ForegroundColor Green
            & $JAVAC oop/encapsulation/*.java
            & $JAVA oop.encapsulation.EncapsulationDemo
        }
        "6" {
            Write-Host "Compiling and running String Exercises..." -ForegroundColor Green
            & $JAVAC problem_solving/strings/StringExercises.java
            & $JAVA problem_solving.strings.StringExercises
        }
        "7" {
            Write-Host "Compiling and running Array Exercises..." -ForegroundColor Green
            & $JAVAC problem_solving/arrays/ArrayExercises.java
            & $JAVA problem_solving.arrays.ArrayExercises
        }
        "8" {
            Write-Host "Compiling and running Logic Exercises..." -ForegroundColor Green
            & $JAVAC problem_solving/logic/LogicExercises.java
            & $JAVA problem_solving.logic.LogicExercises
        }
        "9" {
            Write-Host "Running String Solutions..." -ForegroundColor Green
            & $JAVAC problem_solving/strings/StringExercisesSolution.java
            & $JAVA problem_solving.strings.StringExercisesSolution
        }
        "10" {
            Write-Host "Running Array Solutions..." -ForegroundColor Green
            & $JAVAC problem_solving/arrays/ArrayExercisesSolution.java
            & $JAVA problem_solving.arrays.ArrayExercisesSolution
        }
        "11" {
            Write-Host "Running Logic Solutions..." -ForegroundColor Green
            & $JAVAC problem_solving/logic/LogicExercisesSolution.java
            & $JAVA problem_solving.logic.LogicExercisesSolution
        }
        "q" {
            Write-Host "Exiting. Happy studying!" -ForegroundColor Cyan
            break
        }
        "Q" {
            Write-Host "Exiting. Happy studying!" -ForegroundColor Cyan
            break
        }
        default {
            Write-Host "Invalid choice. Please try again." -ForegroundColor Red
        }
    }

    if ($choice -ne "q" -and $choice -ne "Q") {
        Write-Host ""
        Read-Host "Press Enter to return to the menu..."
    }
} while ($choice -ne "q" -and $choice -ne "Q")
