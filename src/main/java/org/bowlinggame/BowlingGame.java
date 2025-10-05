package org.bowlinggame;

public class BowlingGame {

    public static void main(final String[] args) {

        BowlingGame bowlingGame = new BowlingGame();

        final String scoreString = "X 4/ 4/ 32";

        bowlingGame.calculateScore(scoreString);
    }

    /**
     * Calculates the total bowling score based on the provided score string.
     *
     * @param scoreString the string representing the sequence of rolls so far
     * @return an integer for the total score
     */
    public int calculateScore(final String scoreString) {

        final String[] individualScores = scoreString.split(" ");

        int totalScore = 0;

        // Loop through each frame
        for (int i = 0; i < individualScores.length; i++) {
            // Loop through every roll in each frame
            for (int j = 0; j < individualScores[i].toCharArray().length; j++) {
                if (individualScores[i].toCharArray()[j] == 'X') {
                    totalScore = handleStrike(totalScore, i, individualScores);
                } else if (individualScores[i].toCharArray()[j] == '/') {
                    totalScore = handleSpare(totalScore, i, individualScores, j);
                } else {
                    totalScore += Character.getNumericValue(individualScores[i].toCharArray()[j]);
                }
            }
        }
        System.out.println(totalScore);
        return totalScore;
    }

    private static int handleSpare(int totalScore, int i, String[] individualScores, int j) {
        totalScore += 10;
        if (i + 1 < individualScores.length) {
            //Add the score from the next roll, but subtract the points added from the first roll of the spare
            totalScore += Character.getNumericValue(individualScores[i + 1].toCharArray()[0]);
            totalScore -= Character.getNumericValue(individualScores[i].toCharArray()[j - 1]);
        }
        return totalScore;
    }

    private static int handleStrike(int totalScore, int i, String[] individualScores) {
        totalScore += 10;

        // Check if not the last frame
        if (i + 1 < individualScores.length) {
            char[] nextFrame = individualScores[i + 1].toCharArray();

            // If next frame is a strike
            if (nextFrame[0] == 'X') {
                totalScore += 10;

                // Second bonus roll
                if (i + 2 < individualScores.length) {
                    char[] frameAfterNext = individualScores[i + 2].toCharArray();
                    totalScore += (frameAfterNext[0] == 'X' ? 10 : Character.getNumericValue(frameAfterNext[0]));
                } else if (nextFrame.length > 1) {
                    totalScore += Character.getNumericValue(nextFrame[1]);
                }
            }
            // If next frame is a spare
            else if (nextFrame.length > 1 && nextFrame[1] == '/') {
                totalScore += 10;
            }
            // Normal two-roll frame
            else {
                totalScore += Character.getNumericValue(nextFrame[0]);
                totalScore += Character.getNumericValue(nextFrame[1]);
            }
        }
        return totalScore;
    }
}