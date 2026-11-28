package ulb.models.forms.programs;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * The ExerciseInProgram class represents an exercise in a program.
 * It contains the ID of the exercise, the pause time, a type-specific parameter, the number of series, and the type of exercise.
 */
public class ExerciseInProgram {
    private String exerciseId;
    private int pauseTime = 0;
    private int typeSpecificParameter = 0;
    private int series = 0;

    /**
     * Default constructor for ExerciseInProgram. It is used by Jackson.
     */
    public ExerciseInProgram() {
    }

    /**
     * Constructs an ExerciseInProgram with the specified parameters.
     *
     * @param exerciseId        The ID of the exercise.
     * @param pauseTime         The pause time.
     * @param specificParameter The type-specific parameter.
     * @param series            The number of series.
     */
    @JsonIgnore
    public ExerciseInProgram(String exerciseId, int pauseTime, int specificParameter, int series) {
        this.exerciseId = exerciseId;
        setPauseTime(pauseTime);
        this.typeSpecificParameter = specificParameter;
        setSeries(series);
    }

    /**
     * Returns the ID of the exercise.
     *
     * @return The ID of the exercise.
     */
    public String getExerciseId() {
        return exerciseId;
    }

    /**
     * Returns the pause time.
     *
     * @return The pause time.
     */
    public int getPauseTime() {
        return pauseTime;
    }

    /**
     * Sets the pause time.
     *
     * @param pauseTime The pause time.
     */
    public void setPauseTime(int pauseTime) {
        this.pauseTime = pauseTime;
    }

    /**
     * Returns the type-specific parameter.
     *
     * @return The type-specific parameter.
     */
    public int getTypeSpecificParameter() {
        return typeSpecificParameter;
    }

    /**
     * Sets the type-specific parameter.
     *
     * @param value The type-specific parameter.
     */
    public void setTypeSpecificParameter(int value) {
        this.typeSpecificParameter = value;
    }

    /**
     * Returns the number of series.
     *
     * @return The number of series.
     */
    public int getSeries() {
        return series;
    }

    /**
     * Sets the number of series.
     *
     * @param series The number of series.
     */
    public void setSeries(int series) {
        this.series = series;
    }

    /**
     * Compares this ExerciseInProgram with another one.
     *
     * @param exerciseInProgram The other ExerciseInProgram.
     * @return The comparison result.
     */
    public int compareTo(ExerciseInProgram exerciseInProgram) {
        return this.exerciseId.compareTo(exerciseInProgram.exerciseId);
    }

    /**
     * Checks if this ExerciseInProgram is equal to another object.
     * The objects are equal if they are both ExerciseInPrograms and have the same values.
     *
     * @param obj The other object.
     * @return True if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExerciseInProgram other = (ExerciseInProgram) obj;
        return this.pauseTime == other.pauseTime
                && this.typeSpecificParameter == other.typeSpecificParameter
                && this.series == other.series
                && this.exerciseId.equals(other.exerciseId);
    }
}