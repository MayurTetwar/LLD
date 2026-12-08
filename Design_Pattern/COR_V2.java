package Design_Pattern;

/* Chain Of Responsibility DP */

abstract class MoneyHandler {
    private MoneyHandler nextHandler;
    private int numNotes;
    private final int denomination;

    public MoneyHandler(int numNotes,int denomination) {
        this.nextHandler = null;
        this.numNotes=numNotes;
        this.denomination=denomination;
    }

    public void setNextHandler(MoneyHandler next) {
        this.nextHandler = next;
    }
    
    public void dispense(int amount){
         int notesNeeded = amount / denomination;

        if (notesNeeded > numNotes) {
            notesNeeded = numNotes;
            numNotes = 0;
        } else {
            numNotes -= notesNeeded;
        }

        if (notesNeeded > 0)
            System.out.println("Dispensing " + notesNeeded + " x ₹"+denomination+" notes.");

        int remainingAmount = amount - (notesNeeded * denomination);
        if (remainingAmount > 0) {
            if (nextHandler != null) nextHandler.dispense(remainingAmount);
            else {
                System.out.println("Remaining amount of " + remainingAmount + " cannot be fulfilled (Insufficinet fund in ATM)");
            }
        }
    }
}

class ThousandHandler extends MoneyHandler {
    public ThousandHandler(int numNotes) {
        super(numNotes, 1000);
    }
}

class FiveHundredHandler extends MoneyHandler {
    public FiveHundredHandler(int numNotes) {
        super(numNotes, 500);
    }
}

class TwoHundredHandler extends MoneyHandler {
    public TwoHundredHandler(int numNotes) {
        super(numNotes, 200);
    }
}

class HundredHandler extends MoneyHandler {
    public HundredHandler(int numNotes) {
        super(numNotes, 100);
    }
}

public class COR_V2 {
    public static void main(String[] args) {
        MoneyHandler thousandHandler = new ThousandHandler(3);
        MoneyHandler fiveHundredHandler = new FiveHundredHandler(5);
        MoneyHandler twoHundredHandler = new TwoHundredHandler(10);
        MoneyHandler hundredHandler = new HundredHandler(20);

        thousandHandler.setNextHandler(fiveHundredHandler);
        fiveHundredHandler.setNextHandler(twoHundredHandler);
        twoHundredHandler.setNextHandler(hundredHandler);

        int amountToWithdraw = 4000;

        System.out.println("\nDispensing amount: ₹" + amountToWithdraw);
        thousandHandler.dispense(amountToWithdraw);
    }
}