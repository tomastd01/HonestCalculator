package honestcalculator;

public enum Messages {
    ASK_INPUT("Enter an equation"),
    ASK_STORE("Do you want to store the result? (y / n):"),
    ASK_CONTINUE("Do you want to continue calculations? (y / n):"),
    ERROR_1("Do you even know what numbers are? Stay focused!"),
    ERROR_2("Yes ... an interesting math operation. You've slept through all classes, haven't you?"),
    DIV_BY_ZERO("Yeah... division by zero. Smart move..."),
    LAZY_1(" ... lazy"),
    LAZY_2(" ... very lazy"),
    LAZY_3(" ... very, very lazy"),
    ONE_DIGIT("Are you sure? It is only one digit! (y / n)"),
    ONE_DIGIT_2("Don't be silly! It's just one number! Add to the memory? (y / n)"),
    LAST_CHANCE("Last chance! Do you really want to embarrass yourself? (y / n)");

    private final String msg;
    Messages(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

    @Override
    public String toString() {
        return msg;
    }
}