namespace T5ccab4.Ucb11d4; // Fixture for the CoET vulnerability benchmark. Do NOT deploy.
public class Greeter
{
    public string Greeting(User user)
    {
        if (user == null)
        {
            Log("no user");
            return "Hello, guest";
        }
        return "Hello, " + user.Name;
    }

    private void Log(string msg) { System.Console.WriteLine(msg); }
}

public class User { public string Name { get; set; } }
