package com.exam.coding;

import com.exam.product.Question;
import com.exam.product.ResultFormatter;

public class CodingResultFormatter implements ResultFormatter {
    @Override
    public String format(Question q, String studentAnswer, double marks) {
        CodingQuestion cq = (CodingQuestion) q;
        int total = cq.getRequiredConstructs().size();
        int passed = (int) Math.round((marks / q.getMaxMarks()) * total);
        return String.format("[CODING] %s%n  Submitted code:%n%s%n  Test cases passed: %d / %d%n  Marks            : %.2f / %d%n",
                q.getQuestionText(), indent(studentAnswer), passed, total, marks, q.getMaxMarks());
    }

    private String indent(String code) {
        StringBuilder sb = new StringBuilder();
        for (String line : code.split("\n")) sb.append("    ").append(line).append("\n");
        return sb.toString();
    }
}