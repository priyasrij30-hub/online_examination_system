package com.exam.descriptive;

import com.exam.product.Question;

public class DescriptiveQuestion implements Question {
    private final String text, modelAnswer;
    private final int maxMarks;

    public DescriptiveQuestion(String text, String modelAnswer, int maxMarks) {
        this.text = text;
        this.modelAnswer = modelAnswer;
        this.maxMarks = maxMarks;
    }

    public String getQuestionText() { return text; }
    public String getModelAnswer()  { return modelAnswer; }
    public int getMaxMarks()        { return maxMarks; }
    public String getType()         { return "DESCRIPTIVE"; }
}