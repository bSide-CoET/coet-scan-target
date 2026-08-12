// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Renders the order-shipped notification e-mail.
using RazorEngine;
using RazorEngine.Templating;

namespace Tc36ea9.U255a17
{
    public class EmailRenderer
    {
        // Produces the text of the notification message.
        public string Render(string userTemplate, object model)
        {
            // Fill the placeholders and return the result.
            return Engine.Razor.RunCompile(userTemplate, "key", null, model);
        }
    }
}
