package com.exam.descriptive;

import com.exam.product.Evaluator;
import com.exam.product.Question;
import java.util.*;

public class KeywordEvaluator implements Evaluator {

    @Override
    public double evaluate(Question q, String studentAnswer) {
        if (studentAnswer == null || studentAnswer.isBlank()) return 0.0;

        Set<String> keywords = tokenize(q.getModelAnswer());
        Set<String> answer   = tokenize(studentAnswer);
        if (keywords.isEmpty()) return 0.0;

        int matched = 0;
        for (String k : keywords) if (answer.contains(k)) matched++;

        double coverage = (double) matched / keywords.size();
        return Math.round(coverage * q.getMaxMarks() * 100.0) / 100.0;
    }

    private Set<String> tokenize(String s) {
        Set<String> stop = Set.of("the","is","a","an","of","and","to","in","for","it","that","this");
        Set<String> out = new LinkedHashSet<>();
        for (String w : s.toLowerCase().split("[^a-z0-9]+"))
            if (w.length() > 2 && !stop.contains(w)) out.add(w);
        return out;
    }
}