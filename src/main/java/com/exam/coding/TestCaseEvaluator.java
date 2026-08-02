package com.exam.coding;

import com.exam.product.Evaluator;
import com.exam.product.Question;

public class TestCaseEvaluator implements Evaluator {

    @Override
    public double evaluate(Question q, String studentAnswer) {
        if (!(q instanceof CodingQuestion cq)) return 0.0;
        if (studentAnswer == null || studentAnswer.isBlank()) return 0.0;

        String code = studentAnswer.toLowerCase();
        int passed = 0;
        for (String c : cq.getRequiredConstructs())
            if (code.contains(c.toLowerCase())) passed++;

        int total = cq.getRequiredConstructs().size();
        if (total == 0) return 0.0;
        return Math.round(((double) passed / total) * q.getMaxMarks() * 100.0) / 100.0;
    }
}