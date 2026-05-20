public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
    List<LoanAccount> result = new ArrayList<>();

    if (accounts == null || accounts.isEmpty()) {
        return result;
    }

    Date currentDate = new Date();

    for (LoanAccount account : accounts) {
        if (account == null) {
            continue;
        }

        Date dueDate = account.getDueDate();

        //accounts with no due date
        if (dueDate == null) {
            continue;
        }

        //overdue accounts positive balance
        if (dueDate.before(currentDate)
                && account.getOutstandingBalance() > 0) {
            result.add(account);
        }
    }

    return result;
}





result is initialized as null
Calling result.add(account) throws NullPointerException.
accounts list itself may be null
Iterating over a null list causes NullPointerException.
dueDate can be null
account.getDueDate().before(...) throws NullPointerException for restructured accounts.
Repeated creation of new Date()
Inefficient inside loop and may create inconsistent comparisons.
Accounts with zero outstanding balance
Requirement says overdue loans should only include balances greater than zero, so condition should explicitly handle <= 0.

