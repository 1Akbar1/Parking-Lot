# ParkingLot

A simple parking lot management project implemented in Java.

## Overview
This project models parking lot operations: vehicles, spots, floors, gates, tickets, billing, and services to allocate spots and calculate bills.

## Design Patterns Used
- Strategy Pattern
  - Used for spot allocation and bill calculation. See src/service/strategy/spotAllocationStrategy and src/service/strategy/billGenerationStrategy.
- Factory Pattern
  - Factories create concrete strategy instances: SpotAllocationStrategyFactory and BillCalculationStrategyFactory.
- Repository Pattern
  - Repositories (e.g., ParkingLotRepository, ParkingSpotRepository) abstract data access and persistence concerns.
- Service Layer
  - Business logic is encapsulated in service classes (e.g., ParkingLotService, InitialisationService).
- Controller / MVC
  - ParkingController provides an entry point for operations, separating concerns between models and services.

## Project Structure
- src/model: domain models (Vehicle, Ticket, ParkingSpot, ParkingLot, etc.)
- src/repository: repository interfaces and implementations
- src/service: business logic and strategy implementations
- src/controller: controllers that orchestrate requests

## Build & Run
No build system detected. Options:
- Import the project into IntelliJ IDEA and run `src.Main`.
- Or compile manually (Windows):
  1. Create a `bin` folder.
  2. Compile: `javac -d bin $(Get-ChildItem -Recurse -Filter "*.java" | ForEach-Object { $_.FullName })` (run from PowerShell in project root).
  3. Run: `java -cp bin Main`

## Adding a remote and pushing
To push to GitHub after creating a remote repository:
1. `git remote add origin https://github.com/USERNAME/REPO.git`
2. `git branch -M main`
3. `git push -u origin main`

(If you want, provide a GitHub token and repo name and I can create the remote and push for you.)

---

Generated README — lists detected design patterns and structure.
