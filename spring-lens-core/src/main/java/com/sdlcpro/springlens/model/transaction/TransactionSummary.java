
package com.sdlcpro.springlens.model.transaction;

import com.sdlcpro.springlens.annotation.SpringLensWritable;
import com.sdlcpro.springlens.util.DefensiveCopies;

import java.util.Map;

/**
 * Immutable summary of aggregated transaction execution metrics.
 *
 * <p>Provides transaction statistics, including distributions grouped by
 * propagation behavior, isolation level, and execution status, together
 * with total transaction and read-only transaction counts.</p>
 *
 * <p>Distribution maps are defensively copied into immutable maps.
 * Null distribution maps are normalized to empty maps.</p>
 *
 * @param propagationDistribution distribution of transactions grouped by propagation behavior
 * @param isolationDistribution distribution of transactions grouped by isolation level
 * @param statusDistribution distribution of transactions grouped by execution status
 * @param totalReadOnlyCount total number of read-only transactions
 * @param totalTransactions total number of recorded transactions
 */
@SpringLensWritable
public record TransactionSummary(
        Map<PropagationBehavior, Long> propagationDistribution,
        Map<IsolationLevel, Long> isolationDistribution,
        Map<TransactionExecutionStatus, Long> statusDistribution,
        long totalReadOnlyCount,
        long totalTransactions
) {

    /**
     * Pre-instantiated empty transaction summary with zeroed counters
     * and empty distribution maps.
     */
    private static final TransactionSummary EMPTY = new TransactionSummary(
            Map.of(),
            Map.of(),
            Map.of(),
            0L,
            0L
    );

    /**
     * Compact constructor that defensively copies all distribution maps
     * and ensures they are immutable and non-null.
     */
    public TransactionSummary {
        propagationDistribution =
                DefensiveCopies.immutableEnumMapOrEmpty(propagationDistribution);

        isolationDistribution =
                DefensiveCopies.immutableEnumMapOrEmpty(isolationDistribution);

        statusDistribution =
                DefensiveCopies.immutableEnumMapOrEmpty(statusDistribution);
    }

    /**
     * Returns the shared empty transaction summary.
     *
     * <p>The returned instance represents zero recorded transactions,
     * with empty distribution maps and zero read-only transactions.</p>
     *
     * @return the shared empty transaction summary instance
     */
    public static TransactionSummary empty() {
        return EMPTY;
    }
}
