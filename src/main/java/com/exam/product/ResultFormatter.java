package com.exam.product;

public interface ResultFormatter {
    String format(Question q, String studentAnswer, double marksAwarded);
}