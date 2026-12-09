public class SubscriptionService {

    private static int numberOfSubscribers;
    private double monthlyCost;

    public SubscriptionService(double cost){
        monthlyCost = cost;
    }

    public static int getSubscribersCount(){
        return numberOfSubscribers;
    }

    private double calculateInitialCost (int durationMonths){
        return (durationMonths * monthlyCost);
    }

    private double processSignup(Account account, int duration, String payment, double finalCost){
        account.activateSubscription(duration, payment);
        numberOfSubscribers++;
        return finalCost;

    }

    public double signup(Account account, int duration, String paymentMethod){
        return processSignup(account, duration, paymentMethod, false);

    }

    public double signup(Account account, int durationMonths, String paymentMethod, boolean annualDiscount){
        double cost = calculateInitialCost(durationMonths);

        if (annualDiscount && durationMonths >= 12){
            cost *= 0.9;
        }

        return processSignup(account, durationMonths, paymentMethod, cost);
        
    }
}
