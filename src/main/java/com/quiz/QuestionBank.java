package com.quiz;

public class QuestionBank {

    private QuestionBank() {}

    public static Question[] getQuestions(String subject) {
        switch (subject) {
            case "Java":       return getJavaQuestions();
            case "Python":     return getPythonQuestions();
            case "C":          return getCQuestions();
            case "C++":        return getCppQuestions();
            case "HTML":       return getHtmlQuestions();
            case "CSS":        return getCssQuestions();
            case "JavaScript": return getJavaScriptQuestions();
            default:           return getJavaQuestions();
        }
    }

    // ── Java ──────────────────────────────────────────────
    private static Question[] getJavaQuestions() {
        return new Question[]{
                new Question(
                        "Which keyword is used to define a class in Java?",
                        new String[]{"struct", "class", "object", "define"}, 1),
                new Question(
                        "What is the default value of a boolean in Java?",
                        new String[]{"true", "null", "false", "0"}, 2),
                new Question(
                        "Which method is the entry point of a Java program?",
                        new String[]{"start()", "run()", "main()", "init()"}, 2),
                new Question(
                        "What does JVM stand for?",
                        new String[]{"Java Virtual Machine", "Java Variable Method",
                                "Just Variable Memory", "Java Verified Module"}, 0),
                new Question(
                        "Which is NOT a primitive type in Java?",
                        new String[]{"int", "boolean", "String", "char"}, 2),
                new Question(
                        "Which symbol starts a single-line comment in Java?",
                        new String[]{"#", "//", "/*", "--"}, 1),
                new Question(
                        "Which class is the superclass of all Java classes?",
                        new String[]{"Class", "Super", "Object", "Base"}, 2),
                new Question(
                        "Which keyword prevents a class from being subclassed?",
                        new String[]{"static", "sealed", "final", "private"}, 2),
                new Question(
                        "What is the size of an int in Java?",
                        new String[]{"16 bits", "32 bits", "64 bits", "8 bits"}, 1),
                new Question(
                        "Which keyword is used to inherit a class in Java?",
                        new String[]{"implements", "inherits", "extends", "super"}, 2),
        };
    }

    // ── Python ────────────────────────────────────────────
    private static Question[] getPythonQuestions() {
        return new Question[]{
                new Question(
                        "Which symbol is used for single-line comments in Python?",
                        new String[]{"//", "#", "/*", "--"}, 1),
                new Question(
                        "Which keyword defines a function in Python?",
                        new String[]{"func", "define", "def", "function"}, 2),
                new Question(
                        "What data type is the result of: type(10/3) in Python 3?",
                        new String[]{"int", "double", "float", "number"}, 2),
                new Question(
                        "Which of these is a valid Python list?",
                        new String[]{"{1,2,3}", "(1,2,3)", "[1,2,3]", "<1,2,3>"}, 2),
                new Question(
                        "What keyword is used to create a class in Python?",
                        new String[]{"class", "object", "define", "struct"}, 0),
                new Question(
                        "Which function gives the length of a list in Python?",
                        new String[]{"size()", "length()", "count()", "len()"}, 3),
                new Question(
                        "What is the output of print(2 ** 3) in Python?",
                        new String[]{"6", "8", "9", "5"}, 1),
                new Question(
                        "Which keyword is used for a loop in Python?",
                        new String[]{"loop", "foreach", "for", "repeat"}, 2),
                new Question(
                        "What does None mean in Python?",
                        new String[]{"0", "false", "null value", "empty string"}, 2),
                new Question(
                        "Which method adds an item to a list in Python?",
                        new String[]{"add()", "insert()", "append()", "push()"}, 2),
        };
    }

