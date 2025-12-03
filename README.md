# Kepler-452b Expedition: Algorithm Analysis Project 🚀

## Project Description
This project is part of the BBM204 Software Laboratory II course. It involves solving two distinct algorithmic problems within a sci-fi scenario using **Java**.

## 1. Finding Diamond in Search of Gold (Dynamic Programming)
* **Goal:** Maximize the number of scrolls unlocked within a limited time (oxygen).
* **Algorithm:** Dynamic Programming (Knapsack-style approach).
* **Mechanism:** Decisions are made at each minute to either "Generate Knowledge" or "Open Safe" based on the accumulated knowledge and safe complexity.

## 2. Gathering the Artifacts (Greedy Algorithm)
* **Goal:** Minimize the number of spaceships required to transport discovered artifacts.
* **Algorithm:** Greedy Approach.
* **Mechanism:** Artifacts are sorted by weight (descending) and placed into spaceships (capacity: 100 units) using a "First Fit" strategy to minimize resources.

## How to Run
```bash
javac *.java -d .
java Main SafesDiscovered.dat ArtifactsFound.dat
