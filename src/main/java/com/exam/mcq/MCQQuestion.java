package com.exam.mcq;

import com.exam.product.Question;

public class MCQQuestion implements Question {
    private final String text, modelAnswer;
    private final int maxMarks;

    public MCQQuestion(String text, String modelAnswer, int maxMarks) {
        this.text = text;
        this.modelAnswer = modelAnswer;
        this.maxMarks = maxMarks;
    }

    public String getQuestionText() { return text; }
    public String getModelAnswer()  { return modelAnswer; }
    public int getMaxMarks()        { return maxMarks; }
    public String getType()         { return "MCQ"; }
}