package tdd;

class Money {

    protected int amount;

    public boolean equals(Object object) {
        Money money = (Money) object;
        return (
            this.amount == money.amount && getClass().equals(money.getClass())
        );
    }
}

class Dollar extends Money {

    Dollar(int amount) {
        this.amount = amount;
    }

    Dollar times(int multiplier) {
        return new Dollar(amount * multiplier);
    }
}

class Franc extends Money {

    Franc(int amount) {
        this.amount = amount;
    }

    Franc times(int multiplier) {
        return new Franc(amount * multiplier);
    }
}
