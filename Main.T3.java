public class BankStatementBatchProcessor {
private int processedCount = 0;
public void process(List&lt;StatementRecord&gt; records) {
ExecutorService executor = Executors.newFixedThreadPool(10);
for (StatementRecord record : records) {
executor.submit(() -&gt; {
processRecord(record);
// Thread-safe increment
incrementCount();
});
}
executor.shutdown();
executor.awaitTermination(5, TimeUnit.MINUTES);
}
public int getProcessedCount() {
return processedCount;
}
private void processRecord(StatementRecord record) {
        // Processing logic
    }
}