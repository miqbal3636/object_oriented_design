package com.spsoft.atm;

public class Customer {

    private Card customersATMCard;

    // Replaces public Card insertATMCard()

    Customer(Card newATMCard){

        customersATMCard = newATMCard;

    }

    public Card getATMCard() { return customersATMCard; }

}
