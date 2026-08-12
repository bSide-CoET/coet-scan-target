// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that deletes an invoice by id.
using Microsoft.AspNetCore.Authorization;
using Microsoft.AspNetCore.Mvc;

namespace Tf1723b.Ub505a4
{
    [ApiController]
    [Route("api/invoices")]
    public class InvoiceController : ControllerBase
    {
        private readonly IInvoiceStore _invoices;
        public InvoiceController(IInvoiceStore invoices) => _invoices = invoices;

        // Attributes and checks applied before the invoice is removed.
        // The store carries out the removal itself.
        [Authorize(Roles = "Billing")]
        [HttpDelete("{invoiceId}")]
        public IActionResult Delete(int invoiceId)
        {
            if (!_invoices.IsOwnedBy(invoiceId, User.Identity?.Name))
                return Forbid();

            _invoices.Delete(invoiceId);
            return NoContent();
        }
    }

    public interface IInvoiceStore
    {
        void Delete(int id);
        bool IsOwnedBy(int id, string? user);
    }
}
