package com.example.fitnesstracker.task;

import android.os.AsyncTask;

import com.example.fitnesstracker.util.FitnessCalculator;

public class CaloriesAsyncTask extends AsyncTask<Integer, Void, Result> {

    public interface Listener {

        void onCalculated(Result result);
    }

    private final Listener listener;

    public CaloriesAsyncTask(Listener listener) {
        this.listener = listener;
    }

    @Override
    protected Result doInBackground(Integer... values) {
        int steps = values != null && values.length > 0 ? values[0] : 0;
        return new Result(
                FitnessCalculator.calculateCalories(steps),
                FitnessCalculator.calculatePoints(steps)
        );
    }

    @Override
    protected void onPostExecute(Result result) {
        if (listener != null) {
            listener.onCalculated(result);
        }
    }

    public static class Result {

        private final double calories;
        private final int points;

        public Result(double calories, int points) {
            this.calories = calories;
            this.points = points;
        }

        public double getCalories() {
            return calories;
        }

        public int getPoints() {
            return points;
        }
    }
}
