package org.bowlinggame;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BowlingGameTest {

    private final BowlingGame bowlingGame = new BowlingGame();

    @Test
    public void calculateScoreCorrectlyCalculatesScoreGameWithNoStrikesOrSpares() {

        final String scoreString = "34 43 27";

        final int result = bowlingGame.calculateScore(scoreString);

        assertEquals(23, result);
    }

    @Test
    public void calculateScoreCorrectlyCalculatesScoreForGameWithStrikesAndSpares() {

        final String scoreString = "X 4/ 4/ 32";

        final int result = bowlingGame.calculateScore(scoreString);

        assertEquals(52, result);
    }

    @Test
    public void calculateScoreCorrectlyCalculatesScoreWhenThreeConsecutiveStrikes() {

        final String scoreString = "X X X";

        final int result = bowlingGame.calculateScore(scoreString);

        assertEquals(60, result);
    }

    @Test
    public void calculateScoreCorrectlyCalculatesPerfectGame() {

        final String scoreString = "X X X X X X X X X X";

        final int result = bowlingGame.calculateScore(scoreString);

        assertEquals(270, result);
    }

    @Test
    public void calculateScoreCorrectlyReturnsZeroIfNoFramesPlayed() {

        final String scoreString = "";

        final int result = bowlingGame.calculateScore(scoreString);

        assertEquals(0, result);
    }
}