package model;

public class Question {
    private String quesiton;
    private String a;
    private String b;
    private String c;
    private String d;
    private char correct;

    public Question(String quesiton, String a, String b, String c, String d, char correct) {
        this.quesiton = quesiton;
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.correct = correct;
    }

    public String getQuesiton() {
        return quesiton;
    }

    public String getA() {
        return a;
    }

    public String getB() {
        return b;
    }

    public String getC() {
        return c;
    }

    public String getD() {
        return d;
    }

    public char getCorrect() {
        return correct;
    }
}
