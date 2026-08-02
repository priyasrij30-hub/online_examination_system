package com.exam.client;

import com.exam.factory.*;

public class Main {
    public static void main(String[] args) {

        // ---- CHANGE ONLY THIS LINE TO SWITCH THE ENTIRE PRODUCT FAMILY ----
        //ExamComponentFactory factory = new MCQExamFactory();
        // ExamComponentFactory factory = new DescriptiveExamFactory();
         ExamComponentFactory factory = new CodingExamFactory();

        ExamEngine engine = new ExamEngine(factory);

        if (factory instanceof MCQExamFactory) {
            engine.addQuestion("Which pattern creates families of related objects?", "B", 2, "B");
            engine.addQuestion("Which pattern ensures a single instance?", "C", 2, "A");
            engine.addQuestion("GoF stands for?", "A", 2, "");
        } else if (factory instanceof DescriptiveExamFactory) {
            engine.addQuestion("Explain the Abstract Factory pattern.",
                    "abstract factory creates families related objects without specifying concrete classes", 10,
                    "Abstract Factory creates related objects without specifying their concrete classes");
            engine.addQuestion("What is polymorphism?",
                    "polymorphism allows objects different classes treated through common interface", 10,
                    "Polymorphism means many forms using a common interface");
        } else {
            engine.addQuestion("Write a program to find the sum of first N natural numbers.",
                    "for loop with accumulator", 10,
                    "int sum = 0;\nfor (int i = 1; i <= n; i++) {\n    sum += i;\n}\nreturn sum;");
        }

        engine.conductExam();
    }
}