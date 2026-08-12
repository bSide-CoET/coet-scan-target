// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Computes the line total for a purchase, in cents.
using System;

namespace T79841f.Uade340
{
    public class PurchaseTotalCalculator
    {
        // Multiplies unit price by quantity to get the line total.
        // Both operands arrive from the caller's order payload and
        // are carried as 32-bit integers.
        public int TotalCents(int unitPriceCents, int quantity)
        {
            if (unitPriceCents < 0 || quantity < 0)
                throw new ArgumentOutOfRangeException(nameof(quantity));

            return checked(unitPriceCents * quantity);
        }
    }
}
