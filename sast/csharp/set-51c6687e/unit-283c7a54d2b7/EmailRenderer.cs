// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Renders the order-shipped notification e-mail.
using System.Collections.Generic;

namespace T501ac1.U8f7576
{
    public class EmailRenderer
    {
        private const string Template = "Hello {name}, your order {order} shipped.";

        // Produces the text of the notification message.
        public string Render(IDictionary<string, string> values)
        {
            // Fill the placeholders and return the result.
            var output = Template;
            foreach (var pair in values)
            {
                output = output.Replace("{" + pair.Key + "}", pair.Value);
            }
            return output;
        }
    }
}
