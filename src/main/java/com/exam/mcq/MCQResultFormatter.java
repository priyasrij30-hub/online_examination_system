package com.exam.mcq;

import com.exam.product.Question;
import com.exam.product.ResultFormatter;

public class MCQResultFormatter implements ResultFormatter {
    @Override
    public String format(Question q, String studentAnswer, double marks) {
        String verdict = marks > 0 ? "CORRECT" : (marks < 0 ? "WRONG (negative marking)" : "UNATTEMPTED");
        return String.format("[MCQ] %s%n  Your answer : %s%n  Correct     : %s%n  Verdict     : %s%n  Marks       : %.2f / %d%n",
                q.getQuestionText(), studentAnswer, q.getModelAnswer(), verdict, marks, q.getMaxMarks());
    }
}