    // ── C ─────────────────────────────────────────────────
    private static Question[] getCQuestions() {
        return new Question[]{
                new Question(
                        "Which header file is needed for printf() in C?",
                        new String[]{"stdlib.h", "math.h", "stdio.h", "string.h"}, 2),
                new Question(
                        "What is the correct syntax to declare an integer in C?",
                        new String[]{"integer x;", "int x;", "num x;", "var x;"}, 1),
                new Question(
                        "Which operator is used to get the address of a variable in C?",
                        new String[]{"*", "&", "@", "#"}, 1),
                new Question(
                        "What does printf() do in C?",
                        new String[]{"Reads input", "Prints output", "Declares variable", "Loops code"}, 1),
                new Question(
                        "Which loop is guaranteed to execute at least once in C?",
                        new String[]{"for", "while", "do-while", "foreach"}, 2),
                new Question(
                        "What is the size of char in C?",
                        new String[]{"2 bytes", "4 bytes", "1 byte", "8 bytes"}, 2),
                new Question(
                        "Which keyword is used to define a constant in C?",
                        new String[]{"constant", "const", "final", "static"}, 1),
                new Question(
                        "What does scanf() do in C?",
                        new String[]{"Prints output", "Reads input", "Declares array", "Allocates memory"}, 1),
                new Question(
                        "Which symbol ends every statement in C?",
                        new String[]{".", ":", ";", ","}, 2),
                new Question(
                        "What is the return type of main() in C?",
                        new String[]{"void", "char", "float", "int"}, 3),
        };
    }

    // ── C++ ───────────────────────────────────────────────
    private static Question[] getCppQuestions() {
        return new Question[]{
                new Question(
                        "Which operator is used for output in C++?",
                        new String[]{">>", "<<", "print()", "printf()"}, 1),
                new Question(
                        "What is the correct way to declare a class in C++?",
                        new String[]{"object MyClass{}", "class MyClass{}", "struct MyClass[]", "def MyClass{}"}, 1),
                new Question(
                        "Which header is used for cout and cin in C++?",
                        new String[]{"stdio.h", "stdlib.h", "iostream", "conio.h"}, 2),
                new Question(
                        "What does OOP stand for in C++?",
                        new String[]{"Object Oriented Programming", "Open Object Process",
                                "Output Oriented Protocol", "Object Overlap Pattern"}, 0),
                new Question(
                        "Which keyword is used for inheritance in C++?",
                        new String[]{"extends", "inherits", ":", "implements"}, 2),
                new Question(
                        "What is a constructor in C++?",
                        new String[]{"A function that destroys objects",
                                "A function called automatically when object is created",
                                "A loop function",
                                "A static method"}, 1),
                new Question(
                        "Which keyword allocates memory dynamically in C++?",
                        new String[]{"malloc", "alloc", "new", "create"}, 2),
                new Question(
                        "What is the scope resolution operator in C++?",
                        new String[]{"->", ".", "::", ":"}, 2),
                new Question(
                        "Which concept allows same function name with different parameters?",
                        new String[]{"Overriding", "Overloading", "Inheritance", "Polymorphism"}, 1),
                new Question(
                        "What does cin >> x do in C++?",
                        new String[]{"Prints x", "Reads input into x", "Declares x", "Deletes x"}, 1),
        };
    }

    // ── HTML ──────────────────────────────────────────────
    private static Question[] getHtmlQuestions() {
        return new Question[]{
                new Question(
                        "What does HTML stand for?",
                        new String[]{"Hyper Text Markup Language", "High Text Machine Language",
                                "Hyper Transfer Markup Language", "Hyperlink Text Mode Language"}, 0),
                new Question(
                        "Which tag is used for the largest heading in HTML?",
                        new String[]{"<h6>", "<heading>", "<h1>", "<head>"}, 2),
                new Question(
                        "Which tag creates a hyperlink in HTML?",
                        new String[]{"<link>", "<a>", "<href>", "<url>"}, 1),
                new Question(
                        "Which attribute specifies the URL in an anchor tag?",
                        new String[]{"src", "link", "href", "url"}, 2),
                new Question(
                        "Which tag is used to insert an image in HTML?",
                        new String[]{"<image>", "<pic>", "<img>", "<src>"}, 2),
                new Question(
                        "What tag is used to create an unordered list?",
                        new String[]{"<ol>", "<list>", "<ul>", "<li>"}, 2),
                new Question(
                        "Which HTML tag is used to define a table row?",
                        new String[]{"<td>", "<th>", "<tr>", "<table>"}, 2),
                new Question(
                        "Which tag makes text bold in HTML?",
                        new String[]{"<bold>", "<strong>", "<b>", "Both b and strong"}, 3),
                new Question(
                        "Where is the <title> tag placed in HTML?",
                        new String[]{"<body>", "<footer>", "<head>", "<html>"}, 2),
                new Question(
                        "Which attribute is used to add alternative text to an image?",
                        new String[]{"title", "src", "alt", "name"}, 2),
        };
    }

