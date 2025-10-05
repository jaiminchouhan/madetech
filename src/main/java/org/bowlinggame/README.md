# BowlingGame

A simple Java utility to calculate the total score of a bowling game based on a string representation of rolls played so
far.

## Features

* Calculates the total score for a bowling game.
* Supports standard bowling notation:

    * `X` for strikes
    * `/` for spares
    * Numeric characters for normal rolls
* Prints the total score to the console.

## Usage

```java
BowlingGame bowlingGame = new BowlingGame();
String scoreString = "X 4/ 4/ 32";
bowlingGame.

calculateScore(scoreString);
```

## Input Format

* Rolls for each frame are separated by a space.
* Example: `X 4/ 4/ 32`

## Possible Improvements

* Error handling for invalid input strings.
* Handle a 10-frame game including the bonus rolls on the last frame.
* Log the score after each frame.

## Reference

* [Made Tech Bowling Kata](https://learn.madetech.com/technology/katas/bowling/)
 