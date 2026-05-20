    public ValidationResult validate(Document doc) {

        try {

            // Fix 1:
            // Use IllegalArgumentException for expected validation failures
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {

            // Fix 2:
            // Log validation issues without full stack trace
            logger.warn("Validation failed: {}", e.getMessage());

            return null;

        } catch (Exception e) {

            // Fix 3:
            // Log unexpected runtime errors with stack trace
            logger.error("Unexpected error during validation", e);

            return null;
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // Fix 4:
                // Prevent NullPointerException
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                // Fix 5:
                // Never silently swallow exceptions
                logger.error("Batch validation failed", e);
            }
        }
    }