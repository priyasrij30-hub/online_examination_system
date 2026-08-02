package com.exam.client;

import com.exam.factory.ExamComponentFactory;
import com.exam.product.*;
import java.util.*;

public class ExamEngine {
    private final Evaluator evaluator;
    private final ResultFormatter formatter;
    private final ExamComponentFactory factory;
    private final List<Question> paper = new ArrayList<>();
    private final List<String> responses = new ArrayList<>();

    public ExamEngine(ExamComponentFactory factory) {
        this.factory   = factory;
        this.evaluator = factory.createEvaluator();
        this.formatter = factory.createResultFormatter();
    }

    public void addQuestion(String text, String modelAnswer, int marks, String studentAnswer) {
        paper.add(factory.createQuestion(text, modelAnswer, marks));
        responses.add(studentAnswer);
    }

    public void conductExam() {
        double scored = 0, total = 0;
        System.out.println("===== AUTO-EVALUATION REPORT =====\n");
        for (int i = 0; i < paper.size(); i++) {
            Question q = paper.get(i);
            double m = evaluator.evaluate(q, responses.get(i));
            System.out.println(formatter.format(q, responses.get(i), m));
            scored += m;
            total  += q.getMaxMarks();
        }
        System.out.printf("TOTAL : %.2f / %.0f  (%.1f%%)%n", scored, total, (scored / total) * 100);
    }
}