package com.exam.factory;

import com.exam.mcq.*;
import com.exam.product.*;

public class MCQExamFactory implements ExamComponentFactory {
    public Question createQuestion(String t, String a, int m) { return new MCQQuestion(t, a, m); }
    public Evaluator createEvaluator()                        { return new MCQEvaluator(); }
    public ResultFormatter createResultFormatter()            { return new MCQResultFormatter(); }
}