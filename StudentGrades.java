public class StudentGrades {
    public double calculateAverage(int[] scoreArrSplit) {
        //If the scores array is null.
        if (scoreArrSplit == null) {
            throw new IllegalArgumentException("ScoreArr is null");
        }

        //If the scores array is empty.
        if (scoreArrSplit.length == 0) {
            throw new IllegalArgumentException("ScoreArr is empty");
        }

        //Calculate the average
        int sum = 0;
        //If any score in the array is less than 0 or greater than 100.
        for (int i = 0; i < scoreArrSplit.length; i++) {
            if (scoreArrSplit[i] < 0 || scoreArrSplit[i] > 100) {
                throw new IllegalArgumentException("Invalid score is " + scoreArrSplit[i] +
                        " (Either score is less than 0 or greater than 100).");
            } else {
                sum = sum + scoreArrSplit[i];
            }
        }

        return (double) sum /scoreArrSplit.length;
    }

}