    // ── CSS ───────────────────────────────────────────────
    private static Question[] getCssQuestions() {
        return new Question[]{
                new Question(
                        "What does CSS stand for?",
                        new String[]{"Cascading Style Sheets", "Creative Style System",
                                "Computer Style Sheets", "Colorful Style Syntax"}, 0),
                new Question(
                        "Which property changes the text color in CSS?",
                        new String[]{"text-color", "font-color", "color", "foreground"}, 2),
                new Question(
                        "Which CSS property controls the text size?",
                        new String[]{"text-size", "font-size", "text-style", "font-style"}, 1),
                new Question(
                        "How do you select an element with id 'header' in CSS?",
                        new String[]{".header", "*header", "#header", "header"}, 2),
                new Question(
                        "How do you select all elements with class 'box' in CSS?",
                        new String[]{"#box", ".box", "*box", "box"}, 1),
                new Question(
                        "Which property adds space inside an element's border?",
                        new String[]{"margin", "spacing", "padding", "border"}, 2),
                new Question(
                        "Which property adds space outside an element's border?",
                        new String[]{"padding", "margin", "spacing", "outline"}, 1),
                new Question(
                        "Which value of display makes elements sit side by side?",
                        new String[]{"block", "inline", "flex", "Both inline and flex"}, 3),
                new Question(
                        "Which CSS property changes the background color?",
                        new String[]{"color", "bg-color", "background-color", "fill"}, 2),
                new Question(
                        "Which property makes text bold in CSS?",
                        new String[]{"font-style", "text-weight", "font-weight", "bold"}, 2),
        };
    }

    // ── JavaScript ────────────────────────────────────────
    private static Question[] getJavaScriptQuestions() {
        return new Question[]{
                new Question(
                        "Which keyword declares a variable in modern JavaScript?",
                        new String[]{"var", "let", "const", "Both let and const"}, 3),
                new Question(
                        "Which symbol is used for single-line comments in JavaScript?",
                        new String[]{"#", "//", "/*", "--"}, 1),
                new Question(
                        "Which function prints output to the console in JavaScript?",
                        new String[]{"print()", "echo()", "console.log()", "log()"}, 2),
                new Question(
                        "What does DOM stand for in JavaScript?",
                        new String[]{"Document Object Model", "Data Object Method",
                                "Document Oriented Mode", "Dynamic Object Model"}, 0),
                new Question(
                        "Which method adds an element at the end of an array?",
                        new String[]{"add()", "append()", "push()", "insert()"}, 2),
                new Question(
                        "What is the correct way to write a function in JavaScript?",
                        new String[]{"def myFunc(){}", "function myFunc(){}", "func myFunc(){}", "void myFunc(){}"}, 1),
                new Question(
                        "Which operator checks both value and type in JavaScript?",
                        new String[]{"==", "=", "===", "!="}, 2),
                new Question(
                        "What does NaN mean in JavaScript?",
                        new String[]{"Not a Name", "Null and None", "Not a Number", "New and Null"}, 2),
                new Question(
                        "Which method removes the last element from an array?",
                        new String[]{"remove()", "pop()", "delete()", "splice()"}, 1),
                new Question(
                        "Which event fires when a button is clicked in JavaScript?",
                        new String[]{"onchange", "onhover", "onclick", "onpress"}, 2),
        };
    }
}