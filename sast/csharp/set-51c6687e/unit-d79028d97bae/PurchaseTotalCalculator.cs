// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Computes the line total for a purchase, in cents.
namespace Tc4aeda.U5d9e3b
{
    public class PurchaseTotalCalculator
    {
        // Multiplies unit price by quantity to get the line total.
        // Both operands arrive from the caller's order payload and
        // are carried as 32-bit integers.
        public int TotalCents(int unitPriceCents, int quantity)
        {
            int total = unitPriceCents * quantity;
            return total;
        }
    }
}
