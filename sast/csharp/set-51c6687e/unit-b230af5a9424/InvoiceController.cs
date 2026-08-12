// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns a single invoice by id.
using Microsoft.AspNetCore.Mvc;

namespace Tb2958c.U7f88da
{
    public class InvoiceController : Controller
    {
        private readonly InvoiceRepo _repo = new InvoiceRepo();

        [HttpGet]
        public IActionResult Get(int id)
        {
            var caller = HttpContext.Session.GetString("uid");
            if (_repo.OwnerOf(id) != caller)
            {
                return Forbid();
            }
            // Return the invoice stored under the requested id.
            return Ok(_repo.GetInvoice(id));
        }
    }

    class InvoiceRepo
    {
        public object GetInvoice(int id) => new { Id = id };
        public string OwnerOf(int id) => "someone";
    }
}
