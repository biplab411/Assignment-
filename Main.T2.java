1. ConcurrentModificationException occurs when a collection is 
removing items from an ArrayList during a for-each loop.

2. 142 triggered the code was modifying the same ArrayList inside
an enhanced for loop.Java does not allow modifying a list this way.

3.while (iterator.hasNext()) {
    Transaction tx = iterator.next();

    if (tx.isInvalid()) {
        iterator.remove();
    }
}

Using Iterator.remove() safely removes elements without throwing ConcurrentModificationException.
