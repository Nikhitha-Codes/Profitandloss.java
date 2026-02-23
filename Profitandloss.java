Package javapractice;
public static void main(String[] args) {
     double cost price=80.05;
     double selling price=90.05;
     if(selling price > cost price)
     {
    	 double profit = selling price - cost price;
         double profitpercentage = (profit / cost price) * 100;
         System.out.println("profit" + profit;)
     }
     else if(cost price > selling price)
     {
    	 double loss = cost price - selling price;
    	 double losspercentage = (loss / cost price) * 100;
    	 System.out.println("loss" + loss);
     }
     else
    	 System.out.println("no loss no profit");

	}

}
