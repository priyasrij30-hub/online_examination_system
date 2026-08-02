package com.exam.factory;

import com.exam.product.*;

public interface ExamComponentFactory {
    Question createQuestion(String text, String modelAnswer, int maxMarks);
    Evaluator createEvaluator();
    ResultFormatter createResultFormatter();
}