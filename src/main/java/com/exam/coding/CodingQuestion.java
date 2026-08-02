package com.exam.coding;

import com.exam.product.Question;
import java.util.*;

public class CodingQuestion implements Question {
    private final String text, modelAnswer;
    private final int maxMarks;
    private final List<String> requiredConstructs;

    public CodingQuestion(String text, String modelAnswer, int maxMarks, List<String> requiredConstructs) {
        this.text = text;
        this.modelAnswer = modelAnswer;
        this.maxMarks = maxMarks;
        this.requiredConstructs = requiredConstructs;
    }

    public String getQuestionText() { return text; }
    public String getModelAnswer()  { return modelAnswer; }
    public int getMaxMarks()        { return maxMarks; }
    public String getType()         { return "CODING"; }
    public List<String> getRequiredConstructs() { return requiredConstructs; }
}