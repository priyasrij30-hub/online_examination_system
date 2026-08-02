package com.exam.descriptive;

import com.exam.product.Question;
import com.exam.product.ResultFormatter;

public class DescriptiveResultFormatter implements ResultFormatter {
    @Override
    public String format(Question q, String studentAnswer, double marks) {
        double pct = q.getMaxMarks() == 0 ? 0 : (marks / q.getMaxMarks()) * 100;
        return String.format("[DESCRIPTIVE] %s%n  Your answer  : %s%n  Keyword match: %.1f%%%n  Marks        : %.2f / %d%n",
                q.getQuestionText(), studentAnswer, pct, marks, q.getMaxMarks());
    }
}