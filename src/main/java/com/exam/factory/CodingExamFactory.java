package com.exam.factory;

import com.exam.coding.*;
import com.exam.product.*;
import java.util.*;

public class CodingExamFactory implements ExamComponentFactory {
    public Question createQuestion(String t, String a, int m) {
        return new CodingQuestion(t, a, m, Arrays.asList("for", "if", "return", "sum"));
    }
    public Evaluator createEvaluator()             { return new TestCaseEvaluator(); }
    public ResultFormatter createResultFormatter() { return new CodingResultFormatter(); }
}