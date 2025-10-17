package se.lexicon;

public class ExchangeOperations {
    public static double convertSEKToUSD(double sekAmount) {
        double usdAmount = sekAmount * ExchangeRates.sekToUsdRate;
        return usdAmount;
    }

    public static double convertUSDToSEK(double usdAmount) {
        double sekAmount = usdAmount * ExchangeRates.usdToSekRate;
        return sekAmount;
    }

    public static double convertSEKToEuro(double sekAmount) {
        return sekAmount * ExchangeRates.sekToEuroRate;
    }

    public static double convertEuroToSEK(double euroAmount) {
        return euroAmount * ExchangeRates.euroToSekRate;
    }



}


