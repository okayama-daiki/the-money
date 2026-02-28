package tdd;

abstract class Money {

    protected int amount;

    public boolean equals(Object object) {
        Money money = (Money) object;
        return (
            this.amount == money.amount && getClass().equals(money.getClass())
        );
    }

    static Money dollar(int amount) {
        return new Dollar(amount);
    }

    static Money franc(int amount) {
        return new Franc(amount);
    }

    abstract Money times(int multiplier);

    abstract String currency();
}

class Dollar extends Money {

    Dollar(int amount) {
        this.amount = amount;
    }

    Money times(int multiplier) {
        return new Dollar(amount * multiplier);
    }

    String currency() {
        return "USD";
    }
}

class Franc extends Money {

    Franc(int amount) {
        this.amount = amount;
    }

    Money times(int multiplier) {
        return new Franc(amount * multiplier);
    }

    String currency() {
        return "CHF";
    }
}
