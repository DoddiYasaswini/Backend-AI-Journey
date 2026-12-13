/*
Global Financial Transactions Tracker
Banks process billions of transactions daily, storing large transaction IDs and branch codes for tracking.
Use long for transaction IDs due to their size and short for branch codes as they are smaller values.
  */
class Codechef{
    public static void main(String[] args){
        // Cook your dish here 
        long transactionID=5_123_456_789_000L;
        int branchCode=3052;
        System.out.println("Transaction ID: "+transactionID);
        System.out.println("Branch Code: 3052"+branchCode);
    }
}
