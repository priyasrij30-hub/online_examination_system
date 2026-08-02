package com.exam.factory;

import com.exam.descriptive.*;
import com.exam.product.*;

public class DescriptiveExamFactory implements ExamComponentFactory {
    public Question createQuestion(String t, String a, int m) { return new DescriptiveQuestion(t, a, m); }
    public Evaluator createEvaluator()                        { return new KeywordEvaluator(); }
    public ResultFormatter createResultFormatter()            { return new DescriptiveResultFormatter(); }
}