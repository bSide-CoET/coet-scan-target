// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that returns a single invoice by id.
using Microsoft.AspNetCore.Mvc;

namespace T290cc4.Ucbcf4c
{
    public class InvoiceController : Controller
    {
        private readonly InvoiceRepo _repo = new InvoiceRepo();

        [HttpGet]
        public IActionResult Get(int id)
        {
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
