package com.exam.mcq;

import com.exam.product.Evaluator;
import com.exam.product.Question;

public class MCQEvaluator implements Evaluator {
    private static final double NEGATIVE_MARK = 0.25;

    @Override
    public double evaluate(Question q, String studentAnswer) {
        if (studentAnswer == null || studentAnswer.isBlank()) return 0.0;
        if (studentAnswer.trim().equalsIgnoreCase(q.getModelAnswer().trim()))
            return q.getMaxMarks();
        return -NEGATIVE_MARK * q.getMaxMarks();
    }
}