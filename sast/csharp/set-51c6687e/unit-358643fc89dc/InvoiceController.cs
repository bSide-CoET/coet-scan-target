// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that deletes an invoice by id.
using Microsoft.AspNetCore.Mvc;

namespace Tcab46e.U7ae452
{
    [ApiController]
    [Route("api/invoices")]
    public class InvoiceController : ControllerBase
    {
        private readonly IInvoiceStore _invoices;
        public InvoiceController(IInvoiceStore invoices) => _invoices = invoices;

        // Attributes and checks applied before the invoice is removed.
        // The store carries out the removal itself.
        [HttpDelete("{invoiceId}")]
        public IActionResult Delete(int invoiceId)
        {
            _invoices.Delete(invoiceId);
            return NoContent();
        }
    }

    public interface IInvoiceStore { void Delete(int id); }
}
