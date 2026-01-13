import java.util.*;

class card{

    static HashMap<String, propertyCard> propertyCards = new HashMap<>();
    int rentSite, cost, bankMortageValue;
    int payRent(){
        return this.rentSite;
    }

    int costOfCard(){
        return this.cost;
    }

    int valueOfSale(){
        return this.bankMortageValue;
    }
}